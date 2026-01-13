package model;

import java.sql.Timestamp;

public class Notification {
    private int notificationId;
    private String title;
    private String message;
    private int senderId;
    private boolean isPublic;
    private Timestamp createdAt;

    public Notification() {
    }

    public Notification(int notificationId, String title, String message, int senderId, boolean isPublic, Timestamp createdAt) {
        this.notificationId = notificationId;
        this.title = title;
        this.message = message;
        this.senderId = senderId;
        this.isPublic = isPublic;
        this.createdAt = createdAt;
    }

    public int getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(int notificationId) {
        this.notificationId = notificationId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getSenderId() {
        return senderId;
    }

    public void setSenderId(int senderId) {
        this.senderId = senderId;
    }

    // Change isPublic() to getIsPublic()
    public boolean getIsPublic() {
        return isPublic;
    }

    public void setPublic(boolean isPublic) {
        this.isPublic = isPublic;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Notification{" +
                "notificationId=" + notificationId +
                ", title='" + title + '\'' +
                ", message='" + message + '\'' +
                ", senderId=" + senderId +
                ", isPublic=" + isPublic +
                ", createdAt=" + createdAt +
                '}';
    }
}