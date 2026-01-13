package Controller;

import dal.TeamDBContext;
import model.Class;
import model.ClassStudent;
import model.Team;
import model.User;
import Service.TeamService;
import Service.EmailService;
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

@WebServlet(name = "AdminTeamController", urlPatterns = {"/admin/team"})
@MultipartConfig
public class AdminTeamController extends HttpServlet {
    private final TeamService teamService = new TeamService();
    private final TeamDBContext teamDBContext = new TeamDBContext();
    private final EmailService emailService = new EmailService();
    private static final Logger LOGGER = Logger.getLogger(AdminTeamController.class.getName());

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";
        switch (action) {
            case "export":
                handleExportClass(request, response);
                break;
            case "remove":
                handleRemoveStudent(request, response);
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
        String classIdParam = request.getParameter("class_id");
        if (classIdParam == null || classIdParam.trim().isEmpty()) {
            request.setAttribute("teamError", "Class ID is required");
            request.setAttribute("teamTab", "team");
            request.getRequestDispatcher("/admin/classDetail").forward(request, response);
            return;
        }
        int classId = Integer.parseInt(classIdParam);
        Class classObj = teamService.getClassById(classId);
        List<Team> teams = teamService.getTeamsByClassId(classId);
        List<ClassStudent> waitingList = teamService.getWaitingListStudents(classId);
        request.setAttribute("classObj", classObj);
        request.setAttribute("teams", teams);
        request.setAttribute("waitingList", waitingList);
        request.getRequestDispatcher("/admin/classTeamTab.jsp").forward(request, response);
    }

    private void handleTransferStudent(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int classId = Integer.parseInt(request.getParameter("class_id"));
            int studentId = Integer.parseInt(request.getParameter("student_id"));
            int newTeamId = Integer.parseInt(request.getParameter("new_team_id"));
            String isLeader = request.getParameter("isLeader");

            if (newTeamId != 0) {
                long leaderCount = teamService.getLeaderCount(newTeamId, classId);
                if ("yes".equalsIgnoreCase(isLeader) && leaderCount > 0) {
                    request.setAttribute("teamError", "Selected team already has a leader");
                    handleTeamList(request, response);
                    return;
                }
            }

            teamService.transferStudent(studentId, classId, newTeamId, isLeader != null ? isLeader : "no");
            request.setAttribute("teamMessage", "Student transferred successfully!");
            handleTeamList(request, response);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error transferring student", e);
            request.setAttribute("teamError", "Error transferring student: " + e.getMessage());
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

            handleTeamList(request, response);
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

    private void handleExportClass(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        try {
            int classId = Integer.parseInt(request.getParameter("class_id"));
            List<ClassStudent> students = teamService.getStudentsByClassId(classId);
            try (Workbook workbook = new XSSFWorkbook()) {
                Sheet sheet = workbook.createSheet("Class Roster");
                Row headerRow = sheet.createRow(0);
                String[] headers = {"email", "full_name", "current_team", "isLeader"};
                for (int i = 0; i < headers.length; i++) {
                    Cell cell = headerRow.createCell(i);
                    cell.setCellValue(headers[i]);
                }
                if (students != null && !students.isEmpty()) {
                    int rowNum = 1;
                    for (ClassStudent student : students) {
                        Row row = sheet.createRow(rowNum++);
                        row.createCell(0).setCellValue(student.getEmail());
                        row.createCell(1).setCellValue(student.getFullName());
                        row.createCell(2).setCellValue(student.getTeamName() != null ? student.getTeamName() : "");
                        row.createCell(3).setCellValue(student.getIsLeader() != null ? student.getIsLeader() : "no");
                    }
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
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error exporting class roster", e);
            request.setAttribute("teamError", "Error exporting class roster: " + e.getMessage());
            request.setAttribute("teamTab", "team");
            request.getRequestDispatcher("/admin/classDetail").forward(request, response);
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
                    handleTeamList(request, response);
                    return;
                }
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
                            emailService.sendWelcomeEmail(newUser, password, teamService.getClassById(classId), teamName);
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
                handleTeamList(request, response);
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error importing class", e);
            request.setAttribute("teamError", "Error importing class: " + e.getMessage());
            handleTeamList(request, response);
        }
    }

    private void handleRemoveStudent(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int classId = Integer.parseInt(request.getParameter("class_id"));
            int studentId = Integer.parseInt(request.getParameter("student_id"));
            teamService.transferStudent(studentId, classId, 0, null);

            request.setAttribute("teamMessage", "Student moved to Waiting List successfully!");
            handleTeamList(request, response);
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
                return cell.getStringCellValue();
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
