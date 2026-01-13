package model;

public class ClassStudent {
    private int classId; // Populated from cs.class_id
    private int teamId; // Populated from cs.team_id
    private int studentId; // Populated from cs.student_id
    private String isLeader; // Assuming database uses BIT/BOOLEAN
    private String fullName; // From user.full_name
    private String email; // From user.email
    private String teamName; // Renamed from currentTeam to match team_name

    // private User user; // Commented out as it's unused

    public ClassStudent() {
        // Empty constructor
    }

    public ClassStudent(int classId, int teamId, int studentId, String isLeader) {
        this.classId = classId;
        this.teamId = teamId;
        this.studentId = studentId;
        this.isLeader = isLeader;
    }

    // Getters and Setters
    public int getClassId() {
        return classId;
    }

    public void setClassId(int classId) {
        this.classId = classId;
    }

    public int getTeamId() {
        return teamId;
    }

    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getIsLeader() {
        return isLeader;
    }

    public void setIsLeader(String isLeader) {
        this.isLeader = isLeader;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }
}