package Controller;

import model.Setting;
import Service.SettingService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "SettingController", urlPatterns = {"/admin/setting"})
public class SettingController extends HttpServlet {

    private final SettingService settingService = new SettingService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "list":
                handleSettingList(request, response);
                break;
            case "detail":
                handleSettingDetail(request, response);
                break;
            case "filter":
                handleSettingFilter(request, response);
                break;
            case "search":
                handleSettingSearch(request, response);
                break;
            default:
                handleSettingList(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        switch (action) {
            case "add":
                handleAddSetting(request, response);
                break;
            case "update":
                handleUpdateSetting(request, response);
                break;
            case "delete":
                handleDeleteSetting(request, response);
                break;
            case "changeStatus":
                handleChangeStatus(request, response);
                break;
            default:
                handleSettingList(request, response);
                break;
        }
    }

    private void handleSettingList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int pageIndex = 1;
        int pageSize = 5; // Fixed to 5 items per page
        try {
            if (request.getParameter("pageIndex") != null) {
                pageIndex = Integer.parseInt(request.getParameter("pageIndex"));
                if (pageIndex < 1) {
                    pageIndex = 1;
                }
            }
        } catch (NumberFormatException e) {
            pageIndex = 1;
        }

        List<Setting> settings = settingService.getSettings(pageIndex, pageSize);
        int totalSettings = settingService.getTotalSettings();
        int totalPages = (int) Math.ceil((double) totalSettings / pageSize);
        List<String> types = settingService.getAllTypes();

        request.setAttribute("settings", settings);
        request.setAttribute("types", types);
        request.setAttribute("pageIndex", pageIndex);
        request.setAttribute("pageSize", pageSize);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("totalSettings", totalSettings);
        request.getRequestDispatcher("/admin/settingList.jsp").forward(request, response);
    }

    private void handleSettingDetail(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int settingId = Integer.parseInt(request.getParameter("id"));
            Setting setting = settingService.getSettingById(settingId);

            if (setting != null) {
                request.setAttribute("setting", setting);
                request.getRequestDispatcher("/admin/settingDetail.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Setting not found");
                handleSettingList(request, response);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid setting ID");
            handleSettingList(request, response);
        }
    }

   private void handleSettingFilter(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    String type = request.getParameter("type");
    int pageIndex = 1;
    int pageSize = 5;
    
    try {
        if (request.getParameter("pageIndex") != null) {
            pageIndex = Integer.parseInt(request.getParameter("pageIndex"));
            if (pageIndex < 1) {
                pageIndex = 1;
            }
        }
    } catch (NumberFormatException e) {
        pageIndex = 1;
    }

    List<Setting> settings;
    int totalSettings;
    
    if (type != null && !type.isEmpty() && !type.equals("all")) {
        settings = settingService.getSettingsByType(type, pageIndex, pageSize);
        totalSettings = settingService.getTotalSettingsByType(type);
    } else {
        settings = settingService.getSettings(pageIndex, pageSize);
        totalSettings = settingService.getTotalSettings();
    }

    int totalPages = (int) Math.ceil((double) totalSettings / pageSize);
    List<String> types = settingService.getAllTypes();
    
    // Build pagination URL
    String paginationBaseUrl = buildPaginationUrl("filter", null, null, type, pageSize);

    request.setAttribute("settings", settings);
    request.setAttribute("types", types);
    request.setAttribute("selectedType", type);
    request.setAttribute("pageIndex", pageIndex);
    request.setAttribute("pageSize", pageSize);
    request.setAttribute("totalPages", totalPages);
    request.setAttribute("totalSettings", totalSettings);
    request.setAttribute("paginationBaseUrl", paginationBaseUrl);
    request.getRequestDispatcher("/admin/settingList.jsp").forward(request, response);
}

private void handleSettingSearch(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    String name = request.getParameter("name");
    String description = request.getParameter("description");
    String type = request.getParameter("type");
    int pageIndex = 1;
    int pageSize = 5;

    try {
        if (request.getParameter("pageIndex") != null) {
            pageIndex = Integer.parseInt(request.getParameter("pageIndex"));
            if (pageIndex < 1) {
                pageIndex = 1;
            }
        }
    } catch (NumberFormatException e) {
        pageIndex = 1;
    }

    List<Setting> settings;
    int totalSettings;

    // Check what kind of search/filter we need
    boolean hasNameSearch = name != null && !name.trim().isEmpty();
    boolean hasDescSearch = description != null && !description.trim().isEmpty();
    boolean hasTypeFilter = type != null && !type.isEmpty() && !type.equals("all");

    if ((hasNameSearch || hasDescSearch) && hasTypeFilter) {
        // Search with type filter - use combined method
        settings = settingService.searchAndFilterSettings(name, description, type, pageIndex, pageSize);
        totalSettings = settingService.getTotalSearchAndFilterResults(name, description, type);
    } else if (hasNameSearch || hasDescSearch) {
        // Only search, no type filter
        settings = settingService.searchSettings(name, description, pageIndex, pageSize);
        totalSettings = settingService.getTotalSearchSettings(name, description);
    } else if (hasTypeFilter) {
        // Only type filter, no search
        settings = settingService.getSettingsByType(type, pageIndex, pageSize);
        totalSettings = settingService.getTotalSettingsByType(type);
    } else {
        // No search, no filter - show all
        settings = settingService.getSettings(pageIndex, pageSize);
        totalSettings = settingService.getTotalSettings();
    }

    int totalPages = (int) Math.ceil((double) totalSettings / pageSize);
    List<String> types = settingService.getAllTypes();
    
    // Build pagination URL
    String paginationBaseUrl = buildPaginationUrl("search", name, description, type, pageSize);

    request.setAttribute("settings", settings);
    request.setAttribute("types", types);
    request.setAttribute("selectedType", type);
    request.setAttribute("searchName", name);
    request.setAttribute("searchDescription", description);
    request.setAttribute("pageIndex", pageIndex);
    request.setAttribute("pageSize", pageSize);
    request.setAttribute("totalPages", totalPages);
    request.setAttribute("totalSettings", totalSettings);
    request.setAttribute("paginationBaseUrl", paginationBaseUrl);
    request.getRequestDispatcher("/admin/settingList.jsp").forward(request, response);
}

