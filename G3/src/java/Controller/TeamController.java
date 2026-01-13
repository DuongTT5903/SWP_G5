package Controller;

import dal.TeamDBContext;
import model.Class;
import model.ClassStudent;
import model.Team;
import model.User;
import Service.TeamService;
import Service.EmailService;
import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.Map;
import java.util.HashMap;

@WebServlet(name = "TeamController", urlPatterns = {"/team"})
@MultipartConfig
public class TeamController extends HttpServlet {

    private static final Logger LOGGER = Logger.getLogger(TeamController.class.getName());
    private final TeamService teamService = new TeamService();
    private final TeamDBContext teamDBContext = new TeamDBContext();
    private final EmailService emailService = new EmailService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "export":
                handleExportClass(request, response);
                break;
            case "remove":
                handleRemoveStudent(request, response);
                break;
            case "getTeams":
                handleGetTeams(request, response);
                break;
            default:
                handleTeamList(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("import".equals(action)) {
            handleImportClass(request, response);
        } else if ("editName".equals(action)) {
            handleEditTeamName(request, response);
        } else if ("transfer".equals(action)) {
            handleTransferStudent(request, response);
        } else {
            handleTeamList(request, response);
        }
    }

    private void handleTeamList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String classIdParam = request.getParameter("class_id");
            if (classIdParam == null || classIdParam.trim().isEmpty()) {
                request.setAttribute("teamError", "Class ID is required");
                request.setAttribute("teamTab", "team");
                request.getRequestDispatcher("/classTabPage").forward(request, response);
                return;
            }

            int classId = Integer.parseInt(classIdParam);
            User user = (User) request.getSession().getAttribute("user");

            if (user == null) {
                request.setAttribute("teamError", "Please log in to access this page");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
                return;
            }

            // Check role and class association
            if (user.getRoleId() == 2) { // Teacher
                if (!teamService.isTeacherOfClass(user.getUserId(), classId)) {
                    request.setAttribute("teamError", "You are not assigned to teach this class");
                    request.setAttribute("teamTab", "team");
                    request.getRequestDispatcher("/classTabPage").forward(request, response);
                    return;
                }
            } else if (user.getRoleId() == 3) { // Student
                if (!teamService.isStudentInClass(user.getUserId(), classId)) {
                    request.setAttribute("teamError", "You are not enrolled in this class");
                    request.setAttribute("teamTab", "team");
                    request.getRequestDispatcher("/classTabPage").forward(request, response);
                    return;
                }
            } else {
                request.setAttribute("teamError", "You do not have permission to access this page");
                request.setAttribute("teamTab", "team");
                request.getRequestDispatcher("/classTabPage").forward(request, response);
                return;
            }

            Class classObj = teamService.getClassById(classId);
            if (classObj == null) {
                request.setAttribute("teamError", "Class not found");
                request.setAttribute("teamTab", "team");
                request.getRequestDispatcher("/classTabPage").forward(request, response);
                return;
            }

            List<Team> teams = teamService.getTeamsByClassId(classId);
            List<ClassStudent> waitingList = teamService.getWaitingListStudents(classId);

            request.setAttribute("classObj", classObj);
            request.setAttribute("teams", teams);
            request.setAttribute("waitingList", waitingList);

