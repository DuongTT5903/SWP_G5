package Controller;

import Service.SubjectSettingService;
import model.SubjectSetting;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@WebServlet(name = "SubjectSettingController", urlPatterns = {"/admin/subjectsetting"})
public class SubjectSettingController extends HttpServlet {

    private final SubjectSettingService subjectSettingService = new SubjectSettingService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "list":
                handleSubjectSettingList(request, response);
                break;
            case "detail":
                handleSubjectSettingDetail(request, response);
                break;
            case "add":
                showAddForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "search":
                handleSubjectSettingSearch(request, response);
                break;
            default:
                handleSubjectSettingList(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        switch (action) {
            case "add":
                handleAddSubjectSetting(request, response);
                break;
            case "update":
                handleUpdateSubjectSetting(request, response);
                break;
            case "changeStatus":
                handleChangeStatus(request, response);
                break;
            default:
                handleSubjectSettingList(request, response);
                break;
        }
    }

    private void handleSubjectSettingList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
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

        List<SubjectSetting> subjectSettings = subjectSettingService.getSubjectSettings(pageIndex, pageSize);
        int totalSettings = subjectSettingService.getTotalSubjectSettings();
        int totalPages = (int) Math.ceil((double) totalSettings / pageSize);
        Map<Integer, String> subjectMap = subjectSettingService.getSubjectMap();
        List<Map.Entry<Integer, String>> subjects = new ArrayList<>(subjectMap.entrySet());
        List<String> types = subjectSettingService.getAllTypes();

