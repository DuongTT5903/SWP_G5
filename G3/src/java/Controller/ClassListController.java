package Controller;

import dal.ClassDBContext;
import dal.SettingDBContext;
import dal.UserDBContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import model.Setting;
import model.User;

@WebServlet(name = "ClassListController", urlPatterns = {"/admin/ClassList"})
public class ClassListController extends HttpServlet {

    private ClassDBContext classDB;
    private SettingDBContext subjectDAO;
    private UserDBContext userDAO;

    @Override
    public void init() throws ServletException {
        classDB = new ClassDBContext();
        subjectDAO = new SettingDBContext();
        userDAO = new UserDBContext();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        String action = request.getParameter("action");
        String keyword = request.getParameter("keyword");
        String order = request.getParameter("order") != null ? request.getParameter("order") : "asc";
        String pageStr = request.getParameter("page");
        int page = pageStr != null ? Integer.parseInt(pageStr) : 1;
        int pageSize = 5;

        // Load or retrieve subjects and teachers from session
        List<Setting> subjects = (List<Setting>) session.getAttribute("subjects");
        List<User> teachers = (List<User>) session.getAttribute("teachers");

        // Load data if not in session
        if (subjects == null || teachers == null) {
            subjects = classDB.getSubjects(); // Sử dụng classDB thay vì subjectDAO để nhất quán
            teachers = userDAO.getUsersByRoleId(2);
            session.setAttribute("subjects", subjects);
            session.setAttribute("teachers", teachers);
            System.out.println("ClassListController: Loaded " + subjects.size() + " subjects and " + teachers.size() + " teachers from DB");
        } else {
            System.out.println("ClassListController: Retrieved " + subjects.size() + " subjects and " + teachers.size() + " teachers from session");
        }

        request.setAttribute("subjects", subjects);
        request.setAttribute("teachers", teachers);

        // Handle class list display
        List<Map<String, Object>> classList;
        int totalClasses = classDB.countClasses(keyword != null ? keyword : "");
        int totalPages = (int) Math.ceil((double) totalClasses / pageSize);

        classList = classDB.getClassesByKeywordPaging(
            keyword != null ? keyword : "",
            (page - 1) * pageSize,
            pageSize,
            "student_count",
            order
        );

        request.setAttribute("classList", classList);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("keyword", keyword);
        request.setAttribute("order", order);

        request.getRequestDispatcher("/admin/classList.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            String className = request.getParameter("className");
            String subjectId = request.getParameter("subjectId");
            String teacherId = request.getParameter("teacherId");
            String status = request.getParameter("status");

            // Validate input data
            if (className == null || className.trim().isEmpty()) {
                request.setAttribute("error", "Class name is required");
                request.getRequestDispatcher("/admin/classList.jsp").forward(request, response); // Forward to JSP directly
                return;
            }
            if (subjectId == null || subjectId.trim().isEmpty()) {
                request.setAttribute("error", "Subject is required");
                request.getRequestDispatcher("/admin/classList.jsp").forward(request, response); // Forward to JSP directly
                return;
            }
            if (teacherId == null || teacherId.trim().isEmpty()) {
                request.setAttribute("error", "Teacher is required");
                request.getRequestDispatcher("/admin/classList.jsp").forward(request, response); // Forward to JSP directly
                return;
            }
            if (status == null || status.trim().isEmpty()) {
                request.setAttribute("error", "Status is required");
                request.getRequestDispatcher("/admin/classList.jsp").forward(request, response); // Forward to JSP directly
                return;
            }

            // Add class
            boolean success = classDB.addClass(
                className,
                Integer.parseInt(subjectId),
                Integer.parseInt(teacherId),
                status
            );

            if (success) {
                HttpSession session = request.getSession();
                session.setAttribute("success", "Class added successfully");
                response.sendRedirect(request.getContextPath() + "/admin/ClassList"); // Redirect to avoid recursion
            } else {
                HttpSession session = request.getSession();
                session.setAttribute("error", "Class name already exists.");
                response.sendRedirect(request.getContextPath() + "/admin/ClassList"); // Redirect to avoid recursion
            }
        } else {
            doGet(request, response); // Handle other actions with GET
        }
    }

    @Override
    public String getServletInfo() {
        return "Class List Controller for managing class listings and adding new classes";
    }
}