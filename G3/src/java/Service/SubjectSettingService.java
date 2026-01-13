package Service;

import dal.SubjectSettingDBContext;
import model.SubjectSetting;
import java.util.List;
import java.util.Map;

public class SubjectSettingService {

    private final SubjectSettingDBContext subjectSettingDAO = new SubjectSettingDBContext();

    public List<SubjectSetting> getSubjectSettings(int pageIndex, int pageSize) {
        return subjectSettingDAO.getSubjectSettings(pageIndex, pageSize);
    }
public boolean isNameExistForSubject(String name, int subjectId) {
    return subjectSettingDAO.checkNameExistForSubject(name, subjectId);
}
    
    public boolean validateSubjectSetting(SubjectSetting ss) {
        return ss.getName() != null && !ss.getName().trim().isEmpty() &&
               ss.getType() != null && !ss.getType().trim().isEmpty() &&
               ss.getValue() != null && !ss.getValue().trim().isEmpty();
    }
    public int getTotalSubjectSettings() {
        return subjectSettingDAO.getTotalSubjectSettings();
    }

    public List<SubjectSetting> getAllSubjectSettings() {
        return subjectSettingDAO.getAllSubjectSettings();
    }

    public SubjectSetting getSubjectSettingById(int settingId) {
        return subjectSettingDAO.getSubjectSettingById(settingId);
    }

    public List<SubjectSetting> getSubjectSettingsBySubjectId(int subjectId, int pageIndex, int pageSize) {
        return subjectSettingDAO.getSubjectSettingsBySubjectId(subjectId, pageIndex, pageSize);
    }

    public int getTotalSubjectSettingsBySubjectId(int subjectId) {
        return subjectSettingDAO.getTotalSubjectSettingsBySubjectId(subjectId);
    }

    public void addSubjectSetting(SubjectSetting ss) {
        subjectSettingDAO.addSubjectSetting(ss);
    }

    public void updateSubjectSetting(SubjectSetting ss) {
        subjectSettingDAO.updateSubjectSetting(ss);
    }

    public boolean deleteSubjectSetting(int settingId) {
        return subjectSettingDAO.deleteSubjectSetting(settingId);
    }

    public Map<Integer, String> getSubjectMap() {
        return subjectSettingDAO.getSubjectMap();
    }

    public List<SubjectSetting> searchSubjectSettings(String name, String type, int pageIndex, int pageSize) {
        return subjectSettingDAO.searchSubjectSettings(name, type, pageIndex, pageSize);
    }
 public boolean changeStatus(int settingId) {
        return subjectSettingDAO.changeStatus(settingId);
    }
    public int getTotalSearchSubjectSettings(String name, String type) {
        return subjectSettingDAO.getTotalSearchSubjectSettings(name, type);
    }

    public List<String> getAllTypes() {
        return subjectSettingDAO.getAllTypes();
    }
}