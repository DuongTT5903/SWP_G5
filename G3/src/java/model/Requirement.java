/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Requirement {

    private int requirementId;
    private String name;
    private String description;
    private int milestoneid;
    private int ownerid;
    private int teamid;
    private int status;

    public Requirement() {
    }

    public Requirement(int requirementId, String name, String description, int milestoneid, int ownerid, int teamid, int status) {
        this.requirementId = requirementId;
        this.name = name;
        this.description = description;
        this.milestoneid = milestoneid;
        this.ownerid = ownerid;
        this.teamid = teamid;
        this.status = status;
    }

    public Requirement(int requirementId, String description) {
        this.requirementId = requirementId;
        this.description = description;
    }
    

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getRequirementId() {
        return requirementId;
    }

    public void setRequirementId(int requirementId) {
        this.requirementId = requirementId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getMilestoneid() {
        return milestoneid;
    }

    public void setMilestoneid(int milestoneid) {
        this.milestoneid = milestoneid;
    }

    public int getOwnerid() {
        return ownerid;
    }

    public void setOwnerid(int ownerid) {
        this.ownerid = ownerid;
    }

    public int getTeamid() {
        return teamid;
    }

    public void setTeamid(int teamid) {
        this.teamid = teamid;
    }

}
