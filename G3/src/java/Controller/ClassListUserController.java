package Controller;

import dal.ClassDBContext;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import model.User;

@WebServlet(name = "ClassListUserController", urlPatterns = {"/classListUser"})
public class ClassListUserController extends HttpServlet {
    private final ClassDBContext classDB = new ClassDBContext();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        List<Map<String, Object>> classList = null;
        if (user != null) {
            if (user.getRoleId() == 2) { // Teacher
                classList = classDB.getClassesByTeacherId(user.getUserId());
            } else if (user.getRoleId() == 3) { // Student
                classList = classDB.getClassesByStudentId(user.getUserId());
            }
        }
        request.setAttribute("classList", classList);
        request.getRequestDispatcher("/classListUser.jsp").forward(request, response);
    }
} 