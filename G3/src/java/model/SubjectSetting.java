/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class SubjectSetting {
    private int settingId;
    private int subjectId;
    private String name;
    private String type;
    private String value;
    private String description; 
    private int priority;
    private String status;
    private Setting setting;

    public SubjectSetting(int settingId, int subjectId, String name, String type, String value, String description, int priority, String status, Setting setting) {
        this.settingId = settingId;
        this.subjectId = subjectId;
        this.name = name;
        this.type = type;
        this.value = value;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.setting = setting;
    }

    public SubjectSetting(int settingId, int subjectId, String name, String type, String value, String description, int priority, String status) {
        this.settingId = settingId;
        this.subjectId = subjectId;
        this.name = name;
        this.type = type;
        this.value = value;
        this.description = description;
        this.priority = priority;
        this.status = status;
    }

    
    
    public void setSetting(Setting setting) {
        this.setting = setting;
    }

    public Setting getSetting() {
        return setting;
    }

    public SubjectSetting() {
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    

    public int getSettingId() {
        return settingId;
    }

    public void setSettingId(int settingId) {
        this.settingId = settingId;
    }

    public int getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(int subjectId) {
        this.subjectId = subjectId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}

