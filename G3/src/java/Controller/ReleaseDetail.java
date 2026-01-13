/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package Controller;

import dal.RequirementDAO;
import dal.ReleaseDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Date;
import java.util.List;
import model.Requirement;
import model.RequirementInfor;
import model.Release;
import model.User;
import dal.RequirementCommentDAO;
import model.RequirementComment;

/**
 *
 * @author LAPTOP
 */
@WebServlet(name="ReleaseDetail", urlPatterns={"/ReleaseDetail"})
@MultipartConfig
public class ReleaseDetail extends HttpServlet {
   
    /** 
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ReleaseDetail</title>");  
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ReleaseDetail at " + request.getContextPath () + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    } 

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /** 
     * Handles the HTTP <code>GET</code> method.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        RequirementDAO d = new RequirementDAO();
        ReleaseDAO releaseDAO = new ReleaseDAO();
        RequirementCommentDAO commentDAO = new RequirementCommentDAO();
        int ID = Integer.parseInt(request.getParameter("requirementId"));
        List<User> teamMembers = d.getTeamMembers(ID);
        Requirement re = d.getRequirementById2(ID);
        RequirementInfor r = d.getRequirementByID(ID);
        List<Release> releases = releaseDAO.getReleasesByRequirementId(ID);
        List<RequirementComment> requirementComments = commentDAO.getCommentsByRequirementId(ID);
        request.setAttribute("teamMembers", teamMembers);
        request.setAttribute("re", re);
        request.setAttribute("r", r);
        request.setAttribute("releases", releases);
        request.setAttribute("requirementComments", requirementComments);
        request.getRequestDispatcher("requirementSubmit2.jsp").forward(request, response);
    } 

    /** 
     * Handles the HTTP <code>POST</code> method.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("addRequirementComment".equals(action)) {
            handleAddRequirementComment(request, response);
            return;
        }
        switch (action) {
            case "uploadFile" -> {
                handleFileUpload(request, response);
            }
            case "addRelease" -> {
                handleAddRelease(request, response);
            }
            case "updateOwner" -> {
                updateOwner(request, response);
            }
            case "updateStatus" -> {
                updateStatus(request, response);
            }
        }
    }

    private void handleFileUpload(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int requirementId = Integer.parseInt(request.getParameter("requirementId"));
            Part filePart = request.getPart("fileUpload");
            
            if (filePart != null && filePart.getSize() > 0) {
                String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
                
                // Use helper class to save file
                String filePath = FileUploadHelper.saveFile(filePart, fileName, getServletContext());
                
                if (filePath == null) {
                    request.setAttribute("error", "Failed to save file to disk.");
                    response.sendRedirect("ReleaseDetail?requirementId=" + request.getParameter("requirementId"));
                    return;
                }
                
                // Create release record
                Release release = new Release();
                release.setReleaseName("File Upload - " + fileName);
                release.setReleaseDescription("File uploaded: " + fileName);
                release.setRequirementId(requirementId);
                release.setVersion("1.0");
                release.setReleaseDate(new Date(System.currentTimeMillis()));
                release.setStatus("uploaded");
                release.setCreatedBy(1); // Default user ID, should get from session
                release.setFilePath(filePath);
                
                ReleaseDAO releaseDAO = new ReleaseDAO();
                boolean success = releaseDAO.addRelease(release);
                
                if (success) {
                    request.setAttribute("message", "File uploaded successfully!");
                } else {
                    request.setAttribute("error", "Failed to save file information to database.");
                }
            } else {
                request.setAttribute("error", "No file selected or file is empty.");
            }
        } catch (Exception e) {
            request.setAttribute("error", "Error uploading file: " + e.getMessage());
        }
        
        // Redirect back to the same page
        response.sendRedirect("ReleaseDetail?requirementId=" + request.getParameter("requirementId"));
    }
    
    private void handleAddRelease(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int requirementId = Integer.parseInt(request.getParameter("requirementId"));
            String releaseName = request.getParameter("releaseName");
            String releaseDescription = request.getParameter("releaseDescription");
            String version = request.getParameter("version");
            
            Part filePart = request.getPart("releaseFile");
            String filePath = null;
            String errorMessage = null;
            
            if (filePart != null && filePart.getSize() > 0) {
                String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
                
                // Check file type
                if (fileName != null && !(fileName.toLowerCase().endsWith(".xls") || 
                    fileName.toLowerCase().endsWith(".xlsx") || 
                    fileName.toLowerCase().endsWith(".doc") || 
                    fileName.toLowerCase().endsWith(".docx"))) {
                    errorMessage = "Invalid file type! Only Excel (.xls, .xlsx) and Word (.doc, .docx) files are allowed.";
                } else {
                    // Use helper class to save file
                    filePath = FileUploadHelper.saveFile(filePart, fileName, getServletContext());
                    
                    if (filePath == null) {
                        errorMessage = "Failed to save file to local uploads folder. Please check file size and permissions.";
                    } else {
                        // Verify file was actually saved
                        String uploadPath = "D:\\PE CSD\\G3\\web\\uploads";
                        File savedFile = new File(uploadPath + File.separator + fileName);
                        if (!savedFile.exists() || savedFile.length() == 0) {
                            errorMessage = "File was not saved to local folder. Database record created but file is missing.";
                        }
                    }
                }
            }
            
            if (errorMessage != null) {
                request.setAttribute("error", errorMessage);
                response.sendRedirect("ReleaseDetail?requirementId=" + request.getParameter("requirementId"));
                return;
            }
            
            // Create release record
            Release release = new Release();
            release.setReleaseName(releaseName);
            release.setReleaseDescription(releaseDescription);
            release.setRequirementId(requirementId);
            release.setVersion(version);
            release.setReleaseDate(new Date(System.currentTimeMillis()));
            release.setStatus("planned");
            release.setCreatedBy(1); // Default user ID, should get from session
            release.setFilePath(filePath);
            
            ReleaseDAO releaseDAO = new ReleaseDAO();
            boolean success = releaseDAO.addRelease(release);
            
            if (success) {
                String message = "Release created successfully!";
                if (filePath != null) {
                    message += " File saved to: " + filePath;
                }
                request.setAttribute("message", message);
            } else {
                request.setAttribute("error", "Failed to create release in database.");
            }
        } catch (Exception e) {
            request.setAttribute("error", "Error creating release: " + e.getMessage());
        }
        
        // Redirect back to the same page
        response.sendRedirect("ReleaseDetail?requirementId=" + request.getParameter("requirementId"));
    }

    private void updateOwner(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int requirementId = Integer.parseInt(request.getParameter("requirementId"));
        int ownerId = Integer.parseInt(request.getParameter("ownerId"));

        RequirementDAO dao = new RequirementDAO();
        boolean success = dao.updateRequirementOwner(requirementId, ownerId);

        response.sendRedirect("RequirementDetail?requirementId=" + requirementId);
    }

    private void updateStatus(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int requirementId = Integer.parseInt(request.getParameter("requirementId"));
        int status = Integer.parseInt(request.getParameter("status")); // 0 hoặc 1

        RequirementDAO dao = new RequirementDAO();
        boolean success = dao.updateRequirementStatus(requirementId, status);

        response.sendRedirect("RequirementDetail?requirementId=" + requirementId);
    }

    private void handleAddRequirementComment(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        jakarta.servlet.http.HttpSession session = request.getSession(false);
        model.User user = (session != null) ? (model.User) session.getAttribute("user") : null;
        int requirementId = Integer.parseInt(request.getParameter("requirementId"));
        String commentText = request.getParameter("commentText");
        RequirementDAO d = new RequirementDAO();
        Requirement re = d.getRequirementById2(requirementId);
        if (user == null || user.getRoleId() != 2 || re.getStatus() != 1 || commentText == null || commentText.trim().isEmpty()) {
            response.sendRedirect("ReleaseDetail?requirementId=" + requirementId + "&msg=fail");
            return;
        }
        RequirementComment comment = new RequirementComment();
        comment.setRequirementId(requirementId);
        comment.setUserId(user.getUserId());
        comment.setCommentText(commentText);
        RequirementCommentDAO commentDAO = new RequirementCommentDAO();
        boolean success = commentDAO.addComment(comment);
        if (success) {
            response.sendRedirect("ReleaseDetail?requirementId=" + requirementId + "&msg=success");
        } else {
            response.sendRedirect("ReleaseDetail?requirementId=" + requirementId + "&msg=fail");
        }
    }
    /** 
     * Returns a short description of the servlet.
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
