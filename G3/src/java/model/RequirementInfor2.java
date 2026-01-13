/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Timestamp;

/**
 *
 * @author LAPTOP
 */
public class RequirementInfor2 {
     private int requirementId;
    private String requirementName;
    private String requirementDescription;
    private String fullName;
    private String subjectSettingName;
    private int status;
    private String teamName;

    public RequirementInfor2(int requirementId, String requirementName, String requirementDescription, String fullName, String subjectSettingName, int status, String teamName) {
        this.requirementId = requirementId;
        this.requirementName = requirementName;
        this.requirementDescription = requirementDescription;
        this.fullName = fullName;
        this.subjectSettingName = subjectSettingName;
        this.status = status;
        this.teamName = teamName;
    }

    

    public RequirementInfor2() {
    }

    
    public int getRequirementId() {
        return requirementId;
    }

    public void setRequirementId(int requirementId) {
        this.requirementId = requirementId;
    }

    public String getRequirementName() {
        return requirementName;
    }

    public void setRequirementName(String requirementName) {
        this.requirementName = requirementName;
    }

    public String getRequirementDescription() {
        return requirementDescription;
    }

    public void setRequirementDescription(String requirementDescription) {
        this.requirementDescription = requirementDescription;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getSubjectSettingName() {
        return subjectSettingName;
    }

    public void setSubjectSettingName(String subjectSettingName) {
        this.subjectSettingName = subjectSettingName;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
    
    
    
}
