package dal;

import model.Class;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.Setting;
import model.SubjectSetting;
import model.User;

public class ClassDBContext extends DBContext {

    public List<Map<String, Object>> getAllClassesWithDetails() {
        List<Map<String, Object>> classes = new ArrayList<>();
        String sql = "SELECT c.class_id, c.class_name, ss.name AS subject_name, u.full_name AS teacher_name, "
                + "       (SELECT COUNT(*) FROM class_student cs WHERE cs.class_id = c.class_id) AS student_count, "
                + "       c.status AS class_status "
                + "FROM `Class` c "
                + "JOIN setting ss ON c.subject_id = ss.setting_id "
                + "JOIN user u ON c.teacher_id = u.user_id "
                + "ORDER BY c.class_id";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> classDetails = new HashMap<>();
                classDetails.put("classId", rs.getInt("class_id"));
                classDetails.put("className", rs.getString("class_name"));
                classDetails.put("subjectName", rs.getString("subject_name"));
                classDetails.put("teacherName", rs.getString("teacher_name"));
                classDetails.put("studentCount", rs.getInt("student_count"));
                classDetails.put("status", rs.getString("class_status"));
                classes.add(classDetails);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return classes;
    }

    public Map<String, Object> getClassById(int classId) {
        Map<String, Object> classDetails = new HashMap<>();
        String sql = "SELECT c.class_id, c.class_name, c.subject_id, c.teacher_id, c.status, "
                + "       ss.name AS subject_name, u.full_name AS teacher_name, "
                + "       (SELECT COUNT(*) FROM class_student cs WHERE cs.class_id = c.class_id) AS student_count "
                + "FROM `Class` c "
                + "JOIN setting ss ON c.subject_id = ss.setting_id "
                + "JOIN user u ON c.teacher_id = u.user_id "
                + "WHERE c.class_id = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, classId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                classDetails.put("classId", rs.getInt("class_id"));
                classDetails.put("className", rs.getString("class_name"));
                classDetails.put("subjectId", rs.getInt("subject_id"));
                classDetails.put("teacherId", rs.getInt("teacher_id"));
                classDetails.put("status", rs.getString("status"));
                classDetails.put("subjectName", rs.getString("subject_name"));
                classDetails.put("teacherName", rs.getString("teacher_name"));
                classDetails.put("studentCount", rs.getInt("student_count"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return classDetails;
    }

    public boolean addClass(String className, int subjectId, int teacherId, String status) {
        // 1. Kiểm tra trùng tên lớp
        String checkSql = "SELECT COUNT(*) FROM `class` WHERE class_name = ?";
        try (PreparedStatement checkStmt = connection.prepareStatement(checkSql)) {
            checkStmt.setString(1, className);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("Class name already exists.");
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

        // 2. Nếu không trùng thì mới thêm
        String insertClassSql = "INSERT INTO `class` (class_name, subject_id, teacher_id, status) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(insertClassSql)) {
            ps.setString(1, className);
            ps.setInt(2, subjectId);
            ps.setInt(3, teacherId);
            ps.setString(4, status);
            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateClass(int classId, String className, int subjectId, int teacherId, String status) {
        // 1. Kiểm tra trùng tên lớp
        String checkSql = "SELECT COUNT(*) FROM `class` WHERE class_name = ?";
        try (PreparedStatement checkStmt = connection.prepareStatement(checkSql)) {
            checkStmt.setString(1, className);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("Class name already exists.");
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        
        String updateClassSql = "UPDATE `class` SET class_name = ?, subject_id = ?, teacher_id = ?, status = ? WHERE class_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(updateClassSql)) {
            ps.setString(1, className);
            ps.setInt(2, subjectId);
            ps.setInt(3, teacherId);
            ps.setString(4, status);
            ps.setInt(5, classId);
            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public int countClasses(String keyword) {
        int count = 0;
        try {
            String sql = "SELECT COUNT(*) FROM class WHERE class_name LIKE ?";
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, "%" + keyword + "%");
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                count = rs.getInt(1);
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }

    public List<Map<String, Object>> getClassesByKeywordPaging(String keyword, int offset, int pageSize, String sortBy, String order) {
        List<Map<String, Object>> list = new ArrayList<>();
        try {
            String sql = "SELECT c.class_id, c.class_name, ss.name AS subject_name, u.full_name AS teacher_name, "
                    + "       (SELECT COUNT(*) FROM class_student cs WHERE cs.class_id = c.class_id) AS student_count, "
                    + "       c.status AS class_status "
                    + "FROM `Class` c "
                    + "JOIN setting ss ON c.subject_id = ss.setting_id "
                    + "JOIN user u ON c.teacher_id = u.user_id "
                    + "WHERE c.class_name LIKE ? ";

            if ("class_id".equals(sortBy)) {
                sql += "ORDER BY c.class_id " + ("desc".equalsIgnoreCase(order) ? "DESC" : "ASC");
            } else if ("student_count".equals(sortBy)) {
                sql += "ORDER BY student_count " + ("desc".equalsIgnoreCase(order) ? "DESC" : "ASC");
            } else {
                sql += "ORDER BY c.class_id ASC"; // Default sorting by class_id ascending
            }

            sql += " LIMIT ?, ?";

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setInt(2, offset);
            ps.setInt(3, pageSize);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> classDetails = new HashMap<>();
                classDetails.put("classId", rs.getInt("class_id"));
                classDetails.put("className", rs.getString("class_name"));
                classDetails.put("subjectName", rs.getString("subject_name"));
                classDetails.put("teacherName", rs.getString("teacher_name"));
                classDetails.put("studentCount", rs.getInt("student_count"));
                classDetails.put("status", rs.getString("class_status"));
                list.add(classDetails);
            }

            rs.close();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Map<String, Object>> getAllStudents() {
        List<Map<String, Object>> students = new ArrayList<>();
        String sql = "SELECT user_id, full_name FROM user WHERE role = 'student'";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Map<String, Object> student = new HashMap<>();
                student.put("userId", rs.getInt("user_id"));
                student.put("fullName", rs.getString("full_name"));
                students.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    public List<Map<String, Object>> getStudentsByClassId(int classId) {
        List<Map<String, Object>> students = new ArrayList<>();
        String sql = "SELECT u.user_id, u.full_name FROM user u " +
                     "JOIN Class_Student cs ON u.user_id = cs.student_id " +
                     "WHERE cs.class_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, classId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> student = new HashMap<>();
                    student.put("userId", rs.getInt("user_id"));
                    student.put("fullName", rs.getString("full_name"));
                    students.add(student);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    public List<Map<String, Object>> getMilestonesByClassId(int classId) {
        List<Map<String, Object>> milestones = new ArrayList<>();
        String sql = "SELECT m.milestone_id, m.class_id, m.assignment_id, m.description, m.status, m.start_in, m.deadline, s.name " +
                     "FROM Milestone m " +
                     "JOIN subject_setting s ON m.assignment_id = s.setting_id " +
                     "WHERE m.class_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, classId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> milestone = new HashMap<>();
                milestone.put("milestoneId", rs.getInt("milestone_id"));
                milestone.put("classId", rs.getInt("class_id"));
                milestone.put("assignmentId", rs.getInt("assignment_id"));
                milestone.put("description", rs.getString("description"));
                milestone.put("status", rs.getString("status"));
                milestone.put("startIn", rs.getTimestamp("start_in"));
                milestone.put("deadline", rs.getTimestamp("deadline"));
                milestone.put("name", rs.getString("name"));
                milestones.add(milestone);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return milestones;
    }

    // Method mới: lấy milestone theo subject_id của class
    public List<Map<String, Object>> getMilestonesBySubjectId(int subjectId) {
        List<Map<String, Object>> milestones = new ArrayList<>();
        String sql = "SELECT s.setting_id, s.name, s.description " +
                     "FROM subject_setting s " +
                     "WHERE s.type = 'milestone' AND s.subject_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, subjectId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> milestone = new HashMap<>();
                milestone.put("settingId", rs.getInt("setting_id"));
                milestone.put("name", rs.getString("name"));
                milestone.put("description", rs.getString("description"));
                milestones.add(milestone);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return milestones;
    }

    // Method cũ nhưng được sửa để filter theo subject_id
    public List<Map<String, Object>> getMilestonesNotAssignedToClass(int classId) {
        List<Map<String, Object>> milestones = new ArrayList<>();
        String sql = "SELECT s.setting_id, s.name, s.description " +
                     "FROM subject_setting s " +
                     "JOIN class c ON s.subject_id = c.subject_id " +
                     "WHERE s.type = 'milestone' " +
                     "AND c.class_id = ? " +
                     "AND s.setting_id NOT IN (SELECT assignment_id FROM Milestone WHERE class_id = ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, classId);
            ps.setInt(2, classId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> milestone = new HashMap<>();
                milestone.put("settingId", rs.getInt("setting_id"));
                milestone.put("name", rs.getString("name"));
                milestone.put("description", rs.getString("description"));
                milestones.add(milestone);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return milestones;
    }

  public boolean addMilestoneToClass(int classId, int assignmentId, String description, String startIn, String deadline, String status) {
    String sql = "INSERT INTO Milestone (class_id, assignment_id, description, status, start_in, deadline) VALUES (?, ?, ?, ?, ?, ?)";
    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ps.setInt(1, classId);
        ps.setInt(2, assignmentId);
        ps.setString(3, description);
        ps.setString(4, status);
        ps.setTimestamp(5, Timestamp.valueOf(startIn));
        ps.setTimestamp(6, Timestamp.valueOf(deadline));
        int result = ps.executeUpdate();
        return result > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public boolean updateMilestone(int milestoneId, int classId, int assignmentId, String description, String startIn, String deadline, String status) {
    String sql = "UPDATE Milestone SET assignment_id = ?, description = ?, start_in = ?, deadline = ?, status = ? WHERE milestone_id = ? AND class_id = ?";
    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ps.setInt(1, assignmentId);
        ps.setString(2, description);
        ps.setTimestamp(3, Timestamp.valueOf(startIn));
        ps.setTimestamp(4, Timestamp.valueOf(deadline));
        ps.setString(5, status);
        ps.setInt(6, milestoneId);
        ps.setInt(7, classId);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

    public List<Setting> getSubjects() {
        List<Setting> subjects = new ArrayList<>();
        String sql = "SELECT setting_id, name, type FROM setting WHERE type = 'subject'";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Setting setting = new Setting();
                setting.setSettingId(rs.getInt("setting_id"));
                setting.setName(rs.getString("name"));
                setting.setType(rs.getString("type"));
                subjects.add(setting);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return subjects;
    }

    // Lấy danh sách class mà giáo viên dạy
    public List<Map<String, Object>> getClassesByTeacherId(int teacherId) {
        List<Map<String, Object>> classes = new ArrayList<>();
        String sql = "SELECT c.class_id, c.class_name, ss.name AS subject_name, u.full_name AS teacher_name, " +
                "       (SELECT COUNT(*) FROM class_student cs WHERE cs.class_id = c.class_id) AS student_count, " +
                "       c.status AS class_status " +
                "FROM `Class` c " +
                "JOIN setting ss ON c.subject_id = ss.setting_id " +
                "JOIN user u ON c.teacher_id = u.user_id " +
                "WHERE c.teacher_id = ? " +
                "ORDER BY c.class_id";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, teacherId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> classDetails = new HashMap<>();
                classDetails.put("classId", rs.getInt("class_id"));
                classDetails.put("className", rs.getString("class_name"));
                classDetails.put("subjectName", rs.getString("subject_name"));
                classDetails.put("teacherName", rs.getString("teacher_name"));
                classDetails.put("studentCount", rs.getInt("student_count"));
                classDetails.put("status", rs.getString("class_status"));
                classes.add(classDetails);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return classes;
    }

    // Lấy danh sách class mà sinh viên đang học
    public List<Map<String, Object>> getClassesByStudentId(int studentId) {
        List<Map<String, Object>> classes = new ArrayList<>();
        String sql = "SELECT c.class_id, c.class_name, ss.name AS subject_name, u.full_name AS teacher_name, " +
                "       (SELECT COUNT(*) FROM class_student cs WHERE cs.class_id = c.class_id) AS student_count, " +
                "       c.status AS class_status " +
                "FROM `Class` c " +
                "JOIN setting ss ON c.subject_id = ss.setting_id " +
                "JOIN user u ON c.teacher_id = u.user_id " +
                "JOIN class_student cs ON cs.class_id = c.class_id " +
                "WHERE cs.student_id = ? " +
                "ORDER BY c.class_id";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> classDetails = new HashMap<>();
                classDetails.put("classId", rs.getInt("class_id"));
                classDetails.put("className", rs.getString("class_name"));
                classDetails.put("subjectName", rs.getString("subject_name"));
                classDetails.put("teacherName", rs.getString("teacher_name"));
                classDetails.put("studentCount", rs.getInt("student_count"));
                classDetails.put("status", rs.getString("class_status"));
                classes.add(classDetails);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return classes;
    }
    
    
    public boolean isClassNameExists(String className, int excludeClassId) {
    String sql = "SELECT COUNT(*) FROM classes WHERE class_name = ? AND class_id != ?";
    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
        stmt.setString(1, className);
        stmt.setInt(2, excludeClassId);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0;
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}

}