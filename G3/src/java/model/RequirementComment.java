package model;
import java.sql.Timestamp;

public class RequirementComment {
    private int commentId;
    private int requirementId;
    private int userId;
    private String commentText;
    private Timestamp createdAt;

    public RequirementComment() {}

    public RequirementComment(int commentId, int requirementId, int userId, String commentText, Timestamp createdAt) {
        this.commentId = commentId;
        this.requirementId = requirementId;
        this.userId = userId;
        this.commentText = commentText;
        this.createdAt = createdAt;
    }

    public int getCommentId() { return commentId; }
    public void setCommentId(int commentId) { this.commentId = commentId; }

    public int getRequirementId() { return requirementId; }
    public void setRequirementId(int requirementId) { this.requirementId = requirementId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getCommentText() { return commentText; }
    public void setCommentText(String commentText) { this.commentText = commentText; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
} 