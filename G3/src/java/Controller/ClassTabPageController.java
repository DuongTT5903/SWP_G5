package Controller;

import dal.ClassDBContext;
import dal.TeamDBContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet(name = "ClassTabPageController", urlPatterns = {"/classTabPage"})
public class ClassTabPageController extends HttpServlet {
    private final ClassDBContext classDB = new ClassDBContext();
    private final TeamDBContext teamDB = new TeamDBContext();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String classIdParam = request.getParameter("class_id");
        if (classIdParam == null || classIdParam.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing class_id");
            return;
        }
        int classId;
        try {
            classId = Integer.parseInt(classIdParam);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid class_id");
            return;
        }
        
        // Lấy thông tin class
        Map<String, Object> classObj = classDB.getClassById(classId);
        if (classObj == null || classObj.isEmpty()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Class not found");
            return;
        }
        
        // Lấy milestone
        List<Map<String, Object>> milestones = classDB.getMilestonesByClassId(classId);
        // Lấy milestone theo subject của class
        int subjectId = classObj.get("subjectId") != null ? (int) classObj.get("subjectId") : -1;
        List<Map<String, Object>> allMilestonesForSubject = classDB.getMilestonesBySubjectId(subjectId);

        request.setAttribute("classObj", classObj);
        request.setAttribute("milestones", milestones);
        request.setAttribute("allMilestonesForSubject", allMilestonesForSubject);
        
        // Kiểm tra thông báo từ redirect
        String teamMessage = request.getParameter("teamMessage");
        if (teamMessage != null && !teamMessage.isEmpty()) {
            request.setAttribute("teamMessage", teamMessage);
        }
        String teamError = request.getParameter("teamError");
        if (teamError != null && !teamError.isEmpty()) {
            request.setAttribute("teamError", teamError);
        }
        
        request.getRequestDispatcher("/classTabPage.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        model.User user = (model.User) request.getSession().getAttribute("user");
        int roleId = (user != null) ? user.getRoleId() : -1;

        if (roleId != 2) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Permission denied");
            return;
        }

