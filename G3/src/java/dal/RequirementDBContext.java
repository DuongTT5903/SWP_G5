/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Requirement;
import model.User;


/**
 *
 * @author MayTinhThoXuan
 */
public class RequirementDBContext extends DBContext{
    public Requirement getRequimentById(int Rid){
        String sql= "SELECT * FROM requirement WHERE requirement_id = ?";
        try (
             PreparedStatement ps = connection.prepareStatement(sql)) {
             ps.setInt(1, Rid);
             ResultSet rs = ps.executeQuery();
             while(rs.next()){
            return new Requirement(rs.getInt("requirement_id"),
                            rs.getString("requirement_description"));
             }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
    }
    public List<User> getTeammatesByRequirement(int requirementId) {
        List<User> list = new ArrayList<>();
        String sql = """
            SELECT u.user_id, u.full_name FROM Requirement r
            JOIN Team t ON r.team_id = t.team_id
            JOIN Class_Student cs ON t.team_id = cs.team_id
            JOIN User u ON cs.student_id = u.user_id
            WHERE r.requirement_id = ?""";
        try (
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, requirementId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                User u = new User();
                u.setUserId(rs.getInt("user_id"));
                u.setFullName(rs.getString("full_name"));
                list.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