        request.setAttribute("subjectSettings", subjectSettings);
        request.setAttribute("subjectMap", subjectMap);
        request.setAttribute("subjects", subjects);
        request.setAttribute("types", types);
        request.setAttribute("pageIndex", pageIndex);
        request.setAttribute("pageSize", pageSize);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("totalSettings", totalSettings);
        request.getRequestDispatcher("/admin/subjectSettingList.jsp").forward(request, response);
    }

    private void handleSubjectSettingSearch(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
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

        List<SubjectSetting> subjectSettings = subjectSettingService.searchSubjectSettings(name, type, pageIndex, pageSize);
        int totalSettings = subjectSettingService.getTotalSearchSubjectSettings(name, type);
        int totalPages = (int) Math.ceil((double) totalSettings / pageSize);
        Map<Integer, String> subjectMap = subjectSettingService.getSubjectMap();
        List<Map.Entry<Integer, String>> subjects = new ArrayList<>(subjectMap.entrySet());
        List<String> types = subjectSettingService.getAllTypes();

        request.setAttribute("subjectSettings", subjectSettings);
        request.setAttribute("subjectMap", subjectMap);
        request.setAttribute("subjects", subjects);
        request.setAttribute("types", types);
        request.setAttribute("pageIndex", pageIndex);
        request.setAttribute("pageSize", pageSize);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("totalSettings", totalSettings);
        request.setAttribute("name", name);
        request.setAttribute("selectedType", type);
        request.getRequestDispatcher("/admin/subjectSettingList.jsp").forward(request, response);
    }

    private void handleSubjectSettingDetail(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int settingId = Integer.parseInt(request.getParameter("id"));
            SubjectSetting subjectSetting = subjectSettingService.getSubjectSettingById(settingId);

            if (subjectSetting != null) {
                request.setAttribute("subjectSetting", subjectSetting);
                request.getRequestDispatcher("/admin/subjectSettingDetail.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Subject Setting not found");
                handleSubjectSettingList(request, response);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid subject setting ID");
            handleSubjectSettingList(request, response);
        }
    }

    private void showAddForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int pageIndex = 1;
        int pageSize = 5;
        String name = request.getParameter("name");
        String type = request.getParameter("type");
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

        List<SubjectSetting> subjectSettings = subjectSettingService.searchSubjectSettings(name, type, pageIndex, pageSize);
        int totalSettings = subjectSettingService.getTotalSearchSubjectSettings(name, type);
        int totalPages = (int) Math.ceil((double) totalSettings / pageSize);
        Map<Integer, String> subjectMap = subjectSettingService.getSubjectMap();
        List<Map.Entry<Integer, String>> subjects = new ArrayList<>(subjectMap.entrySet());
        List<String> types = subjectSettingService.getAllTypes();

        request.setAttribute("subjectSettings", subjectSettings);
        request.setAttribute("subjectMap", subjectMap);
        request.setAttribute("subjects", subjects);
        request.setAttribute("types", types);
        request.setAttribute("pageIndex", pageIndex);
        request.setAttribute("pageSize", pageSize);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("totalSettings", totalSettings);
        request.setAttribute("name", name);
        request.setAttribute("selectedType", type);
        request.getRequestDispatcher("/admin/subjectSettingList.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int settingId = Integer.parseInt(request.getParameter("id"));
            int pageIndex = 1;
            int pageSize = 5;
            String name = request.getParameter("name");
            String type = request.getParameter("type");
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

            SubjectSetting subjectSetting = subjectSettingService.getSubjectSettingById(settingId);
            List<SubjectSetting> subjectSettings = subjectSettingService.searchSubjectSettings(name, type, pageIndex, pageSize);
            int totalSettings = subjectSettingService.getTotalSearchSubjectSettings(name, type);
            int totalPages = (int) Math.ceil((double) totalSettings / pageSize);
            Map<Integer, String> subjectMap = subjectSettingService.getSubjectMap();
            List<Map.Entry<Integer, String>> subjects = new ArrayList<>(subjectMap.entrySet());
            List<String> types = subjectSettingService.getAllTypes();

            if (subjectSetting != null) {
                request.setAttribute("subjectSetting", subjectSetting);
                request.setAttribute("subjectSettings", subjectSettings);
                request.setAttribute("subjectMap", subjectMap);
                request.setAttribute("subjects", subjects);
                request.setAttribute("types", types);
                request.setAttribute("pageIndex", pageIndex);
                request.setAttribute("pageSize", pageSize);
                request.setAttribute("totalPages", totalPages);
                request.setAttribute("totalSettings", totalSettings);
                request.setAttribute("name", name);
                request.setAttribute("selectedType", type);

                // Repopulate form with submitted data if validation failed
                if (request.getParameter("action") != null && request.getParameter("action").equals("update")) {
                    request.setAttribute("submittedSubjectId", request.getParameter("subjectId"));
                    request.setAttribute("submittedName", request.getParameter("name"));
                    request.setAttribute("submittedType", request.getParameter("type"));
                    request.setAttribute("submittedValue", request.getParameter("value"));
                    request.setAttribute("submittedDescription", request.getParameter("description"));
                    request.setAttribute("submittedStatus", request.getParameter("status"));
                }

                request.getRequestDispatcher("/admin/subjectSettingList.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Subject Setting not found");
                handleSubjectSettingList(request, response);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid subject setting ID");
            handleSubjectSettingList(request, response);
        }
    }

    private void handleAddSubjectSetting(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String rawSubjectId = request.getParameter("subjectId");
            if (rawSubjectId == null || rawSubjectId.trim().isEmpty()) {
                request.setAttribute("error", "Mã môn học không được để trống");
                showAddForm(request, response);
                return;
            }

            int subjectId = Integer.parseInt(rawSubjectId.trim());
            if (subjectId <= 0) {
                request.setAttribute("error", "Mã môn học không hợp lệ");
                showAddForm(request, response);
                return;
            }

            String name = request.getParameter("name") != null ? request.getParameter("name").trim() : null;
            String rawType = request.getParameter("type");
            String type = "NULL".equalsIgnoreCase(rawType) ? null : (rawType != null ? rawType.trim() : null);
            String value = request.getParameter("value") != null ? request.getParameter("value").trim() : null;
            String description = request.getParameter("description") != null ? request.getParameter("description").trim() : null;
            String status = request.getParameter("status");

            // Validate dữ liệu
            if (name == null || name.isEmpty()) {
                request.setAttribute("error", "Tên không được để trống");
                showAddForm(request, response);
                return;
            }
            if (type == null || type.isEmpty()) {
                request.setAttribute("error", "Loại không được để trống");
                showAddForm(request, response);
                return;
            }
            if (value == null || value.isEmpty()) {
                request.setAttribute("error", "Giá trị không được để trống");
                showAddForm(request, response);
                return;
            }

            // Kiểm tra trùng tên
            if (subjectSettingService.isNameExistForSubject(name, subjectId)) {
                request.setAttribute("error", "Tên '" + name + "' đã tồn tại cho môn học này");
                showAddForm(request, response);
                return;
            }

            SubjectSetting ss = new SubjectSetting();
            ss.setSubjectId(subjectId);
            ss.setName(name);
            ss.setType(type);
            ss.setValue(value);
            ss.setDescription(description);
            ss.setStatus(status);

            subjectSettingService.addSubjectSetting(ss);
            request.setAttribute("message", "Thêm cài đặt môn học thành công!");
            handleSubjectSettingList(request, response);

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Mã môn học không hợp lệ");
            showAddForm(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Lỗi khi thêm cài đặt: " + e.getMessage());
            showAddForm(request, response);
        }
    }

    private void handleUpdateSubjectSetting(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int settingId = Integer.parseInt(request.getParameter("settingId"));
            int subjectId = Integer.parseInt(request.getParameter("subjectId"));

            // Lấy và trim dữ liệu
            String name = request.getParameter("name") != null ? request.getParameter("name").trim() : null;
            String type = request.getParameter("typeValue") != null ? request.getParameter("typeValue").trim() : null;
            String value = request.getParameter("value") != null ? request.getParameter("value").trim() : null;
            String description = request.getParameter("description") != null ? request.getParameter("description").trim() : null;
            String status = request.getParameter("status");

            // Validate dữ liệu
            if (name == null || name.isEmpty()) {
                request.setAttribute("error", "Tên không được để trống");
                showEditForm(request, response);
                return;
            }
            if (type == null || type.isEmpty()) {
                request.setAttribute("error", "Loại không được để trống");
                showEditForm(request, response);
                return;
            }
            if (value == null || value.isEmpty()) {
                request.setAttribute("error", "Giá trị không được để trống");
                showEditForm(request, response);
                return;
            }

            // Kiểm tra trùng tên trong cùng subject (trừ bản ghi hiện tại)
            SubjectSetting existing = subjectSettingService.getSubjectSettingById(settingId);
            if (existing != null
                    && (!existing.getName().equals(name) || existing.getSubjectId() != subjectId)) {
                if (subjectSettingService.isNameExistForSubject(name, subjectId)) {
                    request.setAttribute("error", "Tên '" + name + "' đã tồn tại cho môn học này");
                    showEditForm(request, response);
                    return;
                }
            }

            SubjectSetting ss = new SubjectSetting();
            ss.setSettingId(settingId);
            ss.setSubjectId(subjectId);
            ss.setName(name);
            ss.setType(type);
            ss.setValue(value);
            ss.setDescription(description);
            ss.setStatus(status);

            subjectSettingService.updateSubjectSetting(ss);
            request.setAttribute("message", "Cập nhật cài đặt môn học thành công!");
            handleSubjectSettingList(request, response);

        } catch (NumberFormatException e) {
            request.setAttribute("error", "ID không hợp lệ");
            showEditForm(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Lỗi khi cập nhật: " + e.getMessage());
            showEditForm(request, response);
        }
    }

    private void handleChangeStatus(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int settingId = Integer.parseInt(request.getParameter("settingId"));
            if (subjectSettingService.changeStatus(settingId)) {
                request.setAttribute("message", "Setting status changed successfully!");
            } else {
                request.setAttribute("error", "Failed to change setting status");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid setting ID");
        }
        handleSubjectSettingList(request, response);
    }
}