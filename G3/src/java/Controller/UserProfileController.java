/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import Service.ProfileService;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;
import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author LAPTOP
 */
@WebServlet(name = "UserProfileController", urlPatterns = {"/profile"})
public class UserProfileController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet UserProfileController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet UserProfileController at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    ProfileService db = new ProfileService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
//        int id = u.getUserId();
        User user = (User)session.getAttribute("user");
        request.setAttribute("u", user);
        request.getRequestDispatcher("profile.jsp").forward(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        switch (action) {
            case "updateProfile" -> {
                updateProfile(request, response);
            }
            case "changePassword" -> {
                changePassword(request, response);
            }
        }

    }

    private void updateProfile(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User k = (User) session.getAttribute("user");
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String mobile = request.getParameter("phone");

        if (fullName != null && !fullName.trim().isEmpty()) {
            k.setFullName(fullName.trim());
        }
        if (email != null && !email.trim().isEmpty()) {
            if (isValidEmail(email)) {
                User existing = db.CheckEmail(email.trim());
                if (existing != null && existing.getUserId() != k.getUserId()) {
                } else {
                    k.setEmail(email.trim());
                }
            }
        }
        if (mobile != null && !mobile.trim().isEmpty()) {
            k.setMobile(mobile.trim());
        }
        db.UpdateUser(k);
        User updatedUser = db.getUserByID(k.getUserId());

        request.setAttribute("u", updatedUser);
        String popupMessage = "Your profile has been updated successfully.";
        request.setAttribute("popupMessage", popupMessage);
        request.getRequestDispatcher("profile.jsp").forward(request, response);
    }

    public boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        return email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }

    private void changePassword(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User k = (User) session.getAttribute("user");
        String currentPassword = request.getParameter("currentPassword");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        String storedHashedPassword = k.getPassword(); // giả lập từ DB
        String popupMessage;

        if (!BCrypt.checkpw(currentPassword, storedHashedPassword)) {
            popupMessage = "Current password is incorrect.";
        } else if (!newPassword.equals(confirmPassword)) {
            popupMessage = "New passwords do not match.";
        } else if (!isValidPassword(newPassword)) {
            popupMessage = "Mật khẩu phải có ít nhất 8 ký tự, chứa chữ hoa, chữ thường, số và ký tự đặc biệt.";
        } else {
            k.setPassword(newPassword);
            db.UpdatePassword(k);
            popupMessage = "Password successfully changed.";
        }
        User updatedUser = db.getUserByID(k.getUserId());
        request.setAttribute("u", updatedUser);
        request.setAttribute("popupMessage", popupMessage);
        request.getRequestDispatcher("profile.jsp").forward(request, response);
    }

    public boolean isValidPassword(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }

        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasLower = password.matches(".*[a-z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[^A-Za-z0-9].*");

        return hasUpper && hasLower && hasDigit && hasSpecial;
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
