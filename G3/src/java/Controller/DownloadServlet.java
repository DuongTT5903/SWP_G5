package Controller;

import dal.ReleaseDAO;
import model.Release;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name="DownloadServlet", urlPatterns={"/download"})
public class DownloadServlet extends HttpServlet {
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        try {
            // Get release ID from request
            int releaseId = Integer.parseInt(request.getParameter("releaseId"));
            
            // Get release from database
            ReleaseDAO releaseDAO = new ReleaseDAO();
            Release release = releaseDAO.getReleaseById(releaseId);
            
            if (release == null || release.getFilePath() == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Release not found or no file attached");
                return;
            }
            
            // Construct absolute file path
            String uploadPath = "D:\\PE CSD\\G3\\web\\uploads";
            String relativePath = release.getFilePath();
            
            // Remove "uploads/" prefix if present
            if (relativePath.startsWith("uploads/")) {
                relativePath = relativePath.substring(8);
            }
            
            File file = new File(uploadPath + File.separator + relativePath);
            
            if (!file.exists()) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "File not found on server");
                return;
            }
            
            // Set response headers for download
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment; filename=\"" + file.getName() + "\"");
            response.setContentLength((int) file.length());
            
            // Stream file to response
            try (FileInputStream fileIn = new FileInputStream(file);
                 OutputStream out = response.getOutputStream()) {
                
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = fileIn.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }
            }
            
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid release ID");
        } catch (Exception e) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error downloading file");
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        processRequest(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        processRequest(request, response);
    }
} 