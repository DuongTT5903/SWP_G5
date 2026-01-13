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
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.management.relation.Role;
import model.User;

/**
 *
 * @author Admin
 */
@WebServlet(name = "AddUserServlet", urlPatterns = {"/admin/AddUser"})
public class AddUserServlet extends HttpServlet {

    private UserDBContext userDB;

    @Override
    public void init() throws ServletException {
        userDB = new UserDBContext();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");

        String fullName = request.getParameter("full_name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");  
        String mobile = request.getParameter("mobile");
        int roleId = Integer.parseInt(request.getParameter("role_id"));
        String status = request.getParameter("status");

        // Kiểm tra null hoặc rỗng
        if (fullName == null || fullName.trim().isEmpty()) {
            request.setAttribute("error1", "Full name is required");
            request.getRequestDispatcher("/admin/addnewuser.jsp").forward(request, response);
            return;
        }

// Kiểm tra email hợp lệ (có thể dùng regex hoặc thư viện)
        if (email == null || !email.matches("[a-zA-Z0-9._%-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}")) {
            request.setAttribute("error1", "Email không hợp lệ");
            request.getRequestDispatcher("/admin/addnewuser.jsp").forward(request, response);
            return;
        }

        try {
            //// Kiểm tra email đã tồn tại chưa
            if (userDB.checkEmailExists(email)) {
                request.setAttribute("error1", "Email đã được đăng ký trước đó");
                request.getRequestDispatcher("/admin/addnewuser.jsp").forward(request, response);
                return;
            }       } catch (SQLException ex) {
            Logger.getLogger(AddUserServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
// Kiểm tra password độ dài
        if (password == null || password.length() < 6) {
            request.setAttribute("error1", "Mật khẩu phải có ít nhất 6 ký tự");
            request.getRequestDispatcher("/admin/addnewuser.jsp").forward(request, response);
            return;
        }

// Kiểm tra mobile (nếu nhập)
        if (mobile != null && !mobile.matches("\\d{10}")) {
            request.setAttribute("error1", "Số điện thoại không hợp lệ");
            request.getRequestDispatcher("/admin/addnewuser.jsp").forward(request, response);
            return;
        }

        User user = new User();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPassword(password);  // Chưa hash, bạn nên thêm hashing sau
        user.setMobile(mobile);
        user.setRoleId(roleId);
        user.setStatus(status);

        boolean success = userDB.addUser(user);

        if (success) {
            HttpSession session = request.getSession();
            session.setAttribute("success", "Thêm người dùng thành công");
            response.sendRedirect(request.getContextPath() + "/admin");
        } else {
            // Thêm thất bại -> gửi thông báo lỗi về form thêm
            request.setAttribute("error", "Thêm Người dùng không thành công.");
            request.getRequestDispatcher("/admin/addnewuser.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Nếu bạn muốn load trang form khi truy cập bằng GET

        try {
            List<User> roles = userDB.getActiveRoles();
            request.setAttribute("roles", roles);
        } catch (SQLException ex) {
            Logger.getLogger(AddUserServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
        request.getRequestDispatcher("/admin/addnewuser.jsp").forward(request, response);

    }
}
