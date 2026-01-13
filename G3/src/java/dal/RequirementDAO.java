/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.Timestamp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Milestone;
import model.Requirement;
import model.RequirementInfor;
import model.RequirementInfor2;
import model.TeamStudentInfo;
import model.User;
import model.Team;

/**
 *
 * @author LAPTOP
 */
public class RequirementDAO extends DBContext {

    public List<RequirementInfor> getAllRequirementByTeam(int teamId) {
        List<RequirementInfor> list = new ArrayList<>();
        String sql = "SELECT r.requirement_id, r.requirement_name, r.requirement_description, "
                + "u.full_name, m.start_in, m.deadline, s.name AS subject_setting_name, r.status "
                + "FROM requirement r "
                + "JOIN user u ON r.owner_id = u.user_id "
                + "JOIN milestone m ON r.milestone_id = m.milestone_id "
                + "JOIN team t ON t.team_id = r.team_id "
                + "JOIN subject_setting s ON m.assignment_id = s.setting_id "
                + "WHERE r.team_id = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, teamId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                RequirementInfor req = new RequirementInfor(
                        rs.getInt("requirement_id"),
                        rs.getString("requirement_name"),
                        rs.getString("requirement_description"),
                        rs.getString("full_name"),
                        rs.getTimestamp("start_in"),
                        rs.getTimestamp("deadline"),
                        rs.getString("subject_setting_name"),
                        rs.getInt("status")
                );
                list.add(req);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<RequirementInfor> getAllRequirementByClass(int ClassId) {
        List<RequirementInfor> list = new ArrayList<>();
        String sql = "SELECT r.requirement_id, r.requirement_name, r.requirement_description, \n"
                + " u.full_name, m.start_in, m.deadline, s.name AS subject_setting_name, r.status, t.team_name\n"
                + "FROM requirement r\n"
                + "JOIN user u ON r.owner_id = u.user_id\n"
                + "JOIN milestone m ON r.milestone_id = m.milestone_id\n"
                + "JOIN team t ON t.team_id = r.team_id \n"
                + "JOIN subject_setting s ON m.assignment_id = s.setting_id\n"
                + "join class cc on cc.class_id = t.class_id\n"
                + "WHERE  cc.class_id = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, ClassId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                RequirementInfor req = new RequirementInfor(
                        rs.getInt("requirement_id"),
                        rs.getString("requirement_name"),
                        rs.getString("requirement_description"),
                        rs.getString("full_name"),
                        rs.getTimestamp("start_in"),
                        rs.getTimestamp("deadline"),
                        rs.getString("subject_setting_name"),
                        rs.getInt("status"),
                        rs.getString("team_name")
                );
                list.add(req);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<RequirementInfor2> getAllRequirementDoneByClass(int classID) {
        List<RequirementInfor2> list = new ArrayList<>();
        String sql = "SELECT r.requirement_id, r.requirement_name, r.requirement_description,\n"
                + "u.full_name, s.name AS subject_setting_name, r.status , t.team_name \n"
                + "FROM requirement r\n"
                + "JOIN user u ON r.owner_id = u.user_id\n"
                + "JOIN milestone m ON r.milestone_id = m.milestone_id\n"
                + "JOIN team t ON t.team_id = r.team_id \n"
                + "JOIN subject_setting s ON m.assignment_id = s.setting_id\n"
                + "join class cc on cc.class_id = t.class_id\n"
                + "WHERE r.status = 1 and cc.class_id = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, classID);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                RequirementInfor2 req = new RequirementInfor2(
                        rs.getInt("requirement_id"),
                        rs.getString("requirement_name"),
                        rs.getString("requirement_description"),
                        rs.getString("full_name"),
                        rs.getString("subject_setting_name"),
                        rs.getInt("status"),
                        rs.getString("team_name")
                );
                list.add(req);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public RequirementInfor getRequirementByID(int ID) {
        String sql = "SELECT r.requirement_id, r.requirement_name, r.requirement_description, \n"
                + "u.full_name, m.start_in, m.deadline, s.name AS subject_setting_name, r.status \n"
                + "FROM requirement r \n"
                + "JOIN user u ON r.owner_id = u.user_id\n"
                + "JOIN milestone m ON r.milestone_id = m.milestone_id \n"
                + "JOIN team t ON t.team_id = r.team_id \n"
                + "JOIN subject_setting s ON m.assignment_id = s.setting_id\n"
                + "WHERE r.requirement_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, ID);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new RequirementInfor(
                            rs.getInt("requirement_id"),
                            rs.getString("requirement_name"),
                            rs.getString("requirement_description"),
                            rs.getString("full_name"),
                            rs.getTimestamp("start_in"),
                            rs.getTimestamp("deadline"),
                            rs.getString("subject_setting_name"),
                            rs.getInt("status")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<RequirementInfor> getAllRequirements() {
        List<RequirementInfor> list = new ArrayList<>();
        String sql = "SELECT r.requirement_id, r.requirement_name, r.requirement_description, "
                + "u.full_name, m.start_in, m.deadline, s.name AS subject_setting_name, r.status "
                + "FROM requirement r "
                + "JOIN user u ON r.owner_id = u.user_id "
                + "JOIN milestone m ON r.milestone_id = m.milestone_id "
                + "JOIN team t ON r.team_id = t.team_id "
                + "JOIN subject_setting s ON m.assignment_id = s.setting_id";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                RequirementInfor req = new RequirementInfor(
                        rs.getInt("requirement_id"),
                        rs.getString("requirement_name"),
                        rs.getString("requirement_description"),
                        rs.getString("full_name"),
                        rs.getTimestamp("start_in"),
                        rs.getTimestamp("deadline"),
                        rs.getString("subject_setting_name"),
                        rs.getInt("status")
                );
                list.add(req);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<TeamStudentInfo> getTeamStudentInfo(int teamId) {
        List<TeamStudentInfo> list = new ArrayList<>();
        String sql = "SELECT t.team_id, t.team_name, c.class_id, c.student_id, u.full_name "
                + "FROM team t "
                + "JOIN class_student c ON t.team_id = c.team_id "
                + "JOIN user u ON u.user_id = c.student_id "
                + "WHERE t.team_id = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, teamId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                TeamStudentInfo info = new TeamStudentInfo(
                        rs.getInt("team_id"),
                        rs.getString("team_name"),
                        rs.getInt("class_id"),
                        rs.getInt("student_id"),
                        rs.getString("full_name")
                );
                list.add(info);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<TeamStudentInfo> getClassMembers(int classID) {
        List<TeamStudentInfo> list = new ArrayList<>();
        String sql = "SELECT t.team_id, t.team_name, c.class_id, c.student_id, u.full_name \n"
                + "FROM team t \n"
                + "JOIN class_student c ON t.team_id = c.team_id \n"
                + "JOIN user u ON u.user_id = c.student_id \n"
                + "WHERE c.class_id = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, classID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                TeamStudentInfo info = new TeamStudentInfo(
                        rs.getInt("team_id"),
                        rs.getString("team_name"),
                        rs.getInt("class_id"),
                        rs.getInt("student_id"),
                        rs.getString("full_name")
                );
                list.add(info);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<RequirementInfor> getRequirementByTeamAndMember(int teamId, int memberId) {
        List<RequirementInfor> list = new ArrayList<>();
        String sql = "SELECT r.requirement_id, r.requirement_name, r.requirement_description, "
                + "u.full_name, m.start_in, m.deadline, s.name AS subject_setting_name, r.status "
                + "FROM requirement r "
                + "JOIN user u ON r.owner_id = u.user_id "
                + "JOIN milestone m ON r.milestone_id = m.milestone_id "
                + "JOIN team t ON t.team_id = r.team_id "
                + "JOIN subject_setting s ON m.assignment_id = s.setting_id "
                + "WHERE r.team_id = ? AND r.owner_id = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, teamId);
            ps.setInt(2, memberId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                RequirementInfor req = new RequirementInfor(
                        rs.getInt("requirement_id"),
                        rs.getString("requirement_name"),
                        rs.getString("requirement_description"),
                        rs.getString("full_name"),
                        rs.getTimestamp("start_in"),
                        rs.getTimestamp("deadline"),
                        rs.getString("subject_setting_name"),
                        rs.getInt("status")
                );
                list.add(req);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<RequirementInfor> getAllRequirementByTeamSortDeadline(int teamId, String sortByDeadline) {
        List<RequirementInfor> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                " SELECT r.requirement_id, r.requirement_name, r.requirement_description, \n"
                + " u.full_name, m.start_in, m.deadline, s.name AS subject_setting_name, r.status, t.team_name\n"
                + "FROM requirement r\n"
                + "JOIN user u ON r.owner_id = u.user_id\n"
                + "JOIN milestone m ON r.milestone_id = m.milestone_id\n"
                + "JOIN team t ON t.team_id = r.team_id \n"
                + "JOIN subject_setting s ON m.assignment_id = s.setting_id\n"
                + "join class cc on cc.class_id = t.class_id\n"
                + "WHERE  cc.class_id = ?	"
        );
        if ("newest".equals(sortByDeadline)) {
            sql.append(" ORDER BY m.start_in DESC");
        } else if ("oldest".equals(sortByDeadline)) {
            sql.append(" ORDER BY m.start_in ASC");
        }

        try {
            PreparedStatement ps = connection.prepareStatement(sql.toString());
            ps.setInt(1, teamId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                RequirementInfor req = new RequirementInfor(
                        rs.getInt("requirement_id"),
                        rs.getString("requirement_name"),
                        rs.getString("requirement_description"),
                        rs.getString("full_name"),
                        rs.getTimestamp("start_in"),
                        rs.getTimestamp("deadline"),
                        rs.getString("subject_setting_name"),
                        rs.getInt("status"),
                        rs.getString("team_name")
                );
                list.add(req);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<RequirementInfor> getRequirementByStatus(int classid, Integer status) {
        List<RequirementInfor> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                " SELECT r.requirement_id, r.requirement_name, r.requirement_description, \n"
                + " u.full_name, m.start_in, m.deadline, s.name AS subject_setting_name, r.status, t.team_name\n"
                + "FROM requirement r\n"
                + "JOIN user u ON r.owner_id = u.user_id\n"
                + "JOIN milestone m ON r.milestone_id = m.milestone_id\n"
                + "JOIN team t ON t.team_id = r.team_id \n"
                + "JOIN subject_setting s ON m.assignment_id = s.setting_id\n"
                + "join class cc on cc.class_id = t.class_id\n"
                + "WHERE  cc.class_id = ?	"
        );
        if (status != null) {
            sql.append(" AND r.status = ?");
        }
        try {
            PreparedStatement ps = connection.prepareStatement(sql.toString());
            ps.setInt(1, classid);
            if (status != null) {
                ps.setInt(2, status);
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                RequirementInfor req = new RequirementInfor(
                        rs.getInt("requirement_id"),
                        rs.getString("requirement_name"),
                        rs.getString("requirement_description"),
                        rs.getString("full_name"),
                        rs.getTimestamp("start_in"),
                        rs.getTimestamp("deadline"),
                        rs.getString("subject_setting_name"),
                        rs.getInt("status"),
                        rs.getString("team_name")
                );
                list.add(req);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<RequirementInfor> searchRequirement(int ClassId, String keyword) {
        List<RequirementInfor> list = new ArrayList<>();
        String sql = "SELECT r.requirement_id, r.requirement_name, r.requirement_description, \n"
                + " u.full_name, m.start_in, m.deadline, s.name AS subject_setting_name, r.status, t.team_name\n"
                + "FROM requirement r\n"
                + "JOIN user u ON r.owner_id = u.user_id\n"
                + "JOIN milestone m ON r.milestone_id = m.milestone_id\n"
                + "JOIN team t ON t.team_id = r.team_id \n"
                + "JOIN subject_setting s ON m.assignment_id = s.setting_id\n"
                + "join class cc on cc.class_id = t.class_id\n"
                + "WHERE  cc.class_id = ? ";
        // Search theo tên requirement hoặc tên member
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql += "AND (r.requirement_name LIKE ? OR u.full_name LIKE ?)";
        }
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, ClassId);
            if (keyword != null && !keyword.trim().isEmpty()) {
                String searchPattern = "%" + keyword.trim() + "%";
                ps.setString(2, searchPattern);
                ps.setString(3, searchPattern);
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                RequirementInfor req = new RequirementInfor(
                        rs.getInt("requirement_id"),
                        rs.getString("requirement_name"),
                        rs.getString("requirement_description"),
                        rs.getString("full_name"),
                        rs.getTimestamp("start_in"),
                        rs.getTimestamp("deadline"),
                        rs.getString("subject_setting_name"),
                        rs.getInt("status"),
                        rs.getString("team_name")
                );
                list.add(req);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean updateRequirementMilestone(int requirementId, int milestoneId) {
        String sql = "UPDATE requirement SET milestone_id = ? WHERE requirement_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, milestoneId);
            ps.setInt(2, requirementId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateRequirementOwner(int requirementId, int ownerId) {
        String sql = "UPDATE requirement SET owner_id = ? WHERE requirement_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, ownerId);
            ps.setInt(2, requirementId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateRequirementStatus(int requirementId, int status) {
        String sql = "UPDATE requirement SET status = ? WHERE requirement_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, status);
            ps.setInt(2, requirementId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<User> getTeamMembers(int teamId) {
        List<User> list = new ArrayList<>();
        String sql = "SELECT u.user_id, u.full_name "
                + "FROM class_student cs "
                + "JOIN user u ON cs.student_id = u.user_id "
                + "WHERE cs.team_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, teamId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setFullName(rs.getString("full_name"));
                list.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Requirement getRequirementById2(int requirementId) {
        String sql = "select * from requirement r\n"
                + "where r.requirement_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, requirementId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Requirement req = new Requirement();
                req.setRequirementId(rs.getInt("requirement_id"));
                req.setName(rs.getString("requirement_name"));
                req.setDescription(rs.getString("requirement_description"));
                req.setMilestoneid(rs.getInt("milestone_id"));
                req.setOwnerid(rs.getInt("owner_id"));
                req.setTeamid(rs.getInt("team_id"));
                req.setStatus(rs.getInt("status"));
                return req;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addRequirement(Requirement req) {
        String sql = "INSERT INTO requirement "
                + "(requirement_name, requirement_description, milestone_id, owner_id, team_id, status) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, req.getName());
            ps.setString(2, req.getDescription());
            ps.setInt(3, req.getMilestoneid());
            ps.setInt(4, req.getOwnerid());
            ps.setInt(5, req.getTeamid());
            ps.setInt(6, req.getStatus()); // thường là 0 (Doing) mặc định
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Milestone> getMilestonesByClassId(int classId) {
        List<Milestone> list = new ArrayList<>();
        String sql = "SELECT m.milestone_id, m.class_id, "
                + "ss.name AS milestone_name "
                + "FROM milestone m "
                + "JOIN subject_setting ss ON m.assignment_id = ss.setting_id "
                + "WHERE m.class_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, classId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Milestone ms = new Milestone();
                ms.setMilestoneId(rs.getInt("milestone_id"));
                ms.setMilestoneName(rs.getString("milestone_name"));
                list.add(ms);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean deleteRequirement(int requirementId) {
        String sql = "DELETE FROM requirement WHERE requirement_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, requirementId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteIssue(int requirementId) {
        String sql = "DELETE FROM issue WHERE requirement_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, requirementId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateRequirement(int requirementId, String name, String description) {
        String sql = "UPDATE requirement r SET r.requirement_name=?, \n"
                + "r.requirement_description=?\n"
                + "WHERE r.requirement_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, description);
            ps.setInt(3, requirementId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Team> getAllTeamsBYClass(int classid) {
        List<Team> list = new ArrayList<>();
        String sql = "SELECT team_id, team_name \n"
                + "FROM team t\n"
                + "join class c on t.class_id = c.class_id\n"
                + "where c.class_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
             ps.setInt(1, classid);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Team t = new Team();
                t.setTeamId(rs.getInt("team_id"));
                t.setTeamName(rs.getString("team_name"));
                list.add(t);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<RequirementInfor2> getDoneRequirementsByOwner(int ownerId) {
        List<RequirementInfor2> list = new ArrayList<>();
        String sql = "SELECT r.requirement_id, r.requirement_name, r.requirement_description, " +
            "u.full_name, s.name AS subject_setting_name, r.status, t.team_name " +
            "FROM requirement r " +
            "JOIN user u ON r.owner_id = u.user_id " +
            "JOIN milestone m ON r.milestone_id = m.milestone_id " +
            "JOIN team t ON t.team_id = r.team_id " +
            "JOIN subject_setting s ON m.assignment_id = s.setting_id " +
            "WHERE r.status = 1 AND r.owner_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, ownerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                RequirementInfor2 req = new RequirementInfor2(
                    rs.getInt("requirement_id"),
                    rs.getString("requirement_name"),
                    rs.getString("requirement_description"),
                    rs.getString("full_name"),
                    rs.getString("subject_setting_name"),
                    rs.getInt("status"),
                    rs.getString("team_name")
                );
                list.add(req);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<RequirementInfor2> getDoneRequirementsByOwnerAndMilestone(int ownerId, Integer milestoneId) {
        List<RequirementInfor2> list = new ArrayList<>();
        String sql = "SELECT r.requirement_id, r.requirement_name, r.requirement_description, " +
            "u.full_name, s.name AS subject_setting_name, r.status, t.team_name " +
            "FROM requirement r " +
            "JOIN user u ON r.owner_id = u.user_id " +
            "JOIN milestone m ON r.milestone_id = m.milestone_id " +
            "JOIN team t ON t.team_id = r.team_id " +
            "JOIN subject_setting s ON m.assignment_id = s.setting_id " +
            "WHERE r.status = 1 AND r.owner_id = ?";
        if (milestoneId != null) {
            sql += " AND r.milestone_id = ?";
        }
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, ownerId);
            if (milestoneId != null) {
                ps.setInt(2, milestoneId);
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                RequirementInfor2 req = new RequirementInfor2(
                    rs.getInt("requirement_id"),
                    rs.getString("requirement_name"),
                    rs.getString("requirement_description"),
                    rs.getString("full_name"),
                    rs.getString("subject_setting_name"),
                    rs.getInt("status"),
                    rs.getString("team_name")
                );
                list.add(req);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
