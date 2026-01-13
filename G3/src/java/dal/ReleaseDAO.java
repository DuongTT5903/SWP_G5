package dal;

import java.sql.*;
import java.util.*;
import model.Release;

public class ReleaseDAO extends DBContext {

    public List<Release> getReleasesByRequirementId(int requirementId) {
        List<Release> releases = new ArrayList<>();
        String sql = "SELECT * FROM `Release` WHERE requirement_id = ? ORDER BY created_at DESC";
        
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, requirementId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Release release = new Release(
                    rs.getInt("release_id"),
                    rs.getString("release_name"),
                    rs.getString("release_description"),
                    rs.getInt("requirement_id"),
                    rs.getString("version"),
                    rs.getDate("release_date"),
                    rs.getString("status"),
                    rs.getInt("created_by"),
                    rs.getString("file_path")
                );
                release.setCreatedAt(rs.getTimestamp("created_at"));
                releases.add(release);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return releases;
    }

    public boolean addRelease(Release release) {
        String sql = "INSERT INTO `Release` (release_name, release_description, requirement_id, version, release_date, status, created_by, file_path) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, release.getReleaseName());
            ps.setString(2, release.getReleaseDescription());
            ps.setInt(3, release.getRequirementId());
            ps.setString(4, release.getVersion());
            ps.setDate(5, release.getReleaseDate());
            ps.setString(6, release.getStatus());
            ps.setInt(7, release.getCreatedBy());
            ps.setString(8, release.getFilePath());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Release getReleaseById(int releaseId) {
        String sql = "SELECT * FROM `Release` WHERE release_id = ?";
        
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, releaseId);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                Release release = new Release(
                    rs.getInt("release_id"),
                    rs.getString("release_name"),
                    rs.getString("release_description"),
                    rs.getInt("requirement_id"),
                    rs.getString("version"),
                    rs.getDate("release_date"),
                    rs.getString("status"),
                    rs.getInt("created_by"),
                    rs.getString("file_path")
                );
                release.setCreatedAt(rs.getTimestamp("created_at"));
                return release;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateRelease(Release release) {
        String sql = "UPDATE `Release` SET release_name = ?, release_description = ?, version = ?, release_date = ?, status = ?, file_path = ? WHERE release_id = ?";
        
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, release.getReleaseName());
            ps.setString(2, release.getReleaseDescription());
            ps.setString(3, release.getVersion());
            ps.setDate(4, release.getReleaseDate());
            ps.setString(5, release.getStatus());
            ps.setString(6, release.getFilePath());
            ps.setInt(7, release.getReleaseId());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteRelease(int releaseId) {
        String sql = "DELETE FROM `Release` WHERE release_id = ?";
        
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, releaseId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
} 