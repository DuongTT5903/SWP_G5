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
public class RequirementInfor {
     private int requirementId;
    private String requirementName;
    private String requirementDescription;
    private String fullName;
    private Timestamp startIn;
    private Timestamp deadline;
    private String subjectSettingName;
    private int status;
    private String teamName;
    private int teamid;

    public RequirementInfor(int requirementId, String requirementName, String requirementDescription, String fullName, Timestamp startIn, Timestamp deadline, String subjectSettingName, int status, String teamName) {
        this.requirementId = requirementId;
        this.requirementName = requirementName;
        this.requirementDescription = requirementDescription;
        this.fullName = fullName;
        this.startIn = startIn;
        this.deadline = deadline;
        this.subjectSettingName = subjectSettingName;
        this.status = status;
        this.teamName = teamName;
    }

    public RequirementInfor(int requirementId, String requirementName, String requirementDescription, String fullName, Timestamp startIn, Timestamp deadline, String subjectSettingName, int status, String teamName, int teamid) {
        this.requirementId = requirementId;
        this.requirementName = requirementName;
        this.requirementDescription = requirementDescription;
        this.fullName = fullName;
        this.startIn = startIn;
        this.deadline = deadline;
        this.subjectSettingName = subjectSettingName;
        this.status = status;
        this.teamName = teamName;
        this.teamid = teamid;
    }

    public RequirementInfor(int requirementId, String requirementName, String requirementDescription, String fullName, Timestamp startIn, Timestamp deadline, String subjectSettingName, int status) {
        this.requirementId = requirementId;
        this.requirementName = requirementName;
        this.requirementDescription = requirementDescription;
        this.fullName = fullName;
        this.startIn = startIn;
        this.deadline = deadline;
        this.subjectSettingName = subjectSettingName;
        this.status = status;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getTeamid() {
        return teamid;
    }

    public void setTeamid(int teamid) {
        this.teamid = teamid;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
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

    public Timestamp getStartIn() {
        return startIn;
    }

    public void setStartIn(Timestamp startIn) {
        this.startIn = startIn;
    }

    public Timestamp getDeadline() {
        return deadline;
    }

    public void setDeadline(Timestamp deadline) {
        this.deadline = deadline;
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

    

    

    
}

