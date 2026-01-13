package Controller;

import dal.ClassDBContext;
import dal.SettingDBContext;
import dal.UserDBContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import model.Setting;
import model.User;
import java.sql.Timestamp;
@WebServlet(name = "ClassDetailController", urlPatterns = {"/admin/classDetail"})
public class ClassController extends HttpServlet {

    private ClassDBContext classDAO;
    private SettingDBContext subjectDAO;
    private UserDBContext userDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        classDAO = new ClassDBContext();
        subjectDAO = new SettingDBContext();
        userDAO = new UserDBContext();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String classIdParam = request.getParameter("id");

        if ("edit".equals(action)) {
            if (classIdParam == null) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing class ID");
                return;
            }
            showEditForm(request, response, classIdParam);
            return;
        }

        if ("addMilestone".equals(action)) {
            if (classIdParam == null) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing class ID");
                return;
            }
            addMilestoneToClass(request, response);
            return;
        }

        if ("editMilestone".equals(action)) {
            if (classIdParam == null) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing class ID");
                return;
            }
            editMilestone(request, response);
            return;
        }

        listClasses(request, response);
    }

    private void listClasses(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String keyword = request.getParameter("keyword") == null ? "" : request.getParameter("keyword");
        String order = request.getParameter("order") == null ? "asc" : request.getParameter("order");

        int page = 1;
        if (request.getParameter("page") != null) {
            try {
                page = Integer.parseInt(request.getParameter("page"));
                if (page < 1) {
                    page = 1;
                }
            } catch (NumberFormatException e) {
                page = 1;
            }
        }

        int pageSize = 4;
        int totalClasses = classDAO.countClasses(keyword);
        int totalPages = (totalClasses > 0) ? (int) Math.ceil((double) totalClasses / pageSize) : 1;

        if (page > totalPages && totalPages > 0) {
            page = totalPages;
        }

        int offset = (page - 1) * pageSize;
        List<Map<String, Object>> classList = classDAO.getClassesByKeywordPaging(keyword, offset, pageSize, "class_id", order);

        request.setAttribute("classList", classList);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("keyword", keyword);
        request.setAttribute("order", order);

        request.getRequestDispatcher("/admin/classList.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response, String classIdParam)
            throws ServletException, IOException {
        try {
            int classId = Integer.parseInt(classIdParam);
            Map<String, Object> clazz = classDAO.getClassById(classId);
            if (clazz == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Class not found");
                return;
            }

            // Lấy subject_id từ class để load milestone phù hợp
            int subjectId = (Integer) clazz.get("subjectId");
            
            List<Setting> subjects = classDAO.getSubjects();
            List<User> teachers = userDAO.getUsersByRoleId(2);
            List<Map<String, Object>> assignedMilestones = classDAO.getMilestonesByClassId(classId);
            
            // Chỉ load milestone chưa được assign và thuộc subject của class này
            List<Map<String, Object>> unassignedMilestones = classDAO.getMilestonesNotAssignedToClass(classId);
            
            // Load tất cả milestone của subject này để dùng cho combo box edit
            List<Map<String, Object>> allMilestonesForSubject = classDAO.getMilestonesBySubjectId(subjectId);

            // Giữ lại thông báo success/error nếu có
            Object success = request.getAttribute("success");
            Object error = request.getAttribute("error");
            if (success != null) request.setAttribute("success", success);
            if (error != null) request.setAttribute("error", error);

            request.setAttribute("clazz", clazz);
            request.setAttribute("subjects", subjects);
            request.setAttribute("teachers", teachers);
            request.setAttribute("assignedMilestones", assignedMilestones);
            request.setAttribute("unassignedMilestones", unassignedMilestones);
            request.setAttribute("allMilestonesForSubject", allMilestonesForSubject);

            request.getRequestDispatcher("/admin/classDetail.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid class ID");
        }
    }

private void addMilestoneToClass(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    try {
        int classId = Integer.parseInt(request.getParameter("classId"));
        int assignmentId = Integer.parseInt(request.getParameter("assignmentId"));
        String description = request.getParameter("description");
        String startIn = request.getParameter("startIn");
        String deadline = request.getParameter("deadline");
        String status = request.getParameter("status");

        // Validate input
        if (description == null || description.trim().isEmpty()) {
            request.setAttribute("addMilestoneError", "Description is required");
            showEditForm(request, response, String.valueOf(classId));
            return;
        }
        if (startIn == null || startIn.trim().isEmpty()) {
            request.setAttribute("addMilestoneError", "Start date is required");
            showEditForm(request, response, String.valueOf(classId));
            return;
        }
        if (deadline == null || deadline.trim().isEmpty()) {
            request.setAttribute("addMilestoneError", "Deadline is required");
            showEditForm(request, response, String.valueOf(classId));
            return;
        }
        if (status == null || status.trim().isEmpty()) {
            request.setAttribute("addMilestoneError", "Status is required");
            showEditForm(request, response, String.valueOf(classId));
            return;
        }

        // Validate deadline > hôm nay (chỉ ngày)
        java.time.LocalDate today = java.time.LocalDate.now();
        java.time.LocalDate deadlineDate = java.time.LocalDate.parse(deadline.substring(0, 10));
        if (!deadlineDate.isAfter(today)) {
            request.setAttribute("addMilestoneError", "Deadline must be after today.");
            showEditForm(request, response, String.valueOf(classId));
            return;
        }

        // Convert datetime-local format (yyyy-MM-ddTHH:mm) to yyyy-MM-dd HH:mm:ss
        String formattedStartIn = startIn.replace("T", " ") + ":00";
        String formattedDeadline = deadline.replace("T", " ") + ":00";

        // Validate the converted format
        try {
            Timestamp.valueOf(formattedStartIn);
            Timestamp.valueOf(formattedDeadline);
        } catch (IllegalArgumentException e) {
            request.setAttribute("addMilestoneError", "Invalid date format. Use yyyy-MM-dd HH:mm:ss");
            showEditForm(request, response, String.valueOf(classId));
            return;
        }

        boolean success = classDAO.addMilestoneToClass(classId, assignmentId, description, formattedStartIn, formattedDeadline, status);

        if (success) {
            request.setAttribute("addMilestoneSuccess", "Milestone added successfully!");
        } else {
            request.setAttribute("addMilestoneError", "Failed to add milestone");
        }
        showEditForm(request, response, String.valueOf(classId));
    } catch (Exception e) {
        e.printStackTrace();
        request.setAttribute("addMilestoneError", "Error: " + e.getMessage());
        showEditForm(request, response, request.getParameter("classId"));
    }
}

private void editMilestone(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    try {
        int classId = Integer.parseInt(request.getParameter("classId"));
        int milestoneId = Integer.parseInt(request.getParameter("milestoneId"));
        int assignmentId = Integer.parseInt(request.getParameter("assignmentId"));
        String description = request.getParameter("description");
        String startIn = request.getParameter("startIn");
        String deadline = request.getParameter("deadline");
        String status = request.getParameter("status");

        // Validate input
        if (description == null || description.trim().isEmpty()) {
            request.getSession().setAttribute("editMilestoneError", "Description is required");
            response.sendRedirect(request.getContextPath() + "/admin/classDetail?action=edit&id=" + classId);
            return;
        }
        if (startIn == null || startIn.trim().isEmpty()) {
            request.getSession().setAttribute("editMilestoneError", "Start date is required");
            response.sendRedirect(request.getContextPath() + "/admin/classDetail?action=edit&id=" + classId);
            return;
        }
        if (deadline == null || deadline.trim().isEmpty()) {
            request.getSession().setAttribute("editMilestoneError", "Deadline is required");
            response.sendRedirect(request.getContextPath() + "/admin/classDetail?action=edit&id=" + classId);
            return;
        }
        if (status == null || status.trim().isEmpty()) {
            request.getSession().setAttribute("editMilestoneError", "Status is required");
            response.sendRedirect(request.getContextPath() + "/admin/classDetail?action=edit&id=" + classId);
            return;
        }

        // Validate deadline > hôm nay (chỉ ngày)
        java.time.LocalDate today = java.time.LocalDate.now();
        java.time.LocalDate deadlineDate = java.time.LocalDate.parse(deadline.substring(0, 10));
        if (!deadlineDate.isAfter(today)) {
            request.getSession().setAttribute("editMilestoneError", "Deadline must be after today.");
            response.sendRedirect(request.getContextPath() + "/admin/classDetail?action=edit&id=" + classId);
            return;
        }

        // Convert datetime-local format (yyyy-MM-ddTHH:mm) to yyyy-MM-dd HH:mm:ss
        String formattedStartIn = startIn.replace("T", " ") + ":00";
        String formattedDeadline = deadline.replace("T", " ") + ":00";

        // Validate the converted format
        try {
            Timestamp.valueOf(formattedStartIn);
            Timestamp.valueOf(formattedDeadline);
        } catch (IllegalArgumentException e) {
            request.getSession().setAttribute("editMilestoneError", "Invalid date format. Use yyyy-MM-dd HH:mm:ss");
            response.sendRedirect(request.getContextPath() + "/admin/classDetail?action=edit&id=" + classId);
            return;
        }

        boolean success = classDAO.updateMilestone(milestoneId, classId, assignmentId, description, formattedStartIn, formattedDeadline, status);

        if (success) {
            request.getSession().setAttribute("editMilestoneSuccess", "Milestone updated successfully!");
        } else {
            request.getSession().setAttribute("editMilestoneError", "Failed to update milestone");
        }

        response.sendRedirect(request.getContextPath() + "/admin/classDetail?action=edit&id=" + classId);
    } catch (Exception e) {
        e.printStackTrace();
        request.getSession().setAttribute("editMilestoneError", "Error: " + e.getMessage());
        response.sendRedirect(request.getContextPath() + "/admin/classDetail?action=edit&id=" + request.getParameter("classId"));
    }
}

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("update".equalsIgnoreCase(action)) {
            updateClass(request, response);
        } else if ("editMilestone".equalsIgnoreCase(action)) {
            editMilestone(request, response);
        } else if ("addMilestone".equalsIgnoreCase(action)) {
            addMilestoneToClass(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid action");
        }
    }

    private void updateClass(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int classId = Integer.parseInt(request.getParameter("id"));
            String className = request.getParameter("className");
            String subjectId = request.getParameter("subjectId");
            String teacherId = request.getParameter("teacherId");
            String status = request.getParameter("status");

            if (className == null || className.trim().isEmpty()) {
                request.setAttribute("editClassError", "Class name is required");
                showEditForm(request, response, String.valueOf(classId));
                return;
            }
            
            // Check duplicate class name excluding current class
        if (classDAO.isClassNameExists(className, classId)) {
            request.setAttribute("editClassErrorName", "Class name already exists");
            showEditForm(request, response, String.valueOf(classId));
            return;
        }
        
            if (subjectId == null || subjectId.trim().isEmpty()) {
                request.setAttribute("editClassError", "Subject is required");
                showEditForm(request, response, String.valueOf(classId));
                return;
            }
            if (teacherId == null || teacherId.trim().isEmpty()) {
                request.setAttribute("editClassError", "Teacher is required");
                showEditForm(request, response, String.valueOf(classId));
                return;
            }
            if (status == null || status.trim().isEmpty()) {
                request.setAttribute("editClassError", "Status is required");
                showEditForm(request, response, String.valueOf(classId));
                return;
            }

            boolean success = classDAO.updateClass(classId, className, Integer.parseInt(subjectId), Integer.parseInt(teacherId), status);

            if (success) {
                request.setAttribute("editClassSuccess", "Class updated successfully!");
                response.sendRedirect(request.getContextPath() + "/admin/classDetail");
            } else {
                request.setAttribute("editClassError", "Failed to update class");
                showEditForm(request, response, String.valueOf(classId));
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("editClassError", "Error: " + e.getMessage());
            showEditForm(request, response, request.getParameter("id"));
        }
    }

    @Override
    public String getServletInfo() {
        return "Handles class management and displays class list";
    }
}