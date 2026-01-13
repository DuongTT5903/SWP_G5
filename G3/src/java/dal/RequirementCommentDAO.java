package dal;

import java.sql.*;
import java.util.*;
import model.RequirementComment;

public class RequirementCommentDAO extends DBContext {
    public boolean addComment(RequirementComment comment) {
        String sql = "INSERT INTO Requirement_Comment (requirement_id, user_id, comment_text) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, comment.getRequirementId());
            ps.setInt(2, comment.getUserId());
            ps.setString(3, comment.getCommentText());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<RequirementComment> getCommentsByRequirementId(int requirementId) {
        List<RequirementComment> list = new ArrayList<>();
        String sql = "SELECT comment_id, requirement_id, user_id, comment_text, created_at FROM Requirement_Comment WHERE requirement_id = ? ORDER BY created_at DESC";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, requirementId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                RequirementComment c = new RequirementComment();
                c.setCommentId(rs.getInt("comment_id"));
                c.setRequirementId(rs.getInt("requirement_id"));
                c.setUserId(rs.getInt("user_id"));
                c.setCommentText(rs.getString("comment_text"));
                c.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
} 