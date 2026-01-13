package auth;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebFilter("/*") // Áp dụng cho tất cả request 
public class BaseRequiredFilter implements Filter {

    private static final List<String> PUBLIC_PAGES = Arrays.asList(
            "/login", // Trang đăng nhập 
            "/register", // Trang đăng ký 
            "/homepage",
            "/ForgotPassword",
            "/LogoutServlet",
            "/profile",
            "/blogList",
            "/reset",
            "/verify",
                "/ReleaseList",
    "/ReleaseDetail",
            "/request"
            
    );

    private static final Map<String, String> ROLE_ALLOWED_PATHS = new HashMap<>();
   private static final List<String> TEACHER_STUDENT_PATHS = Arrays.asList(
    "/team",
    "/viewDetailProduct",
    "/RequirementDetail",
    "/issueList",
    "/notification",
    "/classListUser",
    "/classTabPage",
    "/addissue",
    "/RequirementList",
               "/ReleaseList",
    "/ReleaseDetail",
    "/AddRequirement"
);


    // Thêm danh sách các phần mở rộng tệp tĩnh cần bỏ qua bộ lọc
    private static final List<String> STATIC_FILE_EXTENSIONS = Arrays.asList(
            ".css", ".js", ".jpg", ".jpeg", ".png", ".gif", ".ico", ".svg", ".woff", ".woff2", ".ttf", ".eot"
    );

    static {
        ROLE_ALLOWED_PATHS.put("1", "/admin");
        ROLE_ALLOWED_PATHS.put("2", "/manager");
        ROLE_ALLOWED_PATHS.put("3", "/staff");
        ROLE_ALLOWED_PATHS.put("4", "/customer");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false); // Lấy session nếu tồn tại, không tạo mới 

        // Lấy thông tin user và roleID từ session 
        Object user = (session != null) ? session.getAttribute("user") : null;
        String roleID = (session != null) ? (String) session.getAttribute("roleID") : null;

        // Lấy đường dẫn hiện tại 
        String path = req.getRequestURI().replace(req.getContextPath(), ""); // Xóa context path để so sánh chính xác 

        // --- START: Allow access to static resources --- 
        if (STATIC_FILE_EXTENSIONS.stream().anyMatch(path::endsWith) || path.startsWith("/assets/")) {
            chain.doFilter(request, response); // Cho phép truy cập tài nguyên tĩnh 
            return;
        }
        // --- END: Allow access to static resources --- 

        // Kiểm tra xem trang có thuộc danh sách public không 
        boolean isPublicPage = PUBLIC_PAGES.stream().anyMatch(path::startsWith);

        // Kiểm tra xem đường dẫn có thuộc danh sách chỉ dành cho Teacher và Student không
        boolean isTeacherStudentPath = TEACHER_STUDENT_PATHS.stream().anyMatch(path::startsWith);

        if (user == null && !isPublicPage) {
            // Nếu chưa đăng nhập và không phải trang public, chuyển hướng về homepage
            res.sendRedirect(req.getContextPath() + "/homepage");
            return;
        }

        if (path.endsWith(".jsp") || path.endsWith(".html")) {
            res.sendRedirect(req.getContextPath() + "/homepage");
            return;
        }

        // Xử lý đường dẫn chỉ dành cho Teacher (roleID = 2) và Student (roleID = 3)
        if (isTeacherStudentPath) {
            if (user == null || roleID == null || (!roleID.equals("2") && !roleID.equals("3"))) {
                // Không phải Teacher hoặc Student, chuyển hướng về homepage
                res.sendRedirect(req.getContextPath() + "/homepage");
                return;
            }
        }

        // Xử lý các đường dẫn dựa trên role
        if (user != null && roleID != null) {
            String allowedPrefix = ROLE_ALLOWED_PATHS.get(roleID);

            boolean isRolePath = ROLE_ALLOWED_PATHS.values().stream().anyMatch(path::startsWith);
            boolean isAllowed = allowedPrefix != null && path.startsWith(allowedPrefix);

            if (isRolePath && !isAllowed && !isTeacherStudentPath) {
                // Truy cập vào đường dẫn thuộc role khác và không phải /team => chặn
                res.sendRedirect(req.getContextPath() + "/homepage");
                return;
            }

            // Nếu trang không thuộc public, không thuộc role của user, và không phải /team → chặn
            if (!isPublicPage && !isTeacherStudentPath && !path.startsWith(allowedPrefix)) {
                res.sendRedirect(req.getContextPath() + "/homepage");
                return;
            }
        } else if (user != null && roleID == null) {
            // Nếu user đã đăng nhập nhưng không có roleID, chặn các đường dẫn bị hạn chế
            boolean isRestrictedPath = ROLE_ALLOWED_PATHS.values().stream().anyMatch(path::startsWith) || isTeacherStudentPath;
            if (isRestrictedPath) {
                res.sendRedirect(req.getContextPath() + "/homepage");
                return;
            }
        }

        // Tiếp tục xử lý request nếu hợp lệ 
        chain.doFilter(request, response);
    }

    private boolean hasAccess(String roleID, String path) {
        String allowedPath = ROLE_ALLOWED_PATHS.get(roleID);
        return allowedPath != null && path.startsWith(allowedPath);
    }
}