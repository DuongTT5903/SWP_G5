package Controller;

import dal.NotificationDBContext;
import model.Notification;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "PublicNotificationController", urlPatterns = {"/notification"})
public class PublicNotificationController extends HttpServlet {

   @Override
protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    NotificationDBContext db = new NotificationDBContext();
    String action = request.getParameter("action");

    if (action == null || action.equals("list")) {
        String search = request.getParameter("search");
        String pageStr = request.getParameter("page");
        int page = (pageStr != null && !pageStr.isEmpty()) ? Integer.parseInt(pageStr) : 1;
        int pageSize = 5;

        List<Notification> notifications = db.getPublicNotifications(search, page, pageSize);
        int total = db.getTotalPublicNotifications(search);
        int totalPages = (int) Math.ceil((double) total / pageSize);

        request.setAttribute("notifications", notifications);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("search", search);

        request.getRequestDispatcher("/notification_public.jsp").forward(request, response); // ✅ sửa ở đây
    }

    else if (action.equals("detail")) {
        String idStr = request.getParameter("id");
        if (idStr != null) {
            int id = Integer.parseInt(idStr);
            Notification noti = db.getNotificationById(id);

            if (noti != null && noti.getIsPublic()) {
                request.setAttribute("notification", noti);
                request.getRequestDispatcher("/notification_public.jsp").forward(request, response); // ✅ sửa ở đây
                return;
            }
        }
        response.sendRedirect("notification_public?action=list");
    }
}

}