        if ("addMilestone".equals(action)) {
            try {
                int classId = Integer.parseInt(request.getParameter("classId"));
                String assignmentId = request.getParameter("assignmentId");
                String description = request.getParameter("description");
                String startIn = request.getParameter("startIn");
                String deadline = request.getParameter("deadline");
                String status = request.getParameter("status");

                // Validate input
                if (assignmentId == null || assignmentId.trim().isEmpty()) {
                    request.setAttribute("addMilestoneError", "Milestone name is required");
                    doGet(request, response);
                    return;
                }
                if (description == null || description.trim().isEmpty()) {
                    request.setAttribute("addMilestoneError", "Description is required");
                    doGet(request, response);
                    return;
                }
                if (startIn == null || startIn.trim().isEmpty()) {
                    request.setAttribute("addMilestoneError", "Start date is required");
                    doGet(request, response);
                    return;
                }
                if (deadline == null || deadline.trim().isEmpty()) {
                    request.setAttribute("addMilestoneError", "Deadline is required");
                    doGet(request, response);
                    return;
                }
                if (status == null || status.trim().isEmpty()) {
                    request.setAttribute("addMilestoneError", "Status is required");
                    doGet(request, response);
                    return;
                }

                java.time.LocalDate today = java.time.LocalDate.now();
                java.time.LocalDate deadlineDate = java.time.LocalDate.parse(deadline.substring(0, 10));
                if (!deadlineDate.isAfter(today)) {
                    request.setAttribute("addMilestoneError", "Deadline must be after today.");
                    doGet(request, response);
                    return;
                }

                String formattedStartIn = startIn.replace("T", " ") + ":00";
                String formattedDeadline = deadline.replace("T", " ") + ":00";

                try {
                    java.sql.Timestamp.valueOf(formattedStartIn);
                    java.sql.Timestamp.valueOf(formattedDeadline);
                } catch (IllegalArgumentException e) {
                    request.setAttribute("addMilestoneError", "Invalid date format. Use yyyy-MM-dd HH:mm:ss");
                    doGet(request, response);
                    return;
                }

                int assignmentIdInt = Integer.parseInt(assignmentId);
                boolean success = classDB.addMilestoneToClass(classId, assignmentIdInt, description, formattedStartIn, formattedDeadline, status);

                if (success) {
                    request.setAttribute("addMilestoneSuccess", "Milestone added successfully!");
                } else {
                    request.setAttribute("addMilestoneError", "Failed to add milestone");
                }
                doGet(request, response);
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("addMilestoneError", "Error: " + e.getMessage());
                doGet(request, response);
            }
        } else if ("editMilestone".equals(action)) {
            try {
                int classId = Integer.parseInt(request.getParameter("classId"));
                int milestoneId = Integer.parseInt(request.getParameter("milestoneId"));
                String assignmentId = request.getParameter("assignmentId");
                String description = request.getParameter("description");
                String startIn = request.getParameter("startIn");
                String deadline = request.getParameter("deadline");
                String status = request.getParameter("status");

                if (assignmentId == null || assignmentId.trim().isEmpty()) {
                    request.getSession().setAttribute("editMilestoneError", "Milestone name is required");
                    response.sendRedirect(request.getContextPath() + "/classTabPage?class_id=" + classId);
                    return;
                }
                if (description == null || description.trim().isEmpty()) {
                    request.getSession().setAttribute("editMilestoneError", "Description is required");
                    response.sendRedirect(request.getContextPath() + "/classTabPage?class_id=" + classId);
                    return;
                }
                if (startIn == null || startIn.trim().isEmpty()) {
                    request.getSession().setAttribute("editMilestoneError", "Start date is required");
                    response.sendRedirect(request.getContextPath() + "/classTabPage?class_id=" + classId);
                    return;
                }
                if (deadline == null || deadline.trim().isEmpty()) {
                    request.getSession().setAttribute("editMilestoneError", "Deadline is required");
                    response.sendRedirect(request.getContextPath() + "/classTabPage?class_id=" + classId);
                    return;
                }
                if (status == null || status.trim().isEmpty()) {
                    request.getSession().setAttribute("editMilestoneError", "Status is required");
                    response.sendRedirect(request.getContextPath() + "/classTabPage?class_id=" + classId);
                    return;
                }

                java.time.LocalDate today = java.time.LocalDate.now();
                java.time.LocalDate deadlineDate = java.time.LocalDate.parse(deadline.substring(0, 10));
                if (!deadlineDate.isAfter(today)) {
                    request.getSession().setAttribute("editMilestoneError", "Deadline must be after today.");
                    response.sendRedirect(request.getContextPath() + "/classTabPage?class_id=" + classId);
                    return;
                }

                String formattedStartIn = startIn.replace("T", " ") + ":00";
                String formattedDeadline = deadline.replace("T", " ") + ":00";

                try {
                    java.sql.Timestamp.valueOf(formattedStartIn);
                    java.sql.Timestamp.valueOf(formattedDeadline);
                } catch (IllegalArgumentException e) {
                    request.getSession().setAttribute("editMilestoneError", "Invalid date format. Use yyyy-MM-dd HH:mm:ss");
                    response.sendRedirect(request.getContextPath() + "/classTabPage?class_id=" + classId);
                    return;
                }

                int assignmentIdInt = Integer.parseInt(assignmentId);
                boolean success = classDB.updateMilestone(milestoneId, classId, assignmentIdInt, description, formattedStartIn, formattedDeadline, status);

                if (success) {
                    request.getSession().setAttribute("editMilestoneSuccess", "Milestone updated successfully!");
                } else {
                    request.getSession().setAttribute("editMilestoneError", "Failed to update milestone");
                }
                response.sendRedirect(request.getContextPath() + "/classTabPage?class_id=" + classId);
            } catch (Exception e) {
                e.printStackTrace();
                request.getSession().setAttribute("editMilestoneError", "Error: " + e.getMessage());
                response.sendRedirect(request.getContextPath() + "/classTabPage?class_id=" + request.getParameter("classId"));
            }
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid action");
        }
    }
}