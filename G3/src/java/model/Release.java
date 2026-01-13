/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author LAPTOP
 */
public class Release {
    private int releaseId;
    private String releaseName;
    private String releaseDescription;
    private int requirementId;
    private String version;
    private java.sql.Date releaseDate;
    private String status;
    private int createdBy;
    private String filePath;
    private java.sql.Timestamp createdAt;

    public Release() {
    }

    public Release(int releaseId, String releaseName, String releaseDescription, int requirementId, String version, java.sql.Date releaseDate, String status, int createdBy, String filePath) {
        this.releaseId = releaseId;
        this.releaseName = releaseName;
        this.releaseDescription = releaseDescription;
        this.requirementId = requirementId;
        this.version = version;
        this.releaseDate = releaseDate;
        this.status = status;
        this.createdBy = createdBy;
        this.filePath = filePath;
    }

    public Release(int releaseId, String releaseName, int requirementId, int createdBy, String filePath) {
        this.releaseId = releaseId;
        this.releaseName = releaseName;
        this.requirementId = requirementId;
        this.createdBy = createdBy;
        this.filePath = filePath;
    }
    
    public Release(int releaseId, String releaseName, int requirementId, int createdBy, String filePath, java.sql.Timestamp createdAt) {
        this.releaseId = releaseId;
        this.releaseName = releaseName;
        this.requirementId = requirementId;
        this.createdBy = createdBy;
        this.filePath = filePath;
        this.createdAt = createdAt;
    }

    public int getReleaseId() {
        return releaseId;
    }

    public void setReleaseId(int releaseId) {
        this.releaseId = releaseId;
    }

    public String getReleaseName() {
        return releaseName;
    }

    public void setReleaseName(String releaseName) {
        this.releaseName = releaseName;
    }

    public int getRequirementId() {
        return requirementId;
    }

    public void setRequirementId(int requirementId) {
        this.requirementId = requirementId;
    }

    public String getReleaseDescription() {
        return releaseDescription;
    }

    public void setReleaseDescription(String releaseDescription) {
        this.releaseDescription = releaseDescription;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public java.sql.Date getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(java.sql.Date releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }



    public int getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(int createdBy) {
        this.createdBy = createdBy;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
    
    public java.sql.Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(java.sql.Timestamp createdAt) {
        this.createdAt = createdAt;
    }
    
}
