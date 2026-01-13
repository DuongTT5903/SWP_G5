/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.logging.Logger;

public class Setting {
    private int settingId;
    private String name;
    private String type;
    private String description;
    private int priority;
    private String status;

    public Setting() {
    }

    public Setting(int settingId, String name, String type, String description, int priority, String status) {
        this.settingId = settingId;
        this.name = name;
        this.type = type;
        this.description = description;
        this.priority = priority;
        this.status = status;
    }
  public Setting(int settingId, String name, String type, String description, String status) {
        this.settingId = settingId;
        this.name = name;
        this.type = type;
        this.description = description;

        this.status = status;
    }
    

     public Setting(String name, String type, String description, String status) {
        this.name = name;
        this.type = type;
        this.description = description;
        this.status = status;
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

