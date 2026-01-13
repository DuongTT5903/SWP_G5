package dal;

import model.Setting;
import model.SubjectSetting;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SubjectSettingDBContext extends DBContext {

    // Get all subject settings with pagination
    public List<SubjectSetting> getSubjectSettings(int pageIndex, int pageSize) {
        List<SubjectSetting> subjectSettings = new ArrayList<>();
        String sql = "SELECT ss.setting_id, ss.subject_id, ss.name, ss.type, ss.value, ss.description, ss.status, s.name AS subjectName " +
                     "FROM subject_setting ss JOIN setting s ON ss.subject_id = s.setting_id WHERE s.status='active'AND ss.type IS NOT NULL " +
                     "ORDER BY ss.setting_id LIMIT ? OFFSET ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, pageSize);
            st.setInt(2, (pageIndex - 1) * pageSize);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                SubjectSetting ss = new SubjectSetting();
                ss.setSettingId(rs.getInt("setting_id"));
                ss.setSubjectId(rs.getInt("subject_id"));
                ss.setName(rs.getString("name"));
                ss.setType(rs.getString("type"));
                ss.setValue(rs.getString("value"));
                ss.setDescription(rs.getString("description"));
                ss.setStatus(rs.getString("status"));

                Setting setting = new Setting();
                setting.setName(rs.getString("subjectName"));
                ss.setSetting(setting);

                subjectSettings.add(ss);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return subjectSettings;
    }
 public boolean checkNameExist(String name) {
        String sql = "SELECT COUNT(*) FROM subject_setting WHERE name = ? AND type IS NOT NULL";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    // Get total number of subject settings
    public int getTotalSubjectSettings() {
        String sql = "SELECT COUNT(*) FROM subject_setting ss JOIN setting s ON ss.subject_id = s.setting_id WHERE s.status='active'AND ss.type IS NOT NULL";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return 0;
    }

    // Get subject settings by subject ID with pagination
    public List<SubjectSetting> getSubjectSettingsBySubjectId(int subjectId, int pageIndex, int pageSize) {
        List<SubjectSetting> subjectSettings = new ArrayList<>();
        String sql = "SELECT ss.setting_id, ss.subject_id, ss.name, ss.type, ss.value, ss.description, ss.status, s.name AS subjectName " +
                     "FROM subject_setting ss JOIN setting s ON ss.subject_id = s.setting_id WHERE ss.subject_id = ? AND s.status='active'AND ss.type IS NOT NULL " +
                     "ORDER BY ss.setting_id LIMIT ? OFFSET ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, subjectId);
            st.setInt(2, pageSize);
            st.setInt(3, (pageIndex - 1) * pageSize);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                SubjectSetting ss = new SubjectSetting();
                ss.setSettingId(rs.getInt("setting_id"));
                ss.setSubjectId(rs.getInt("subject_id"));
                ss.setName(rs.getString("name"));
                ss.setType(rs.getString("type"));
                ss.setValue(rs.getString("value"));
                ss.setDescription(rs.getString("description"));
                ss.setStatus(rs.getString("status"));

                Setting setting = new Setting();
                setting.setName(rs.getString("subjectName"));
                ss.setSetting(setting);

                subjectSettings.add(ss);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return subjectSettings;
    }

    // Get total number of subject settings by subject ID
    public int getTotalSubjectSettingsBySubjectId(int subjectId) {
        String sql = "SELECT COUNT(*) FROM subject_setting ss JOIN setting s ON ss.subject_id = s.setting_id WHERE ss.subject_id = ? AND s.status='active'AND ss.type IS NOT NULL";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, subjectId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return 0;
    }

    // Search subject settings with pagination
    public List<SubjectSetting> searchSubjectSettings(String name, String type, int pageIndex, int pageSize) {
        List<SubjectSetting> subjectSettings = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
            "SELECT ss.setting_id, ss.subject_id, ss.name, ss.type, ss.value, ss.description, ss.status, s.name AS subjectName " +
            "FROM subject_setting ss JOIN setting s ON ss.subject_id = s.setting_id WHERE s.status='active' AND ss.type IS NOT NULL"
        );
        List<Object> params = new ArrayList<>();

        if (name != null && !name.isEmpty()) {
            sql.append(" AND (ss.name LIKE ? OR ss.description LIKE ?)");
            params.add("%" + name + "%");
            params.add("%" + name + "%");
        }
        if (type != null && !type.isEmpty() && !type.equals("all")) {
            sql.append(" AND ss.type = ?");
            params.add(type);
        }

        sql.append(" ORDER BY ss.setting_id LIMIT ? OFFSET ?");
        params.add(pageSize);
        params.add((pageIndex - 1) * pageSize);

        try (PreparedStatement st = connection.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                st.setObject(i + 1, params.get(i));
            }
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                SubjectSetting ss = new SubjectSetting();
                ss.setSettingId(rs.getInt("setting_id"));
                ss.setSubjectId(rs.getInt("subject_id"));
                ss.setName(rs.getString("name"));
                ss.setType(rs.getString("type"));
                ss.setValue(rs.getString("value"));
                ss.setDescription(rs.getString("description"));
                ss.setStatus(rs.getString("status"));

                Setting setting = new Setting();
                setting.setName(rs.getString("subjectName"));
                ss.setSetting(setting);

                subjectSettings.add(ss);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return subjectSettings;
    }

    // Get total number of search results
    public int getTotalSearchSubjectSettings(String name, String type) {
        StringBuilder sql = new StringBuilder(
            "SELECT COUNT(*) FROM subject_setting ss JOIN setting s ON ss.subject_id = s.setting_id WHERE s.status='active'AND ss.type IS NOT NULL"
        );
        List<Object> params = new ArrayList<>();

        if (name != null && !name.isEmpty()) {
            sql.append(" AND (ss.name LIKE ? OR ss.description LIKE ?)");
            params.add("%" + name + "%");
            params.add("%" + name + "%");
        }
        if (type != null && !type.isEmpty() && !type.equals("all")) {
            sql.append(" AND ss.type = ?");
            params.add(type);
        }

        try (PreparedStatement st = connection.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                st.setObject(i + 1, params.get(i));
            }
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return 0;
    }

    // Get all subject settings (non-paginated, for reference)
    public List<SubjectSetting> getAllSubjectSettings() {
        return getSubjectSettings(1, Integer.MAX_VALUE); // Use paginated method with large pageSize
    }

    public SubjectSetting getSubjectSettingById(int settingId) {
        String sql = "SELECT ss.setting_id, ss.subject_id, ss.name, ss.type, ss.value, ss.description, ss.status, s.name AS subjectName " +
                     "FROM subject_setting ss JOIN setting s ON ss.subject_id = s.setting_id WHERE ss.setting_id = ? AND s.status='active'AND ss.type IS NOT NULL";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, settingId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                SubjectSetting ss = new SubjectSetting();
                ss.setSettingId(rs.getInt("setting_id"));
                ss.setSubjectId(rs.getInt("subject_id"));
                ss.setName(rs.getString("name"));
                ss.setType(rs.getString("type"));
                ss.setValue(rs.getString("value"));
                ss.setDescription(rs.getString("description"));
                ss.setStatus(rs.getString("status"));

                Setting setting = new Setting();
                setting.setName(rs.getString("subjectName"));
                ss.setSetting(setting);

                return ss;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }

    public void addSubjectSetting(SubjectSetting ss) {
    String sql = "INSERT INTO subject_setting (subject_id, name, type, value, description, status) " +
                 "VALUES (?, ?, ?, ?, ?, ?)";
    try (PreparedStatement st = connection.prepareStatement(sql)) {
        st.setInt(1, ss.getSubjectId());

        // Tên không được null
        st.setString(2, ss.getName());

        // Type có thể null
        if (ss.getType() == null) {
            st.setNull(3, Types.VARCHAR);
        } else {
            st.setString(3, ss.getType());
        }

        // Value có thể null
        if (ss.getValue() == null) {
            st.setNull(4, Types.VARCHAR);
        } else {
            st.setString(4, ss.getValue());
        }

        // Description có thể null
        if (ss.getDescription() == null) {
            st.setNull(5, Types.VARCHAR);
        } else {
            st.setString(5, ss.getDescription());
        }

        // Status có thể null
        if (ss.getStatus() == null) {
            st.setNull(6, Types.VARCHAR);
        } else {
            st.setString(6, ss.getStatus());
        }

        st.executeUpdate();
    } catch (SQLException e) {
        System.out.println("Error inserting subject setting:");
        e.printStackTrace();
    }
}


    public void updateSubjectSetting(SubjectSetting ss) {
        String sql = "UPDATE subject_setting SET subject_id = ?, name = ?, type = ?, value = ?, description = ?, status = ? WHERE setting_id = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, ss.getSubjectId());
            st.setString(2, ss.getName());
            st.setString(3, ss.getType());
            st.setString(4, ss.getValue());
            st.setString(5, ss.getDescription());
            st.setString(6, ss.getStatus());
            st.setInt(7, ss.getSettingId());
            st.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public boolean deleteSubjectSetting(int settingId) {
        String sql = "DELETE FROM subject_setting WHERE setting_id = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, settingId);
            return st.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public Map<Integer, String> getSubjectMap() {
        Map<Integer, String> subjectMap = new LinkedHashMap<>();
        String sql = "SELECT setting_id, name FROM setting WHERE type = 'subject' AND status = 'active'";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                subjectMap.put(rs.getInt("setting_id"), rs.getString("name"));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return subjectMap;
    }
    public boolean changeStatus(int settingId) {
        String sql = "UPDATE subject_setting SET status = CASE WHEN status = 'active' THEN 'inactive' ELSE 'active' END WHERE setting_id = ?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, settingId);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    // Get all distinct types
    public List<String> getAllTypes() {
        List<String> types = new ArrayList<>();
        String sql = "SELECT DISTINCT name FROM subject_setting WHERE type IS NULL";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                types.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return types;
    }
    public boolean checkNameExistForSubject(String name, int subjectId) {
    String sql = "SELECT COUNT(*) FROM subject_setting WHERE name = ? AND subject_id = ?";
    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ps.setString(1, name);
        ps.setInt(2, subjectId);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0;
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}
}