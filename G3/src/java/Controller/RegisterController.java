package Controller;

import dal.UserDAO;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;
import Service.UserService;
import jakarta.servlet.RequestDispatcher;

@WebServlet("/register")
public class RegisterController extends HttpServlet {

    private final UserService userService = new UserService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String fullName = request.getParameter("dzName");
        String email = request.getParameter("dzEmail");
        String mobile = request.getParameter("dzPhone");
        String password = request.getParameter("dzPassword");
        String confirmPassword = request.getParameter("dzConfirmPassword");

        List<String> errors = new ArrayList<>();

        if (email == null || email.trim().isEmpty()) {
            errors.add("Email is required!");
        } else {
            if (!Pattern.matches("^[A-Za-z0-9+_.-]+@(.+)$", email)) {
                errors.add("Invalid email format!");
            }
            try {
                if (userService.checkEmailExists(email)) {
                    errors.add("Email already exists!");
                }
            } catch (Exception e) {
                errors.add("Error checking email: " + e.getMessage());
            }
        }

        if (mobile == null || mobile.trim().isEmpty()) {
            errors.add("Phone number is required!");
        } else if (!Pattern.matches("^0[0-9]{9,10}$", mobile)) {
            errors.add("Invalid phone number format! Must be 10-11 digits starting with 0.");
        }

        if (fullName == null || fullName.trim().isEmpty()) {
            errors.add("Name is required!");
        } else {
            if (!Pattern.matches("^[A-Za-z0-9]{4,20}$", fullName)) {
                errors.add("Name must be 4-20 alphanumeric characters!");
            }
            try {
                if (userService.checkFullNameExists(fullName)) {
                    errors.add("Name already exists!");
                }
            } catch (Exception e) {
                errors.add("Error checking name: " + e.getMessage());
            }
        }

        if (password == null || password.trim().isEmpty()) {
            errors.add("Password is required!");
        } else {
            if (password.length() < 8) {
                errors.add("Password must be at least 8 characters!");
            }
            if (!Pattern.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[!@#$%&*])[A-Za-z0-9!@#$%&*]{8,}$", password)) {
                errors.add("Password must contain at least 1 uppercase letter, 1 lowercase letter, 1 number, and 1 special character (!@#$%&*)!");
            }
            if (password.contains(" ")) {
                errors.add("Password cannot contain spaces!");
            }
            if (password.equals(fullName) || password.equals(email)) {
                errors.add("Password cannot be the same as username or email!");
            }
        }

        if (confirmPassword == null || confirmPassword.trim().isEmpty()) {
            errors.add("Confirm Password is required!");
        } else if (!confirmPassword.equals(password)) {
            errors.add("Passwords do not match!");
        }

        if (!errors.isEmpty()) {
            request.setAttribute("errorMessages", errors);
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        try {
            User user = new User(fullName, email, password, mobile, 3, "active");
            userService.registerUser(user);
            request.setAttribute("successMessage", "Register successful! Redirecting to login...");
            RequestDispatcher dispatcher = request.getRequestDispatcher("register.jsp");
            dispatcher.forward(request, response); // chuyển hướng về servlet hoặc trang xử lý đăng nhập
        } catch (Exception e) {
            errors.add("Registration failed: " + e.getMessage());
            request.setAttribute("errorMessages", errors);
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("register.jsp").forward(request, response);
    }

}
