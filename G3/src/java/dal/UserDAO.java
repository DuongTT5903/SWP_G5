package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.User;
import org.mindrot.jbcrypt.BCrypt;




public class UserDAO extends DBContext {

    public List<User> getAllUser() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM user";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                list.add(new User(
                        rs.getInt("user_id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getString("mobile"),
                        rs.getInt("role_id"),
                        rs.getString("status")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public User getUserByEmail(String email) {
    String sql = "SELECT * FROM user WHERE email = ?";
    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ps.setString(1, email);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new User(
               rs.getInt("user_id"),
                            rs.getString("full_name"),
                            rs.getString("email"),
                            rs.getString("password"),
                            rs.getString("mobile"),
                            rs.getInt("role_id"),
                            rs.getString("status")
            );
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}


    public User getUserByID(int id) {
        String sql = "SELECT * FROM user WHERE user_id = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, id);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("user_id"),
                            rs.getString("full_name"),
                            rs.getString("email"),
                            rs.getString("password"),
                            rs.getString("mobile"),
                            rs.getInt("role_id"),
                            rs.getString("status"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Consider using a logger in real apps
        }
        return null;
    }

    public void updateUser(User u) {
        String query = "update user\n"
                + "SET full_name = ?,\n"
                + " email =? ,\n"
                + " mobile = ?\n"
                + "WHERE user_id = ?;";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, u.getFullName());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getMobile());
            ps.setInt(4, u.getUserId());
            ps.executeUpdate();
        } catch (SQLException e) {
        }
    }

    public void updatePassword(User u) {
    String query = "UPDATE user SET password = ? WHERE user_id = ?";
    try {
        String hashedPassword = BCrypt.hashpw(u.getPassword(), BCrypt.gensalt());
        PreparedStatement ps = connection.prepareStatement(query);
        ps.setString(1, hashedPassword);
        ps.setInt(2, u.getUserId());
        ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    public boolean existsByEmail(String email) {
        String query = "SELECT 1 FROM user WHERE email = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updatePasswordByEmail(String email, String newPassword) {
    String query = "UPDATE user SET password = ? WHERE email = ?";
    try {
        String hashedPassword = BCrypt.hashpw(newPassword, BCrypt.gensalt());
        PreparedStatement ps = connection.prepareStatement(query);
        ps.setString(1, hashedPassword);
        ps.setString(2, email);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    
 public void updateOrder(User u){
        String query = "update user\n" +
                       "SET full_name = ?,\n" +
                       " email =? ,\n" +
                       " mobile = ?\n" +
                       "WHERE user_id = ?;";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, u.getFullName());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getMobile());
            ps.setInt(4, u.getUserId());
            ps.executeUpdate();
        } catch (SQLException e) {
        }
    }
 public void registerUser(User user) throws SQLException {
        DBContext dbContext = new DBContext();
        Connection conn = dbContext.getConnection();
        if (conn == null) {
            throw new SQLException("Database connection is null");
        }
        try {
            String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
            String sql = "INSERT INTO user (full_name, email, password, mobile, role_id, status) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, user.getFullName());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, hashedPassword);
            stmt.setString(4, user.getMobile());
            stmt.setInt(5, 3);
            stmt.setString(6, "active");
            stmt.executeUpdate();
        } finally {
            dbContext.closeConnection();
        }
    }

    public User loginUser(String email, String password) throws SQLException {
        DBContext dbContext = new DBContext();
        Connection conn = dbContext.getConnection();
        if (conn == null) {
            throw new SQLException("Database connection is null");
        }
        try {
            String sql = "SELECT * \n" +
"FROM user u\n" +
"JOIN setting s ON u.role_id = s.setting_id\n" +
"WHERE email = ? AND  u.status = 'active' and s.status='active' ;";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String hashedPassword = rs.getString("password");
                if (BCrypt.checkpw(password, hashedPassword)) {
                    return new User(
                            rs.getInt("user_id"),
                            rs.getString("full_name"),
                            rs.getString("email"),
                            hashedPassword,
                            rs.getString("mobile"),
                            rs.getInt("role_id"),
                            rs.getString("status")
                    );
                }
            }
            return null;
        } finally {
            dbContext.closeConnection();
        }
    }

    public boolean checkFullNameExists(String fullName) throws SQLException {
        DBContext dbContext = new DBContext();
        Connection conn = dbContext.getConnection();
        if (conn == null) {
            throw new SQLException("Database connection is null");
        }
        try {
            String sql = "SELECT * FROM user WHERE full_name = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, fullName);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } finally {
            dbContext.closeConnection();
        }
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
    // ✅ Test method
    public static void main(String[] args) {
        UserDAO dao = new UserDAO(); // Tạo đối tượng để sử dụng connection

        int testUserId = 1; // Thay đổi theo ID có trong database
        User user = dao.getUserByID(testUserId);

        if (user != null) {
            System.out.println("User Found:");
      
            System.out.println("Email: " + user.getEmail());
        
        } else {
            System.out.println("No user found with ID: " + testUserId);
        }
    }
     public String getRoleIDByEmail(String email) throws SQLException {
    DBContext dbContext = new DBContext();
    Connection conn = dbContext.getConnection();
    if (conn == null) {
        throw new SQLException("Database connection is null");
    }

    PreparedStatement stmt = null;
    ResultSet rs = null;

    try {
        String sql = "SELECT role_id FROM user WHERE email = ? AND status = 'active'";
        stmt = conn.prepareStatement(sql);
        stmt.setString(1, email);
        rs = stmt.executeQuery();

        if (rs.next()) {
            int roleId = rs.getInt("role_id");

            // Trả về role dưới dạng chuỗi, có thể map cụ thể nếu cần
            return String.valueOf(roleId);
        }

        return null; // Không tìm thấy user hoặc user không active
    } finally {
        if (rs != null) try { rs.close(); } catch (SQLException e) {}
        if (stmt != null) try { stmt.close(); } catch (SQLException e) {}
        if (conn != null) try { conn.close(); } catch (SQLException e) {}
    }
}
}



