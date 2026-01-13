package dal;

import model.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.mindrot.jbcrypt.BCrypt;

public class UserDBContext extends DBContext {

    // Lấy tất cả user
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM user ORDER BY user_id";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setFullName(rs.getString("full_name"));
                user.setEmail(rs.getString("email"));
                // user.setPasswordHash(rs.getString("password_hash"));
                user.setMobile(rs.getString("mobile"));
                user.setRoleId(rs.getInt("role_id"));
                user.setStatus(rs.getString("status"));

                users.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return users;
    }

    // Lấy user theo id
    public User getUserById(int userId) {
        String sql = "SELECT * FROM user WHERE user_id = ?";
        User user = null;
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setFullName(rs.getString("full_name"));
                user.setEmail(rs.getString("email"));
                //user.setPasswordHash(rs.getString("password_hash"));
                user.setMobile(rs.getString("mobile"));
                user.setRoleId(rs.getInt("role_id"));
                user.setStatus(rs.getString("status"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    // Thêm user mới
    public boolean addUser(User user) {
        String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
        String sql = "INSERT INTO user (full_name, email, password, mobile, role_id, status) VALUES (?, ?, ?, ?, ?, ?)";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, hashedPassword);
            ps.setString(4, user.getMobile());
            ps.setInt(5, user.getRoleId());
            ps.setString(6, user.getStatus());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Cập nhật user
    public boolean updateUser(User user) {
        String sql = "UPDATE user SET full_name = ?, email = ?, mobile = ?, role_id = ?, status = ? WHERE user_id = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getMobile());
            ps.setInt(4, user.getRoleId());
            ps.setString(5, user.getStatus());
            ps.setInt(6, user.getUserId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int countUsers(String keyword, String status) {
        int count = 0;
        try {
            String sql = "SELECT COUNT(*) FROM user WHERE (full_name LIKE ? OR email LIKE ?)";
            if (!status.isEmpty()) {
                sql += " AND status = ?";
            }
            PreparedStatement st = connection.prepareStatement(sql);
            String k = "%" + keyword + "%";
            st.setString(1, k);
            st.setString(2, k);
            if (!status.isEmpty()) {
                st.setString(3, status);
            }
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                count = rs.getInt(1);
            }
            rs.close();
            st.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    public List<User> getUsersByKeywordStatusPaging(String keyword, String status, int offset, int pageSize) {
        List<User> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM user WHERE (full_name LIKE ? OR email LIKE ?)";
            if (!status.isEmpty()) {
                sql += " AND status = ?";
            }
            sql += " ORDER BY user_id LIMIT ?, ?";

            PreparedStatement st = connection.prepareStatement(sql);
            int paramIndex = 1;
            String k = "%" + keyword + "%";
            st.setString(paramIndex++, k);
            st.setString(paramIndex++, k);
            if (!status.isEmpty()) {
                st.setString(paramIndex++, status);
            }
            st.setInt(paramIndex++, offset);
            st.setInt(paramIndex++, pageSize);

            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                User u = new User();
                u.setUserId(rs.getInt("user_id"));
                u.setFullName(rs.getString("full_name"));
                u.setEmail(rs.getString("email"));
                u.setMobile(rs.getString("mobile"));
                u.setRoleId(rs.getInt("role_id"));
                u.setStatus(rs.getString("status"));
                list.add(u);
            }
            rs.close();
            st.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean checkEmailExists(String email) throws SQLException {
        DBContext dbContext = new DBContext();
        Connection conn = dbContext.getConnection();
        if (conn == null) {
            throw new SQLException("Database connection is null");
        }
        try {
            String sql = "SELECT * FROM user WHERE email = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } finally {
            dbContext.closeConnection();
        }
    }
    
    
    
    
    public List<User> getTeammatesByUserId(int userId) {
    List<User> teammates = new ArrayList<>();
    String sql = """
        SELECT u.user_id, u.full_name, u.email, u.mobile, u.role_id
        FROM Class_Student cs1
        JOIN Team t ON cs1.team_id = t.team_id
        JOIN Class_Student cs2 ON cs2.team_id = t.team_id
        JOIN user u ON u.user_id = cs2.student_id
        WHERE cs1.student_id = ? AND cs2.student_id != cs1.student_id
    """;

    try (
         PreparedStatement ps = connection.prepareStatement(sql)) {

        ps.setInt(1, userId);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setFullName(rs.getString("full_name"));
                user.setEmail(rs.getString("email"));
                user.setMobile(rs.getString("mobile"));
                user.setRoleId(rs.getInt("role_id"));
                teammates.add(user);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return teammates;
}

    
    public List<User> getUsersByRoleId(int roleId) {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM `user` WHERE role_id = ?";
        System.out.println("Bắt đầu truy vấn cho roleId = " + roleId);

        Connection conn = null;
        try {
            conn = getConnection();
            // Kiểm tra trạng thái kết nối
            if (conn == null || conn.isClosed()) {
                System.out.println("Kết nối đã đóng hoặc null, khởi tạo lại DBContext");
                new DBContext(); // Tái khởi tạo để tạo connection mới
                conn = getConnection();
            }

            PreparedStatement ps = null;
            ResultSet rs = null;
            try {
                ps = conn.prepareStatement(sql);
                ps.setInt(1, roleId);
                System.out.println("Thực thi truy vấn: " + sql + " với roleId = " + roleId);
                rs = ps.executeQuery();
                while (rs.next()) {
                    User user = new User();
                    user.setUserId(rs.getInt("user_id"));
                    user.setFullName(rs.getString("full_name"));
                    user.setEmail(rs.getString("email"));
                    user.setMobile(rs.getString("mobile"));
                    users.add(user);
                }
                System.out.println("Tìm thấy " + users.size() + " người dùng cho roleId = " + roleId);
            } finally {
                // Chỉ đóng PreparedStatement và ResultSet
                if (rs != null) {
                    try {
                        rs.close();
                    } catch (SQLException e) {
                        System.err.println("Lỗi khi đóng ResultSet: " + e.getMessage());
                        e.printStackTrace();
                    }
                }
                if (ps != null) {
                    try {
                        ps.close();
                    } catch (SQLException e) {
                        System.err.println("Lỗi khi đóng PreparedStatement: " + e.getMessage());
                        e.printStackTrace();
                    }
                }
                // KHÔNG đóng conn để giữ connection gốc của DBContext
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy người dùng cho roleId = " + roleId + ": " + e.getMessage());
            e.printStackTrace();
        }

        return users;
    }

    public List<User> getActiveRoles() throws SQLException {
        List<User> roles = new ArrayList<>();
        String sql = "SELECT setting_id, name FROM setting WHERE type = 'Role' AND status = 'active'";
        PreparedStatement stm = connection.prepareStatement(sql);
        ResultSet rs = stm.executeQuery();
        while (rs.next()) {
            User role = new User();
            role.setRoleId(rs.getInt("setting_id")); // Dùng setting_id làm role_id
            role.setRoleName(rs.getString("name"));   // Lấy name làm role name
            roles.add(role);
        }
        return roles;
    }
    
    
    // Method kiểm tra email đã tồn tại (loại trừ user hiện tại)
public boolean isEmailExistsForUpdate(String email, int userId) throws SQLException {
    String sql = "SELECT COUNT(*) FROM user WHERE email = ? AND user_id != ?";
    PreparedStatement stm = connection.prepareStatement(sql);
    stm.setString(1, email);
    stm.setInt(2, userId);
    ResultSet rs = stm.executeQuery();
    if (rs.next()) {
        return rs.getInt(1) > 0;
    }
    return false;
}

}
