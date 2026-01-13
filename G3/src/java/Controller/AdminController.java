/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import dal.UserDBContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.User;

/**
 *
 * @author Admin
 */
@WebServlet(name = "AdminController", urlPatterns = {"/admin"})
public class AdminController extends HttpServlet {

    private UserDBContext userDB = new UserDBContext();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        String userIdParam = request.getParameter("id");

        // Nếu action là view, edit, delete thì phải có id
        if ("view".equals(action) || "edit".equals(action) || "delete".equals(action)) {
            if (userIdParam == null) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing user ID");
                return;
            }
        }

        if (action == null || "list".equals(action)) {
            // Hiển thị danh sách người dùng (list)
            listUsers(request, response);
            return;
        }

//        
//        if (action == null || userIdParam == null) {
//            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing parameters");
//            return;
//        }
        switch (action) {
            case "view":
                viewUserDetails(request, response, userIdParam);
                break;

            case "edit":
                showEditForm(request, response, userIdParam);
                break;

            default:
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid action");
                break;
        }
    }

    private void listUsers(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Lấy tham số phân trang
        String pageParam = request.getParameter("page");
        int page = 1;
        if (pageParam != null) {
            try {
                page = Integer.parseInt(pageParam);
                if (page < 1) {
                    page = 1;
                }
            } catch (NumberFormatException e) {
                page = 1;
            }
        }

        // Lấy tham số tìm kiếm
        String keyword = request.getParameter("keyword");
        if (keyword == null) {
            keyword = "";
        } else {
            keyword = keyword.trim();
        }

        // Lấy tham số lọc trạng thái
        String status = request.getParameter("status");
        if (status == null) {
            status = "";
        } else {
            status = status.trim();
        }

        int pageSize = 4;

        // Tổng số user phù hợp với từ khóa và trạng thái
        int totalUsers = userDB.countUsers(keyword, status);

        // Tính tổng trang
        int totalPages = (int) Math.ceil((double) totalUsers / pageSize);

        if (page > totalPages && totalPages > 0) {
            page = totalPages;
        }

        int offset = (page - 1) * pageSize;

        // Lấy danh sách user với keyword + status + phân trang
        List<User> userList = userDB.getUsersByKeywordStatusPaging(keyword, status, offset, pageSize);

        request.setAttribute("userList", userList);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("keyword", keyword);
        request.setAttribute("status", status);

        request.getRequestDispatcher("/admin/userList.jsp").forward(request, response);
    }

    // Xem chi tiết user
    private void viewUserDetails(HttpServletRequest request, HttpServletResponse response, String userIdParam) throws ServletException, IOException {
        try {
            int userId = Integer.parseInt(userIdParam);
            User user = userDB.getUserById(userId);
            if (user == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "User not found");
                return;
            }
            request.setAttribute("user", user);
            request.getRequestDispatcher("/admin/viewUserDetails.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid user ID");
        }
    }

    // Hiển thị form sửa user
    private void showEditForm(HttpServletRequest request, HttpServletResponse response, String userIdParam) throws ServletException, IOException {
        try {
            int userId = Integer.parseInt(userIdParam);
            User user = userDB.getUserById(userId);

            try {
                List<User> roles = userDB.getActiveRoles();
                request.setAttribute("roles", roles);
            } catch (SQLException ex) {
                Logger.getLogger(AddUserServlet.class.getName()).log(Level.SEVERE, null, ex);
            }

            if (user == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "User not found");
                return;
            }
            request.setAttribute("user", user);
            request.getRequestDispatcher("/admin/editUser.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid user ID");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Xử lý submit form sửa user
        String action = request.getParameter("action");

        if ("update".equalsIgnoreCase(action)) {
            updateUser(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid action");
        }
    }

    // Cập nhật user
    private void updateUser(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int userId = Integer.parseInt(request.getParameter("user_id"));
            String fullName = request.getParameter("full_name");
            String email = request.getParameter("email");
            String mobile = request.getParameter("mobile");
            int roleId = Integer.parseInt(request.getParameter("role_id"));
            String status = request.getParameter("status");

            // Kiểm tra null hoặc rỗng
            if (fullName == null || fullName.trim().isEmpty()) {
                User user = userDB.getUserById(userId);
                List<User> roles = userDB.getActiveRoles(); // Bổ sung dòng này
                request.setAttribute("roles", roles);
                request.setAttribute("error", "Full name is required");
                request.setAttribute("user", user);
                request.getRequestDispatcher("/admin/editUser.jsp").forward(request, response);
                return;
            }

// Kiểm tra email hợp lệ (có thể dùng regex hoặc thư viện)
            if (email == null || !email.matches("[a-zA-Z0-9._%-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}")) {
                User user = userDB.getUserById(userId);
                List<User> roles = userDB.getActiveRoles(); // Bổ sung dòng này
                request.setAttribute("roles", roles);
                request.setAttribute("error", "Email không hợp lệ");
                request.setAttribute("user", user);
                request.getRequestDispatcher("/admin/editUser.jsp").forward(request, response);
                return;
            }

            //// Kiểm tra email đã tồn tại chưa
            if (userDB.isEmailExistsForUpdate(email, userId)) {
                User user = userDB.getUserById(userId);
                List<User> roles = userDB.getActiveRoles(); // Bổ sung dòng này
                request.setAttribute("roles", roles);
                request.setAttribute("error", "Email đã được đăng ký trước đó");
                request.setAttribute("user", user);
                request.getRequestDispatcher("/admin/editUser.jsp").forward(request, response);
                return;
            }

// Kiểm tra mobile (nếu nhập)
            if (mobile != null && !mobile.matches("\\d{10}")) {
                User user = userDB.getUserById(userId);
                List<User> roles = userDB.getActiveRoles(); // Bổ sung dòng này
                request.setAttribute("roles", roles);
                request.setAttribute("error", "Số điện thoại không hợp lệ");
                request.setAttribute("user", user);
                request.getRequestDispatcher("/admin/editUser.jsp").forward(request, response);
                return;
            }

            User user = userDB.getUserById(userId);
            if (user == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "User not found");
                return;
            }

            user.setFullName(fullName);
            user.setEmail(email);
            user.setMobile(mobile);
            user.setRoleId(roleId);
            user.setStatus(status);

            boolean success = userDB.updateUser(user);
            if (success) {
                response.sendRedirect(request.getContextPath() + "/admin?action=view&id=" + userId);
            } else {
                request.setAttribute("error", "Update failed!");
                request.setAttribute("user", user);
                request.getRequestDispatcher("/admin/editUser.jsp").forward(request, response);
            }

        } catch (Exception e) {
            request.setAttribute("error", "Invalid input");
            request.getRequestDispatcher("/admin/editUser.jsp").forward(request, response);
        }
    }
}
