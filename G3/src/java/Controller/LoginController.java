package Controller;

import Service.UserService;
import dal.UserDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import model.User;

@WebServlet(name = "LoginController", urlPatterns = {"/login"})
public class LoginController extends HttpServlet {

    private static final String ADMIN_ROLE_ID = "1";
    private static final String ADMIN_REDIRECT = "/admin/dashboard";
    private static final String USER_REDIRECT = "/homepage";

    private final UserService userService = new UserService();



    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("dzEmail");
        String password = request.getParameter("dzPassword");

        List<String> errors = validateInput(email, password);

        if (!errors.isEmpty()) {
            request.setAttribute("errorMessages", errors);
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        try {
            // Check if email exists
            if (!userService.checkEmailExists(email)) {
                errors.add("Email does not exist!");
                request.setAttribute("errorMessages", errors);
                request.getRequestDispatcher("login.jsp").forward(request, response);
                return;
            }

            // Attempt login
            User user = userService.loginUser(email, password);
            if (user == null) {
                errors.add("Incorrect password!");
                request.setAttribute("errorMessages", errors);
                request.getRequestDispatcher("login.jsp").forward(request, response);
                return;
            }

            // Check user status (assuming User has a status field)
            if (!"active".equalsIgnoreCase(user.getStatus())) {
                errors.add("Your account is inactive!");
                request.setAttribute("errorMessages", errors);
                request.getRequestDispatcher("login.jsp").forward(request, response);
                return;
            }

            // Get role ID
            String roleID = userService.getRoleIDByEmail(email);
            if (roleID == null) {
                errors.add("User role not found!");
                request.setAttribute("errorMessages", errors);
                request.getRequestDispatcher("login.jsp").forward(request, response);
                return;
            }

            // Set session attributes
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("roleID", roleID);
            session.setMaxInactiveInterval(30 * 60); // Set session timeout to 30 minutes

            // Redirect based on role
            String redirectUrl = ADMIN_ROLE_ID.equals(roleID) ? ADMIN_REDIRECT : USER_REDIRECT;
            response.sendRedirect(request.getContextPath() + redirectUrl);

        } catch (Exception e) {
            // Log the exception for debugging (in production, use a logging framework like SLF4J)
            e.printStackTrace();
            errors.add("Login failed due to a server error. Please try again later.");
            request.setAttribute("errorMessages", errors);
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    /**
     * Validates email and password input.
     * @param email The email input
     * @param password The password input
     * @return List of validation error messages
     */
    private List<String> validateInput(String email, String password) {
        List<String> errors = new ArrayList<>();

        if (email == null || email.trim().isEmpty()) {
            errors.add("Email is required!");
        } else if (!Pattern.matches("^[A-Za-z0-9+_.-]+@(.+)$", email)) {
            errors.add("Invalid email format!");
        }

        if (password == null || password.trim().isEmpty()) {
            errors.add("Password is required!");
        }

        return errors;
    }
}