            // Kiểm tra xem yêu cầu có phải là AJAX không
            String requestedWith = request.getHeader("X-Requested-With");
            if ("XMLHttpRequest".equalsIgnoreCase(requestedWith)) {
                request.getRequestDispatcher("/teamList.jsp").forward(request, response);
            } else {
                request.setAttribute("teamTab", "team");
                request.getRequestDispatcher("/classTabPage").forward(request, response);
            }
        } catch (NumberFormatException e) {
            LOGGER.log(Level.WARNING, "Invalid class ID format", e);
            request.setAttribute("teamError", "Invalid class ID");
            request.setAttribute("teamTab", "team");
            request.getRequestDispatcher("/classTabPage").forward(request, response);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error in handleTeamList", e);
            request.setAttribute("teamError", "Error fetching team list: " + e.getMessage());
            request.setAttribute("teamTab", "team");
            request.getRequestDispatcher("/classTabPage").forward(request, response);
        }
    }

 private void handleGetTeams(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    try {
        String classIdParam = request.getParameter("class_id");
        if (classIdParam == null || classIdParam.trim().isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Class ID is required\"}");
            return;
        }
        int classId = Integer.parseInt(classIdParam);
        User user = (User) request.getSession().getAttribute("user");

        if (user == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Please log in to access this page\"}");
            return;
        }

        // Check role and class association
        if (user.getRoleId() == 2) { // Teacher
            if (!teamService.isTeacherOfClass(user.getUserId(), classId)) {
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                response.setContentType("application/json");
                response.getWriter().write("{\"error\": \"You are not assigned to teach this class\"}");
                return;
            }
        } else if (user.getRoleId() == 3) { // Student
            if (!teamService.isStudentInClass(user.getUserId(), classId)) {
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                response.setContentType("application/json");
                response.getWriter().write("{\"error\": \"You are not enrolled in this class\"}");
                return;
            }
        } else {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"You do not have permission to access this page\"}");
            return;
        }

        List<Team> teams = teamService.getTeamsByClassId(classId);
        if (teams == null) {
            teams = new ArrayList<>(); // Avoid null pointer
        }
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        new Gson().toJson(teams, response.getWriter());
    } catch (NumberFormatException e) {
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        response.setContentType("application/json");
        response.getWriter().write("{\"error\": \"Invalid class ID\"}");
    } catch (Exception e) {
        LOGGER.log(Level.SEVERE, "Error fetching teams", e);
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        response.setContentType("application/json");
        response.getWriter().write("{\"error\": \"Error fetching teams: " + e.getMessage() + "\"}");
    }
}
    private void handleExportClass(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        try {
            int classId = Integer.parseInt(request.getParameter("class_id"));
            List<ClassStudent> students = teamService.getStudentsByClassId(classId);
            if (students == null || students.isEmpty()) {
                LOGGER.log(Level.INFO, "No students found for classId: " + classId);
                request.setAttribute("teamError", "No students found in this class");
                request.setAttribute("teamTab", "team");
                request.getRequestDispatcher("/classTabPage").forward(request, response);
                return;
            }

            try (Workbook workbook = new XSSFWorkbook()) {
                Sheet sheet = workbook.createSheet("Class Roster");
                Row headerRow = sheet.createRow(0);
                String[] headers = {"email", "full_name", "current_team", "isLeader"};
                for (int i = 0; i < headers.length; i++) {
                    Cell cell = headerRow.createCell(i);
                    cell.setCellValue(headers[i]);
                }

                int rowNum = 1;
                for (ClassStudent student : students) {
                    Row row = sheet.createRow(rowNum++);
                    row.createCell(0).setCellValue(student.getEmail());
                    row.createCell(1).setCellValue(student.getFullName());
                    row.createCell(2).setCellValue(student.getTeamName() != null ? student.getTeamName() : "");
                    row.createCell(3).setCellValue(student.getIsLeader() != null ? student.getIsLeader() : "no");
                }

                for (int i = 0; i < headers.length; i++) {
                    sheet.autoSizeColumn(i);
                }

                response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
                response.setHeader("Content-Disposition", "attachment; filename=class_" + classId + "_roster.xlsx");

                try (OutputStream out = response.getOutputStream()) {
                    workbook.write(out);
                    out.flush();
                }
            }
        } catch (NumberFormatException e) {
            LOGGER.log(Level.WARNING, "Invalid class ID format: " + request.getParameter("class_id"), e);
            request.setAttribute("teamError", "Invalid class ID");
            request.setAttribute("teamTab", "team");
            request.getRequestDispatcher("/classTabPage").forward(request, response);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error exporting class roster for classId: " + request.getParameter("class_id"), e);
            request.setAttribute("teamError", "Error exporting class roster: " + e.getMessage());
            request.setAttribute("teamTab", "team");
            request.getRequestDispatcher("/classTabPage").forward(request, response);
        }
    }

    private void handleImportClass(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int classId = Integer.parseInt(request.getParameter("class_id"));
            Part filePart = request.getPart("file");
            if (filePart == null || filePart.getSize() == 0) {
                request.setAttribute("teamError", "No file uploaded");
                handleTeamList(request, response);
                return;
            }

            Class classObj = teamService.getClassById(classId);
            if (classObj == null) {
                request.setAttribute("teamError", "Class not found");
                handleTeamList(request, response);
                return;
            }

            try (InputStream fileContent = filePart.getInputStream();
                 Workbook workbook = new XSSFWorkbook(fileContent)) {
                Sheet sheet = workbook.getSheetAt(0);
                List<String> errors = new ArrayList<>();
                Map<String, Integer> teamLeaderCount = new HashMap<>();

                for (Row row : sheet) {
                    if (row.getRowNum() == 0) continue;
                    Cell teamNameCell = row.getCell(2);
                    Cell isLeaderCell = row.getCell(3);
                    String teamName = (teamNameCell != null) ? getCellValueAsString(teamNameCell) : null;
                    String isLeaderVal = (isLeaderCell != null) ? getCellValueAsString(isLeaderCell) : "no";
                    if (teamName != null && !teamName.trim().isEmpty() && "yes".equalsIgnoreCase(isLeaderVal)) {
                        teamLeaderCount.put(teamName, teamLeaderCount.getOrDefault(teamName, 0) + 1);
                    }
                }

                for (Map.Entry<String, Integer> entry : teamLeaderCount.entrySet()) {
                    if (entry.getValue() > 1) {
                        errors.add("Team " + entry.getKey() + " has more than one leader in the import file.");
                    }
                }

                if (!errors.isEmpty()) {
                    request.setAttribute("teamImportErrors", errors);
                } else {
                    for (Row row : sheet) {
                        if (row.getRowNum() == 0) continue;
                        Cell emailCell = row.getCell(0);
                        Cell fullNameCell = row.getCell(1);
                        Cell teamNameCell = row.getCell(2);
                        Cell isLeaderCell = row.getCell(3);
                        if (emailCell == null || fullNameCell == null) {
                            errors.add("Missing email or full name in row " + (row.getRowNum() + 1));
                            continue;
                        }
                        String email = getCellValueAsString(emailCell);
                        String fullName = getCellValueAsString(fullNameCell);
                        String teamName = (teamNameCell != null) ? getCellValueAsString(teamNameCell) : null;
                        String isLeader = (isLeaderCell != null) ? getCellValueAsString(isLeaderCell) : "no";
                        if (email == null || email.trim().isEmpty() || fullName == null || fullName.trim().isEmpty()) {
                            errors.add("Invalid email or full name in row " + (row.getRowNum() + 1));
                            continue;
                        }
                        if (!email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
                            errors.add("Invalid email format in row " + (row.getRowNum() + 1) + ": " + email);
                            continue;
                        }
                        User existingUser = teamDBContext.getUserByEmail(email);
                        int studentId;
                        User newUser = null;
                        if (existingUser == null) {
                            String password = teamDBContext.generateRandomPassword(8);
                            newUser = teamDBContext.createUser(email, fullName, password);
                            if (newUser == null) {
                                errors.add("Failed to create user for email in row " + (row.getRowNum() + 1) + ": " + email);
                                continue;
                            }
                            studentId = newUser.getUserId();
                            try {
                                emailService.sendWelcomeEmail(newUser, password, classObj, teamName);
                            } catch (Exception e) {
                                errors.add("Error sending welcome email to in row " + (row.getRowNum() + 1) + ": " + email);
                            }
                        } else {
                            studentId = existingUser.getUserId();
                        }
                        if (!teamDBContext.isStudentInClass(studentId, classId)) {
                            teamDBContext.addStudentToClass(studentId, classId);
                        }
                        if (teamName != null && !teamName.trim().isEmpty()) {
                            int teamId = teamDBContext.getTeamIdByNameAndClass(teamName, classId);
                            if (teamId == -1) {
                                teamId = teamDBContext.getOrCreateTeam(teamName, classId);
                                if (teamId == -1) {
                                    errors.add("Failed to create or get team in row " + (row.getRowNum() + 1) + ": " + teamName);
                                    continue;
                                }
                            }
                            teamDBContext.updateStudentTeam(studentId, classId, teamId, isLeader);
                        } else {
                            teamDBContext.updateStudentTeam(studentId, classId, null, null);
                        }
                    }
                    if (!errors.isEmpty()) {
                        request.setAttribute("teamImportErrors", errors);
                    } else {
                        request.setAttribute("teamMessage", "Import successful!");
                    }
                }

                // Kiểm tra nếu là AJAX
                String requestedWith = request.getHeader("X-Requested-With");
                if ("XMLHttpRequest".equalsIgnoreCase(requestedWith)) {
                    List<Team> teams = teamService.getTeamsByClassId(classId);
                    List<ClassStudent> waitingList = teamService.getWaitingListStudents(classId);
                    request.setAttribute("classObj", classObj);
                    request.setAttribute("teams", teams);
                    request.setAttribute("waitingList", waitingList);
                    request.getRequestDispatcher("/teamList.jsp").forward(request, response);
                    return;
                } else {
                    response.sendRedirect(request.getContextPath() + "/classTabPage?class_id=" + classId + "&tab=team");
                }
            }
        } catch (NumberFormatException e) {
            LOGGER.log(Level.WARNING, "Invalid class ID format", e);
            request.setAttribute("teamError", "Invalid class ID");
            handleTeamList(request, response);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error in handleImportClass", e);
            request.setAttribute("teamError", "Error importing class: " + e.getMessage());
            handleTeamList(request, response);
        }
    }

    private void handleEditTeamName(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int teamId = Integer.parseInt(request.getParameter("team_id"));
            int classId = Integer.parseInt(request.getParameter("class_id"));
            String newName = request.getParameter("team_name");

            // Validate input
            if (newName == null || newName.trim().isEmpty()) {
                request.setAttribute("teamError", "Team name cannot be empty!");
                handleTeamList(request, response);
                return;
            }

            newName = newName.trim();

            // Check if name is too long
            if (newName.length() > 100) {
                request.setAttribute("teamError", "Team name is too long! Maximum 100 characters.");
                handleTeamList(request, response);
                return;
            }

            boolean updated = teamDBContext.updateTeamName(teamId, newName);

            if (!updated) {
                request.setAttribute("teamError", "Team name already exists in this class! Please choose a different name.");
            } else {
                request.setAttribute("teamMessage", "Team name updated successfully!");
                LOGGER.info("Team name updated successfully. Team ID: " + teamId + ", New name: " + newName);
            }

            // Kiểm tra nếu là AJAX
            String requestedWith = request.getHeader("X-Requested-With");
            if ("XMLHttpRequest".equalsIgnoreCase(requestedWith)) {
                List<Team> teams = teamService.getTeamsByClassId(classId);
                List<ClassStudent> waitingList = teamService.getWaitingListStudents(classId);
                Class classObj = teamService.getClassById(classId);
                request.setAttribute("classObj", classObj);
                request.setAttribute("teams", teams);
                request.setAttribute("waitingList", waitingList);
                request.getRequestDispatcher("/teamList.jsp").forward(request, response);
                return;
            } else {
                response.sendRedirect(request.getContextPath() + "/classTabPage?class_id=" + classId + "&tab=team");
            }
        } catch (NumberFormatException e) {
            LOGGER.log(Level.SEVERE, "Invalid team ID or class ID format", e);
            request.setAttribute("teamError", "Invalid team ID or class ID!");
            handleTeamList(request, response);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error editing team name", e);
            request.setAttribute("teamError", "Error updating team name: " + e.getMessage());
            handleTeamList(request, response);
        }
    }

    private void handleTransferStudent(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String classIdStr = request.getParameter("class_id");
            String studentIdStr = request.getParameter("student_id");
            String newTeamIdStr = request.getParameter("new_team_id");
            String isLeader = request.getParameter("isLeader");

            if (classIdStr == null || classIdStr.trim().isEmpty()) {
                request.setAttribute("teamError", "Class ID is required");
                handleTeamList(request, response);
                return;
            }
            if (studentIdStr == null || studentIdStr.trim().isEmpty()) {
                request.setAttribute("teamError", "Student ID is required");
                handleTeamList(request, response);
                return;
            }
            if (newTeamIdStr == null || newTeamIdStr.trim().isEmpty()) {
                request.setAttribute("teamError", "Target team is required");
                handleTeamList(request, response);
                return;
            }

            int classId = Integer.parseInt(classIdStr);
            int studentId = Integer.parseInt(studentIdStr);
            int newTeamId = Integer.parseInt(newTeamIdStr);

            if (newTeamId != 0) {
                long leaderCount = teamService.getLeaderCount(newTeamId, classId);
                if ("yes".equalsIgnoreCase(isLeader) && leaderCount > 0) {
                    request.setAttribute("teamError", "Selected team already has a leader");
                    handleTeamList(request, response);
                    return;
                }
            }

            teamService.transferStudent(studentId, classId, newTeamId, isLeader != null ? isLeader : "no");

            // Kiểm tra nếu là AJAX
            String requestedWith = request.getHeader("X-Requested-With");
            if ("XMLHttpRequest".equalsIgnoreCase(requestedWith)) {
                List<Team> teams = teamService.getTeamsByClassId(classId);
                List<ClassStudent> waitingList = teamService.getWaitingListStudents(classId);
                Class classObj = teamService.getClassById(classId);
                request.setAttribute("classObj", classObj);
                request.setAttribute("teams", teams);
                request.setAttribute("waitingList", waitingList);
                request.setAttribute("teamMessage", "Student transferred successfully!");
                request.getRequestDispatcher("/teamList.jsp").forward(request, response);
                return;
            } else {
                response.sendRedirect(request.getContextPath() + "/classTabPage?class_id=" + classId + "&tab=team");
            }
        } catch (NumberFormatException e) {
            LOGGER.log(Level.SEVERE, "Error parsing integer parameters", e);
            request.setAttribute("teamError", "Invalid parameter format: " + e.getMessage());
            handleTeamList(request, response);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error transferring student", e);
            request.setAttribute("teamError", "Error transferring student: " + e.getMessage());
            handleTeamList(request, response);
        }
    }

    private void handleRemoveStudent(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int classId = Integer.parseInt(request.getParameter("class_id"));
            int studentId = Integer.parseInt(request.getParameter("student_id"));

            teamService.transferStudent(studentId, classId, 0, null);

            // Kiểm tra nếu là AJAX
            String requestedWith = request.getHeader("X-Requested-With");
            if ("XMLHttpRequest".equalsIgnoreCase(requestedWith)) {
                List<Team> teams = teamService.getTeamsByClassId(classId);
                List<ClassStudent> waitingList = teamService.getWaitingListStudents(classId);
                Class classObj = teamService.getClassById(classId);
                request.setAttribute("classObj", classObj);
                request.setAttribute("teams", teams);
                request.setAttribute("waitingList", waitingList);
                request.setAttribute("teamMessage", "Student moved to Waiting List successfully!");
                request.getRequestDispatcher("/teamList.jsp").forward(request, response);
                return;
            } else {
                response.sendRedirect(request.getContextPath() + "/classTabPage?class_id=" + classId + "&tab=team");
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error removing student", e);
            request.setAttribute("teamError", "Error removing student: " + e.getMessage());
            handleTeamList(request, response);
        }
    }

    private String getCellValueAsString(Cell cell) {
        if (cell == null) return null;
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                return String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return null;
        }
    }
}