// Helper method to build pagination URL
private String buildPaginationUrl(String action, String name, String description, String type, int pageSize) {
    StringBuilder url = new StringBuilder("?");
    
    if (action != null && !action.isEmpty()) {
        url.append("action=").append(action).append("&");
    }
    
    if (name != null && !name.trim().isEmpty()) {
        try {
            url.append("name=").append(java.net.URLEncoder.encode(name, "UTF-8")).append("&");
        } catch (Exception e) {
            url.append("name=").append(name).append("&");
        }
    }
    
    if (description != null && !description.trim().isEmpty()) {
        try {
            url.append("description=").append(java.net.URLEncoder.encode(description, "UTF-8")).append("&");
        } catch (Exception e) {
            url.append("description=").append(description).append("&");
        }
    }
    
    if (type != null && !type.isEmpty() && !type.equals("all")) {
        url.append("type=").append(type).append("&");
    }
    
    url.append("pageSize=").append(pageSize).append("&");
    
    return url.toString();
}

    private void handleAddSetting(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Lấy và trim dữ liệu ngay từ đầu
        String name = request.getParameter("name") != null ? request.getParameter("name").trim() : null;
        String type = request.getParameter("type");
        String description = request.getParameter("description") != null ? request.getParameter("description").trim() : null;
        String status = request.getParameter("status");

        // Xử lý NULL cho type
        String finalType = "NULL".equals(type) ? null : type;

        Setting setting = new Setting(name, finalType, description, status);
        if ( type.equals("a")) {
            request.setAttribute("error", "Please select a valid type.");
            handleSettingList(request, response);
            return;
        }
        if (!settingService.validateSetting(setting)) {
            request.setAttribute("error", "Name and description cannot be empty!");
        } else if (settingService.isNameExist(name)) {
            request.setAttribute("error", "Setting name already exists!");
        } else {
            if (settingService.addSetting(setting)) {
                request.setAttribute("message", "Setting added successfully!");
            } else {
                request.setAttribute("error", "Failed to add setting");
            }
        }

        handleSettingList(request, response);
    }

    private void handleUpdateSetting(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int settingId = Integer.parseInt(request.getParameter("settingId"));

            // Trim và lấy dữ liệu
            String name = request.getParameter("name") != null ? request.getParameter("name").trim() : null;
            String type = request.getParameter("type");
            String description = request.getParameter("description") != null ? request.getParameter("description").trim() : null;
            String status = request.getParameter("status");

            // Validate dữ liệu
            if (name == null || name.isEmpty() || description == null || description.isEmpty()) {
                request.setAttribute("error", "Tên và mô tả không được để trống");
                handleSettingList(request, response);
                return;
            }

            // Xử lý NULL type
            String finalType = "NULL".equals(type) ? null : type;
            Setting setting = new Setting(settingId, name, finalType, description, status);

            // Kiểm tra trùng tên (trừ bản ghi hiện tại)
            Setting existingSetting = settingService.getSettingById(settingId);
            if (existingSetting != null && !existingSetting.getName().equals(name)) {
                if (settingService.isNameExist(name)) {
                    request.setAttribute("error", "Tên '" + name + "' đã tồn tại");
                    handleSettingList(request, response);
                    return;
                }
            }

            // Thực hiện cập nhật
            if (settingService.updateSetting(setting)) {
                request.setAttribute("message", "Cập nhật thành công!");
            } else {
                request.setAttribute("error", "Cập nhật thất bại");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "ID không hợp lệ");
        }

        handleSettingList(request, response);
    }

    private void handleDeleteSetting(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int settingId = Integer.parseInt(request.getParameter("settingId"));
            if (settingService.deleteSetting(settingId)) {
                request.setAttribute("message", "Setting deleted successfully!");
            } else {
                request.setAttribute("message", "Failed to delete setting");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("message", "Invalid setting ID");
        }

        handleSettingList(request, response);
    }

    private void handleChangeStatus(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int settingId = Integer.parseInt(request.getParameter("settingId"));
            if (settingService.changeStatus(settingId)) {
                request.setAttribute("message", "Setting status changed successfully!");
            } else {
                request.setAttribute("error", "Failed to change setting status");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid setting ID");
        }

        handleSettingList(request, response);
    }
}
