package dal;

import model.Notification;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NotificationDBContext extends DBContext {

    public List<Notification> getNotifications(int page, int pageSize, String search) {
        List<Notification> notifications = new ArrayList<>();
        String sql = "SELECT notification_id, title, message, sender_id, is_public, created_at FROM Notification WHERE 1=1";
        if (search != null && !search.trim().isEmpty()) {
            sql += " AND title LIKE ?";
        }
        sql += " ORDER BY created_at DESC LIMIT ? OFFSET ?";
        
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            int paramIndex = 1;
            if (search != null && !search.trim().isEmpty()) {
                ps.setString(paramIndex++, "%" + search + "%");
            }
            ps.setInt(paramIndex++, pageSize);
            ps.setInt(paramIndex, (page - 1) * pageSize);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    notifications.add(new Notification(
                            rs.getInt("notification_id"),
                            rs.getString("title"),
                            rs.getString("message"),
                            rs.getInt("sender_id"),
                            rs.getBoolean("is_public"),
                            rs.getTimestamp("created_at")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return notifications;
    }

    public int getTotalNotifications(String search) {
        String sql = "SELECT COUNT(*) FROM Notification WHERE 1=1";
        if (search != null && !search.trim().isEmpty()) {
            sql += " AND title LIKE ?";
        }
        
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            if (search != null && !search.trim().isEmpty()) {
                ps.setString(1, "%" + search + "%");
            }
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public Notification getNotificationById(int id) {
        String sql = "SELECT notification_id, title, message, sender_id, is_public, created_at FROM Notification WHERE notification_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Notification(
                            rs.getInt("notification_id"),
                            rs.getString("title"),
                            rs.getString("message"),
                            rs.getInt("sender_id"),
                            rs.getBoolean("is_public"),
                            rs.getTimestamp("created_at")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void addNotification(Notification notification) {
        String sql = "INSERT INTO Notification (title, message, sender_id, is_public, created_at) VALUES (?, ?, ?, ?, NOW())";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, notification.getTitle());
            ps.setString(2, notification.getMessage());
            ps.setInt(3, notification.getSenderId());
            ps.setBoolean(4, notification.getIsPublic());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateNotification(Notification notification) {
        String sql = "UPDATE Notification SET title = ?, message = ?, sender_id = ?, is_public = ? WHERE notification_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, notification.getTitle());
            ps.setString(2, notification.getMessage());
            ps.setInt(3, notification.getSenderId());
            ps.setBoolean(4, notification.getIsPublic());
            ps.setInt(5, notification.getNotificationId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteNotification(int id) {
        String sql = "DELETE FROM Notification WHERE notification_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public List<Notification> getPublicNotifications(String searchTitle, int pageIndex, int pageSize) {
    List<Notification> notifications = new ArrayList<>();
    String sql = "SELECT notification_id, title, message, sender_id, is_public, created_at " +
                 "FROM Notification WHERE is_public = 1";
    
    if (searchTitle != null && !searchTitle.trim().isEmpty()) {
        sql += " AND title LIKE ?";
    }
    sql += " ORDER BY created_at DESC LIMIT ? OFFSET ?";

    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        int paramIndex = 1;
        if (searchTitle != null && !searchTitle.trim().isEmpty()) {
            ps.setString(paramIndex++, "%" + searchTitle + "%");
        }
        ps.setInt(paramIndex++, pageSize);
        ps.setInt(paramIndex, (pageIndex - 1) * pageSize);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                notifications.add(new Notification(
                        rs.getInt("notification_id"),
                        rs.getString("title"),
                        rs.getString("message"),
                        rs.getInt("sender_id"),
                        rs.getBoolean("is_public"),
                        rs.getTimestamp("created_at")
                ));
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return notifications;
}


    public int getTotalPublicNotifications(String searchTitle) {
        String sql = "SELECT COUNT(*) FROM Notification WHERE is_public = 1";
        if (searchTitle != null && !searchTitle.trim().isEmpty()) {
            sql += " AND title LIKE ?";
        }
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            if (searchTitle != null && !searchTitle.trim().isEmpty()) {
                ps.setString(1, "%" + searchTitle + "%");
            }
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}