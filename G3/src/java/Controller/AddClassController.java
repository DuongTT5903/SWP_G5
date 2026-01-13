package Controller;

import dal.ClassDBContext;
import dal.SettingDBContext;  // SubjectDAO import
import dal.UserDBContext;    // UserDAO import
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Class;
import model.Setting;   // Subject model import
import model.User;      // User model import
import java.io.IOException;
import java.util.List;

@WebServlet(name = "AddClassServlet", urlPatterns = {"/admin/AddClass"})
public class AddClassController extends HttpServlet {

    private ClassDBContext classDAO;
    private SettingDBContext subjectDAO;   // Declare SubjectDAO
    private UserDBContext userDAO;         // Declare UserDAO

    @Override
    public void init() throws ServletException {
        classDAO = new ClassDBContext();
        subjectDAO = new SettingDBContext();  // Initialize SubjectDAO
        userDAO = new UserDBContext();        // Initialize UserDAO
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Load subjects and teachers from the database
        List<Setting> subjects = subjectDAO.getSubjects();
        List<User> teachers = userDAO.getUsersByRoleId(2); // Sửa từ getUsersByRoleId1
        List<User> students = userDAO.getUsersByRoleId(3); // Get all teachers
          // Get all students

        // Pass the lists to the request scope for the JSP
        request.setAttribute("subjects", subjects);
        request.setAttribute("teachers", teachers);
        request.setAttribute("students", students);

        // Forward the request to the addClass form
        request.getRequestDispatcher("/admin/addClass.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    String className = request.getParameter("className");
    String subjectId = request.getParameter("subjectId");
    String teacherId = request.getParameter("teacherId");
    String students = request.getParameter("students"); // Comma-separated string
    String[] studentIds = (students != null && !students.isEmpty()) ? students.split(",") : new String[0];

    // Validate input data
    if (className == null || className.trim().isEmpty()) {
        request.setAttribute("error", "Class name is required");
        request.getRequestDispatcher("/admin/addClass.jsp").forward(request, response);
        return;
    }

    if (subjectId == null || subjectId.trim().isEmpty()) {
        request.setAttribute("error", "Subject is required");
        request.getRequestDispatcher("/admin/addClass.jsp").forward(request, response);
        return;
    }

    if (teacherId == null || teacherId.trim().isEmpty()) {
        request.setAttribute("error", "Teacher is required");
        request.getRequestDispatcher("/admin/addClass.jsp").forward(request, response);
        return;
    }

    // Call the DAO method to add the class

}
}