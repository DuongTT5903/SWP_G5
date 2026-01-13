package dal;

import model.Class;
import model.ClassStudent;
import model.Team;
import model.User;
import org.mindrot.jbcrypt.BCrypt;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.security.SecureRandom;

public class TeamDBContext extends DBContext {
    private static final Logger LOGGER = Logger.getLogger(TeamDBContext.class.getName());
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    // Constructor inherits from DBContext
    public TeamDBContext() {
        super(); // Calls DBContext constructor to initialize connection
        if (connection == null) {
            LOGGER.log(Level.SEVERE, "Failed to initialize database connection in TeamDBContext");
            throw new RuntimeException("Database connection is null");
        }
    }

    // === User Management Methods ===
    
    /**
     * Check if user exists by email
     */
    public User getUserByEmail(String email) {
        String sql = "SELECT user_id, email, full_name, role_id FROM user WHERE email = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setEmail(rs.getString("email"));
                user.setFullName(rs.getString("full_name"));
                user.setRoleId(rs.getInt("role_id"));
                return user;
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error fetching user by email: " + email, e);
        }
        return null;
    }

    /**
     * Create new user with generated password
     */

public User createUser(String email, String fullName, String password) {
    // Hash the password before storing it
    String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

    String sql = "INSERT INTO user (email, full_name, password, role_id) VALUES (?, ?, ?, 3)"; // role_id = 3 for student
    try (PreparedStatement stmt = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
        stmt.setString(1, email);
        stmt.setString(2, fullName);
        stmt.setString(3, hashedPassword); // Store the hashed password
        stmt.executeUpdate();

        ResultSet rs = stmt.getGeneratedKeys();
        if (rs.next()) {
            User user = new User();
            user.setUserId(rs.getInt(1));
            user.setEmail(email);
            user.setFullName(fullName);
            user.setRoleId(3);
            return user;
        }
    } catch (SQLException e) {
        LOGGER.log(Level.SEVERE, "Error creating user: " + email, e);
    }
    return null;
}

    /**
     * Add student to class
     */
    public void addStudentToClass(int studentId, int classId) {
        String sql = "INSERT INTO Class_Student (student_id, class_id, team_id, isLeader) VALUES (?, ?, NULL, 'no')";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, studentId);
            stmt.setInt(2, classId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error adding student to class", e);
            throw new RuntimeException("Failed to add student to class: " + e.getMessage());
        }
    }

    /**
     * Generate random password
     */
    public String generateRandomPassword(int length) {
        StringBuilder password = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            password.append(CHARACTERS.charAt(RANDOM.nextInt(CHARACTERS.length())));
        }
        return password.toString();
    }

    // === Class-related methods ===
    public Class getClassById(int classId) {
        Class classObj = null;
        String sql = "SELECT class_id, class_name FROM `Class` WHERE class_id = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, classId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                classObj = new Class();
                classObj.setClassId(rs.getInt("class_id"));
                classObj.setClassname(rs.getString("class_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return classObj;
    }

    // === Team-related methods ===
    public List<Team> getTeamsByClassId(int classId) {
        List<Team> teams = new ArrayList<>();
        String sql = "SELECT t.team_id, t.team_name, t.class_id " +
                     "FROM Team t " +
                     "INNER JOIN Class_Student cs ON t.team_id = cs.team_id " +
                     "WHERE t.class_id = ? " +
                     "GROUP BY t.team_id, t.team_name, t.class_id " +
                     "HAVING COUNT(cs.student_id) > 0";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, classId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Team team = new Team();
                team.setTeamId(rs.getInt("team_id"));
                team.setTeamName(rs.getString("team_name") != null ? rs.getString("team_name") : "");
                team.setClassId(rs.getInt("class_id"));
                team.setClassStudents(getTeamMembers(team.getTeamId(), classId));
                teams.add(team);
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error fetching teams by class ID with members", e);
            throw new RuntimeException("Failed to fetch teams: " + e.getMessage(), e);
        }

        return teams;
    }

    public List<ClassStudent> getTeamMembers(int teamId, int classId) {
        List<ClassStudent> members = new ArrayList<>();
        String sql = "SELECT cs.class_id, cs.team_id, cs.student_id, u.full_name, u.email, t.team_name, cs.isLeader " +
                     "FROM Class_Student cs " +
                     "JOIN user u ON cs.student_id = u.user_id " +
                     "JOIN Team t ON cs.team_id = t.team_id " +
                     "WHERE cs.team_id = ? AND cs.class_id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, teamId);
            stmt.setInt(2, classId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ClassStudent cs = new ClassStudent();
                cs.setClassId(rs.getInt("class_id"));
                cs.setTeamId(rs.getInt("team_id"));
                cs.setStudentId(rs.getInt("student_id"));
                cs.setFullName(rs.getString("full_name") != null ? rs.getString("full_name") : "");
                cs.setEmail(rs.getString("email") != null ? rs.getString("email") : "");
                cs.setTeamName(rs.getString("team_name") != null ? rs.getString("team_name") : "");
                cs.setIsLeader(rs.getString("isLeader") != null ? rs.getString("isLeader") : "");
                members.add(cs);
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error fetching team members for teamId: " + teamId + ", classId: " + classId, e);
            throw new RuntimeException("Failed to fetch team members: " + e.getMessage(), e);
        }

        return members;
    }

    public int getOrCreateTeam(String teamName, int classId) {
        String selectSql = "SELECT team_id FROM Team WHERE team_name = ? AND class_id = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(selectSql);
            stmt.setString(1, teamName);
            stmt.setInt(2, classId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("team_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        String insertSql = "INSERT INTO Team (team_name, class_id) VALUES (?, ?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(insertSql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, teamName);
            stmt.setInt(2, classId);
            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    public String getTeamNameById(int teamId) {
        String sql = "SELECT team_name FROM Team WHERE team_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, teamId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("team_name");
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error fetching team name by ID", e);
        }
        return null;
    }

    public void updateStudentTeam(int studentId, int classId, Integer teamId, String isLeader) {
        String sql = "UPDATE Class_Student SET team_id = ?, isLeader = ? WHERE student_id = ? AND class_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            if (teamId == null) {
                stmt.setNull(1, java.sql.Types.INTEGER);
            } else {
                stmt.setInt(1, teamId);
            }
            stmt.setString(2, isLeader);
            stmt.setInt(3, studentId);
            stmt.setInt(4, classId);
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                String insertSql = "INSERT INTO Class_Student (student_id, class_id, team_id, isLeader) VALUES (?, ?, ?, ?)";
                try (PreparedStatement insertStmt = connection.prepareStatement(insertSql)) {
                    insertStmt.setInt(1, studentId);
                    insertStmt.setInt(2, classId);
                    if (teamId == null) {
                        insertStmt.setNull(3, java.sql.Types.INTEGER);
                    } else {
                        insertStmt.setInt(3, teamId);
                    }
                    insertStmt.setString(4, isLeader);
                    insertStmt.executeUpdate();
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error updating student team", e);
            throw new RuntimeException("Failed to update student team: " + e.getMessage());
        }
    }

    public ClassStudent getStudentByIdAndClass(int studentId, int classId) {
        String sql = "SELECT student_id, team_id, isLeader FROM Class_Student WHERE student_id = ? AND class_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, studentId);
            stmt.setInt(2, classId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                ClassStudent student = new ClassStudent();
                student.setStudentId(rs.getInt("student_id"));
                student.setTeamId(rs.getInt("team_id"));
                student.setIsLeader(rs.getString("isLeader"));
                return student;
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error fetching student by ID and class", e);
        }
        return null;
    }

    // === ClassStudent-related methods ===
    public List<ClassStudent> getStudentsByClassId(int classId) {
        List<ClassStudent> students = new ArrayList<>();
        String sql = "SELECT cs.class_id, cs.team_id, cs.student_id, u.full_name, u.email, t.team_name, cs.isLeader " +
                     "FROM Class_Student cs " +
                     "JOIN user u ON cs.student_id = u.user_id " +
                     "LEFT JOIN Team t ON cs.team_id = t.team_id " +
                     "WHERE cs.class_id = ?";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, classId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ClassStudent student = new ClassStudent();
                student.setClassId(rs.getInt("class_id"));

                int teamId = rs.getInt("team_id");
                if (rs.wasNull()) teamId = 0;
                student.setTeamId(teamId);

                student.setStudentId(rs.getInt("student_id"));
                student.setFullName(rs.getString("full_name"));
                student.setEmail(rs.getString("email"));

                String teamName = rs.getString("team_name");
                student.setTeamName(teamName != null ? teamName : "");

                student.setIsLeader(rs.getString("isLeader"));
                students.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }

    public boolean isStudentInClass(int studentId, int classId) {
        String sql = "SELECT COUNT(*) FROM Class_Student WHERE student_id = ? AND class_id = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, studentId);
            stmt.setInt(2, classId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void transferStudent(int studentId, int classId, int newTeamId, String isLeader) {
        String sql;
        if (newTeamId == 0) {
            sql = "UPDATE Class_Student SET team_id = NULL, isLeader = NULL WHERE student_id = ? AND class_id = ?";
            try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setInt(1, studentId);
                stmt.setInt(2, classId);
                stmt.executeUpdate();
            } catch (SQLException e) {
                LOGGER.log(Level.SEVERE, "Error transferring student to Waiting List", e);
                throw new RuntimeException("Failed to transfer student to Waiting List: " + e.getMessage());
            }
        } else {
            sql = "UPDATE Class_Student SET team_id = ?, isLeader = ? WHERE student_id = ? AND class_id = ?";
            try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setInt(1, newTeamId);
                stmt.setString(2, isLeader);
                stmt.setInt(3, studentId);
                stmt.setInt(4, classId);
                int rowsAffected = stmt.executeUpdate();
                if (rowsAffected == 0) {
                    String insertSql = "INSERT INTO Class_Student (student_id, class_id, team_id, isLeader) VALUES (?, ?, ?, ?)";
                    try (PreparedStatement insertStmt = connection.prepareStatement(insertSql)) {
                        insertStmt.setInt(1, studentId);
                        insertStmt.setInt(2, classId);
                        insertStmt.setInt(3, newTeamId);
                        insertStmt.setString(4, isLeader);
                        insertStmt.executeUpdate();
                    }
                }
            } catch (SQLException e) {
                LOGGER.log(Level.SEVERE, "Error transferring student to team", e);
                throw new RuntimeException("Failed to transfer student to team: " + e.getMessage());
            }
        }
    }

    public List<ClassStudent> getWaitingListStudents(int classId) {
        List<ClassStudent> waitingList = new ArrayList<>();
        String sql = "SELECT cs.class_id, cs.student_id, u.full_name, u.email, cs.isLeader " +
                     "FROM Class_Student cs " +
                     "JOIN user u ON cs.student_id = u.user_id " +
                     "WHERE cs.class_id = ? AND cs.team_id IS NULL";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, classId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ClassStudent student = new ClassStudent();
                student.setClassId(rs.getInt("class_id"));
                student.setStudentId(rs.getInt("student_id"));
                student.setFullName(rs.getString("full_name") != null ? rs.getString("full_name") : "");
                student.setEmail(rs.getString("email") != null ? rs.getString("email") : "");
                student.setIsLeader(rs.getString("isLeader") != null ? rs.getString("isLeader") : "");
                waitingList.add(student);
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error fetching waiting list students for classId: " + classId, e);
            throw new RuntimeException("Failed to fetch waiting list students: " + e.getMessage(), e);
        }

        return waitingList;
    }

    public long getLeaderCount(int teamId, int classId) {
        String sql = "SELECT COUNT(*) FROM Class_Student WHERE team_id = ? AND class_id = ? AND LOWER(TRIM(isLeader)) = 'yes'";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, teamId);
            stmt.setInt(2, classId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error counting leaders in team", e);
        }
        return 0;
    }

    public int getTeamIdByNameAndClass(String teamName, int classId) {
        String sql = "SELECT team_id FROM Team WHERE team_name = ? AND class_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, teamName);
            stmt.setInt(2, classId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("team_id");
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error fetching team ID by name and class", e);
        }
        return -1;
    }

    public boolean isTeacherOfClass(int userId, int classId) {
        String sql = "SELECT COUNT(*) FROM Class WHERE class_id = ? AND teacher_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, classId);
            stmt.setInt(2, userId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error checking if user is teacher of class", e);
        }
        return false;
    }

    /**
     * Update team name by teamId, kiểm tra trùng tên trong cùng class
     */
    public boolean updateTeamName(int teamId, String newName) {
        // Lấy classId của team này
        int classId = -1;
        String getClassIdSql = "SELECT class_id FROM Team WHERE team_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(getClassIdSql)) {
            stmt.setInt(1, teamId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                classId = rs.getInt("class_id");
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error fetching class_id for team", e);
            throw new RuntimeException("Failed to fetch class_id for team: " + e.getMessage());
        }
        if (classId == -1) return false;
        // Kiểm tra trùng tên trong cùng class
        String checkSql = "SELECT COUNT(*) FROM Team WHERE team_name = ? AND class_id = ? AND team_id <> ?";
        try (PreparedStatement stmt = connection.prepareStatement(checkSql)) {
            stmt.setString(1, newName);
            stmt.setInt(2, classId);
            stmt.setInt(3, teamId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                // Đã tồn tại team cùng tên trong class
                return false;
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error checking duplicate team name", e);
            throw new RuntimeException("Failed to check duplicate team name: " + e.getMessage());
        }
        // Thực hiện update
        String sql = "UPDATE Team SET team_name = ? WHERE team_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, newName);
            stmt.setInt(2, teamId);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error updating team name", e);
            throw new RuntimeException("Failed to update team name: " + e.getMessage());
        }
    }
}