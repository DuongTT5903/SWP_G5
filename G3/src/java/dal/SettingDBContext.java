package dal;

import model.Setting;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SettingDBContext extends DBContext {
    
    // Get settings with pagination
    public List<Setting> getSettings(int pageIndex, int pageSize) {
        List<Setting> settings = new ArrayList<>();
        String sql = "SELECT * FROM setting WHERE type IS NOT NULL ORDER BY setting_id, name LIMIT ? OFFSET ?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, pageSize);
            ps.setInt(2, (pageIndex - 1) * pageSize);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Setting setting = new Setting();
                setting.setSettingId(rs.getInt("setting_id"));
                setting.setName(rs.getString("name"));
                setting.setType(rs.getString("type"));
                setting.setDescription(rs.getString("description"));
                setting.setStatus(rs.getString("status"));
                settings.add(setting);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return settings;
    }
    
    // Get total number of settings
    public int getTotalSettings() {
        String sql = "SELECT COUNT(*) FROM setting WHERE type IS NOT NULL";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return 0;
    }
    
    // Get settings by type with pagination
public List<Setting> getSettingsByType(String type, int pageIndex, int pageSize) {
    List<Setting> settings = new ArrayList<>();
    StringBuilder sql = new StringBuilder("SELECT * FROM setting WHERE 1=1 AND type IS NOT NULL");
    List<Object> params = new ArrayList<>();
    
    if (type != null && !type.isEmpty() && !type.equals("all")) {
        sql.append(" AND type = ?");
        params.add(type);
    }
    
    sql.append(" ORDER BY setting_id LIMIT ? OFFSET ?");
    params.add(pageSize);
    params.add((pageIndex - 1) * pageSize);
    
    try {
        PreparedStatement ps = connection.prepareStatement(sql.toString());
        for (int i = 0; i < params.size(); i++) {
            ps.setObject(i + 1, params.get(i));
        }
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            Setting setting = new Setting();
            setting.setSettingId(rs.getInt("setting_id"));
            setting.setName(rs.getString("name"));
            setting.setType(rs.getString("type"));
            setting.setDescription(rs.getString("description"));
            setting.setStatus(rs.getString("status"));
            settings.add(setting);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    
    return settings;
}
    public boolean addSettingWithNullType(Setting setting) {
    String sql = "INSERT INTO setting (name, type, description, status) VALUES (?, null, ?, ?)";
    
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, setting.getName());
        ps.setString(2, setting.getDescription());
        ps.setString(3, setting.getStatus());
        
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    // Get total number of settings by type
    public int getTotalSettingsByType(String type) {
        String sql = "SELECT COUNT(*) FROM setting WHERE type = ? AND type IS NOT NULL";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, type);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return 0;
    }
    
    // Get all settings (non-paginated, for reference)
    public List<Setting> getAllSettings() {
        List<Setting> settings = new ArrayList<>();
        String sql = "SELECT * FROM setting WHERE type IS NOT NULL ORDER BY type, name";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Setting setting = new Setting();
                setting.setSettingId(rs.getInt("setting_id"));
                setting.setName(rs.getString("name"));
                setting.setType(rs.getString("type"));
                setting.setDescription(rs.getString("description"));
                setting.setStatus(rs.getString("status"));
                settings.add(setting);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return settings;
    }
    
    // Get setting by ID
    public Setting getSettingById(int settingId) {
        Setting setting = null;
        String sql = "SELECT * FROM setting WHERE setting_id = ?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, settingId);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                setting = new Setting();
                setting.setSettingId(rs.getInt("setting_id"));
                setting.setName(rs.getString("name"));
                setting.setType(rs.getString("type"));
                setting.setDescription(rs.getString("description"));
                setting.setStatus(rs.getString("status"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return setting;
    }
    
    // Get all distinct types
    public List<String> getAllTypes() {
        List<String> types = new ArrayList<>();
        String sql = "SELECT DISTINCT name FROM setting WHERE type IS NULL";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                types.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return types;
    }
    
    // Add new setting
  public boolean addSetting(Setting setting) {
    String sql = "INSERT INTO setting (name, type, description, status) VALUES (?, ?, ?, ?)";
    
    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ps.setString(1, setting.getName());
        
        // Xử lý NULL thực sự
        if (setting.getType() == null) {
            ps.setNull(2, Types.VARCHAR); // Lưu NULL SQL
        } else {
            ps.setString(2, setting.getType());
        }
        
        ps.setString(3, setting.getDescription());
        ps.setString(4, setting.getStatus());
        
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    public boolean checkNameExist(String name) {
        String sql = "SELECT COUNT(*) FROM setting WHERE name = ?";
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
    // Update setting
    public boolean updateSetting(Setting setting) {
        String sql = "UPDATE setting SET name = ?, type = ?, description = ?, status = ? WHERE setting_id = ?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, setting.getName());
            ps.setString(2, setting.getType());
            ps.setString(3, setting.getDescription());
            ps.setString(4, setting.getStatus());
            ps.setInt(5, setting.getSettingId());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Delete setting
    public boolean deleteSetting(int settingId) {
        String sql = "DELETE FROM setting WHERE setting_id = ?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, settingId);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Change status (toggle between active and inactive)
    public boolean changeStatus(int settingId) {
        String sql = "UPDATE setting SET status = CASE WHEN status = 'active' THEN 'inactive' ELSE 'active' END WHERE setting_id = ?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, settingId);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Search settings with pagination
    public List<Setting> searchSettings(String name, String description, int pageIndex, int pageSize) {
        List<Setting> settings = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM setting WHERE 1=1 and type IS NOT NULL ");
        List<Object> params = new ArrayList<>();

        if (name != null && !name.isEmpty()) {
            sql.append(" AND (name LIKE ? OR description LIKE ?)");
            params.add("%" + name + "%");
            params.add("%" + name + "%");
        }

        sql.append(" ORDER BY setting_id LIMIT ? OFFSET ?");
        params.add(pageSize);
        params.add((pageIndex - 1) * pageSize);

        try {
            PreparedStatement ps = connection.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Setting setting = new Setting();
                setting.setSettingId(rs.getInt("setting_id"));
                setting.setName(rs.getString("name"));
                setting.setType(rs.getString("type"));
                setting.setDescription(rs.getString("description"));
                setting.setStatus(rs.getString("status"));
                settings.add(setting);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return settings;
    }

    // Get total number of search results
    public int getTotalSearchSettings(String name, String description) {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM setting WHERE 1=1 and type IS NOT NULL");
        List<Object> params = new ArrayList<>();

        if (name != null && !name.isEmpty()) {
            sql.append(" AND (name LIKE ? OR description LIKE ?)");
            params.add("%" + name + "%");
            params.add("%" + name + "%");
        }

        try {
            PreparedStatement ps = connection.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    public List<Setting> searchAndFilterSettings(String name, String description, String type, int pageIndex, int pageSize) {
    List<Setting> settings = new ArrayList<>();
    StringBuilder sql = new StringBuilder("SELECT * FROM setting WHERE 1=1 AND type IS NOT NULL");
    List<Object> params = new ArrayList<>();
    
    // Add search conditions
    if (name != null && !name.trim().isEmpty()) {
        sql.append(" AND name LIKE ?");
        params.add("%" + name.trim() + "%");
    }
    
    if (description != null && !description.trim().isEmpty()) {
        sql.append(" AND description LIKE ?");
        params.add("%" + description.trim() + "%");
    }
    
    // Add type filter
    if (type != null && !type.isEmpty() && !type.equals("all")) {
        sql.append(" AND type = ?");
        params.add(type);
    }
    
    sql.append(" ORDER BY setting_id LIMIT ? OFFSET ?");
    params.add(pageSize);
    params.add((pageIndex - 1) * pageSize);
    
    try {
        PreparedStatement ps = connection.prepareStatement(sql.toString());
        for (int i = 0; i < params.size(); i++) {
            ps.setObject(i + 1, params.get(i));
        }
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            Setting setting = new Setting();
            setting.setSettingId(rs.getInt("setting_id"));
            setting.setName(rs.getString("name"));
            setting.setType(rs.getString("type"));
            setting.setDescription(rs.getString("description"));
            setting.setStatus(rs.getString("status"));
            settings.add(setting);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    
    return settings;
}

public int getTotalSearchAndFilterResults(String name, String description, String type) {
    StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM setting WHERE 1=1 AND type IS NOT NULL");
    List<Object> params = new ArrayList<>();
    
    // Add search conditions
    if (name != null && !name.trim().isEmpty()) {
        sql.append(" AND name LIKE ?");
        params.add("%" + name.trim() + "%");
    }
    
    if (description != null && !description.trim().isEmpty()) {
        sql.append(" AND description LIKE ?");
        params.add("%" + description.trim() + "%");
    }
    
    // Add type filter
    if (type != null && !type.isEmpty() && !type.equals("all")) {
        sql.append(" AND type = ?");
        params.add(type);
    }
    
    try {
        PreparedStatement ps = connection.prepareStatement(sql.toString());
        for (int i = 0; i < params.size(); i++) {
            ps.setObject(i + 1, params.get(i));
        }
        ResultSet rs = ps.executeQuery();
        
        if (rs.next()) {
            return rs.getInt(1);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    
    return 0;
}


   public List<Setting> getSubjects() {
        // SQL to fetch subjects from the 'setting' table where type = 'Subject'
        String sql = "SELECT * FROM setting WHERE type = 'Subject'";
        List<Setting> settings = new ArrayList<>();
        
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Setting subject = new Setting();
                subject.setSettingId(rs.getInt("setting_id"));
                subject.setName(rs.getString("name"));
                settings.add(subject);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return settings;
    }

}