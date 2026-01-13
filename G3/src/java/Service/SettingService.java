package Service;

import dal.SettingDBContext;
import model.Setting;
import java.util.List;

public class SettingService {
    
    private final SettingDBContext settingDAO = new SettingDBContext();
    
    public List<Setting> getAllSettings() {
        return settingDAO.getAllSettings();
    }
    
    public List<Setting> getSettings(int pageIndex, int pageSize) {
        return settingDAO.getSettings(pageIndex, pageSize);
    }
      
    public boolean validateSetting(Setting setting) {
        // Trim và kiểm tra rỗng
        if (setting.getName() == null || setting.getName().trim().isEmpty()) {
            return false;
        }
        if (setting.getDescription() == null || setting.getDescription().trim().isEmpty()) {
            return false;
        }
        return true;
    }
    public int getTotalSettings() {
        return settingDAO.getTotalSettings();
    }
     public boolean isNameExist(String name) {
        return settingDAO.checkNameExist(name);
    }
    public List<String> getAllTypes() {
        return settingDAO.getAllTypes();
    }
   public boolean addSettingWithNullType(Setting setting) {
    return settingDAO.addSettingWithNullType(setting);
} 
    public Setting getSettingById(int id) {
        return settingDAO.getSettingById(id);
    }
    
    public List<Setting> getSettingsByType(String type, int pageIndex, int pageSize) {
        return settingDAO.getSettingsByType(type, pageIndex, pageSize);
    }
    
    public int getTotalSettingsByType(String type) {
        return settingDAO.getTotalSettingsByType(type);
    }
    
    public boolean addSetting(Setting setting) {
        return settingDAO.addSetting(setting);
    }
    
   public boolean updateSetting(Setting setting) {
    // Kiểm tra dữ liệu hợp lệ
    if (setting.getName() == null || setting.getName().trim().isEmpty() || 
        setting.getDescription() == null || setting.getDescription().trim().isEmpty()) {
        return false;
    }

    // Trim dữ liệu
    setting.setName(setting.getName().trim());
    setting.setDescription(setting.getDescription().trim());
    
    return settingDAO.updateSetting(setting);
}
    
    public boolean deleteSetting(int settingId) {
        return settingDAO.deleteSetting(settingId);
    }
    
    public boolean changeStatus(int settingId) {
        return settingDAO.changeStatus(settingId);
    }
    
public List<Setting> searchAndFilterSettings(String name, String description, String type, int pageIndex, int pageSize) {
    return settingDAO.searchAndFilterSettings(name, description, type, pageIndex, pageSize);
}

public int getTotalSearchAndFilterResults(String name, String description, String type) {
    return settingDAO.getTotalSearchAndFilterResults(name, description, type);
}
    public List<Setting> searchSettings(String name, String description, int pageIndex, int pageSize) {
    return settingDAO.searchSettings(name, description, pageIndex, pageSize);
}
    public int getTotalSearchSettings(String name, String description) {
        return settingDAO.getTotalSearchSettings(name, description);
    }
}