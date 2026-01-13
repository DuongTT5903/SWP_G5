package model;
import java.util.ArrayList;
import java.util.List;

public class Team {
    private int teamId;
    private String teamName;
    private int classId;
    private List<ClassStudent> classStudents;
    
    public Team() {
        this.classStudents = new ArrayList<>();
    }
    
    public Team(int teamId, String teamName, int classId) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.classId = classId;
        this.classStudents = new ArrayList<>();
    }
    
    public String getTeamName() {
        return teamName;
    }
    
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }
    
    public int getTeamId() {
        return teamId;
    }
    
    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }
    
    public int getClassId() {
        return classId;
    }
    
    public void setClassId(int classId) {
        this.classId = classId;
    }
    
    public List<ClassStudent> getClassStudents() {
        return classStudents;
    }
    
    public void setClassStudents(List<ClassStudent> classStudents) {
        this.classStudents = classStudents;
    }
    
    // Add this method for JSP compatibility
    public List<ClassStudent> getMembers() {
        return this.classStudents;
    }
    
    public void setMembers(List<ClassStudent> members) {
        this.classStudents = members;
    }
}