package Service;

import dal.TeamDBContext;
import model.Class;
import model.ClassStudent;
import model.Team;
import model.User;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TeamService {
    private static final Logger LOGGER = Logger.getLogger(TeamService.class.getName());
    private final TeamDBContext teamDB;

    public TeamService() {
        this.teamDB = new TeamDBContext();
    }

    // === User Management Methods ===
    
    /**
     * Get user by email
     */
    public User getUserByEmail(String email) {
        return teamDB.getUserByEmail(email);
    }
    
    /**
     * Create new user with generated password
     */
    public User createUser(String email, String fullName, String password) {
        return teamDB.createUser(email, fullName, password);
    }
    
    /**
     * Add student to class
     */
    public void addStudentToClass(int studentId, int classId) {
        teamDB.addStudentToClass(studentId, classId);
    }
    
    /**
     * Generate random password
     */
    public String generateRandomPassword(int length) {
        return teamDB.generateRandomPassword(length);
    }

    // === Class-related methods ===
    public Class getClassById(int classId) {
        return teamDB.getClassById(classId);
    }

    // === Team-related methods ===
    public List<Team> getTeamsByClassId(int classId) {
        return teamDB.getTeamsByClassId(classId);
    }

    public List<ClassStudent> getTeamMembers(int teamId, int classId) {
        return teamDB.getTeamMembers(teamId, classId);
    }

    public int getOrCreateTeam(String teamName, int classId) {
        return teamDB.getOrCreateTeam(teamName, classId);
    }

    public String getTeamNameById(int teamId) {
        return teamDB.getTeamNameById(teamId);
    }

    public void updateStudentTeam(int studentId, int classId, int teamId, String isLeader) {
        teamDB.updateStudentTeam(studentId, classId, teamId, isLeader);
    }

    public ClassStudent getStudentByIdAndClass(int studentId, int classId) {
        return teamDB.getStudentByIdAndClass(studentId, classId);
    }

    public int getTeamIdByNameAndClass(String teamName, int classId) {
        return teamDB.getTeamIdByNameAndClass(teamName, classId);
    }

    public long getLeaderCount(int teamId, int classId) {
        return teamDB.getLeaderCount(teamId, classId);
    }

    // === ClassStudent-related methods ===
    public List<ClassStudent> getStudentsByClassId(int classId) {
        return teamDB.getStudentsByClassId(classId);
    }

    public boolean isStudentInClass(int studentId, int classId) {
        return teamDB.isStudentInClass(studentId, classId);
    }

    public void transferStudent(int studentId, int classId, int newTeamId, String isLeader) {
        teamDB.transferStudent(studentId, classId, newTeamId, isLeader);
    }

    public List<ClassStudent> getWaitingListStudents(int classId) {
        return teamDB.getWaitingListStudents(classId);
    }

    // === Permission check methods ===
    public boolean isTeacherOfClass(int userId, int classId) {
        return teamDB.isTeacherOfClass(userId, classId);
    }
}