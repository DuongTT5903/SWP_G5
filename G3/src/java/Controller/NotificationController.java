package Controller;

import dal.NotificationDBContext;
import model.Notification;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "NotificationController", urlPatterns = {"/admin/notification"})
public class NotificationController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        NotificationDBContext db = new NotificationDBContext();
        String action = request.getParameter("action");

        // Get pagination and search parameters
        String pageStr = request.getParameter("page");
        String search = request.getParameter("search");
        int page = (pageStr != null && !pageStr.isEmpty()) ? Integer.parseInt(pageStr) : 1;
        int pageSize = 5;

        if (action == null || action.equals("list")) {
            // Get total count for pagination
            int totalNotifications = db.getTotalNotifications(search);
            int totalPages = (int) Math.ceil((double) totalNotifications / pageSize);

            // Get paginated and filtered notifications
            List<Notification> notifications = db.getNotifications(page, pageSize, search);
            request.setAttribute("notifications", notifications);
            request.setAttribute("currentPage", page);
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("search", search);

            // Check for TinyMCE API key error
            String tinymceError = request.getParameter("tinymceError");
            if ("true".equals(tinymceError)) {
                Notification errorNotification = new Notification();
                errorNotification.setTitle("TinyMCE API Key Issue");
                errorNotification.setMessage("A valid API key is required to continue using TinyMCE. Please alert the admin to check the current API key.");
                errorNotification.setPublic(true);
                errorNotification.setSenderId(1);
                db.addNotification(errorNotification);
            }
            request.getRequestDispatcher("/admin/notification.jsp").forward(request, response);
        } else if (action.equals("add")) {
            // Forward to the JSP in add mode (no notification object needed)
            request.getRequestDispatcher("/admin/notification.jsp").forward(request, response);
        } else if (action.equals("edit")) {
            int notificationId = Integer.parseInt(request.getParameter("id"));
            Notification notification = db.getNotificationById(notificationId);
            request.setAttribute("notification", notification);
            request.getRequestDispatcher("/admin/notification.jsp").forward(request, response);
        } else if (action.equals("delete")) {
            int notificationId = Integer.parseInt(request.getParameter("id"));
            db.deleteNotification(notificationId);
            response.sendRedirect(request.getContextPath() + "/admin/notification?action=list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        NotificationDBContext db = new NotificationDBContext();
        String action = request.getParameter("action");

        if (action != null && action.equals("save")) {
            String notificationIdStr = request.getParameter("notificationId");
            String title = request.getParameter("title");
            String message = request.getParameter("message");
            boolean isPublic = request.getParameter("isPublic") != null;
            int senderId = 1; // Replace with actual sender ID from session/login

            Notification notification = new Notification();
            notification.setTitle(title);
            notification.setMessage(message);
            notification.setPublic(isPublic);
            notification.setSenderId(senderId);

            if (notificationIdStr != null && !notificationIdStr.isEmpty()) {
                int notificationId = Integer.parseInt(notificationIdStr);
                notification.setNotificationId(notificationId);
                db.updateNotification(notification);
            } else {
                db.addNotification(notification);
            }
            response.sendRedirect(request.getContextPath() + "/admin/notification?action=list");
        }
    }

    @Override
    public String getServletInfo() {
        return "Notification Controller";
    }
}