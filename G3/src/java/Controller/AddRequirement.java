/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package Controller;

import dal.RequirementDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import model.Milestone;
import model.Requirement;
import model.Team;

/**
 *
 * @author LAPTOP
 */
@WebServlet(name="AddRequirement", urlPatterns={"/AddRequirement"})
public class AddRequirement extends HttpServlet {
   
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
            out.println("<title>Servlet AddRequirement</title>");  
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet AddRequirement at " + request.getContextPath () + "</h1>");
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
        int classid = Integer.parseInt(request.getParameter("classid"));
        List<Team> teams = d.getAllTeamsBYClass(classid);
        request.setAttribute("teams", teams);
        // Nếu cần, truyền thêm milestones
         List<Milestone> milestones = d.getMilestonesByClassId(classid);
         request.setAttribute("classid",classid);
         request.setAttribute("milestones", milestones);
        request.getRequestDispatcher("AddRequirement.jsp").forward(request, response);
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
        String name = request.getParameter("requirementName");
        String description = request.getParameter("requirementDescription");
        String milestoneIdStr = request.getParameter("milestoneId");
//        String ownerIdStr = request.getParameter("ownerId");
        String teamIdStr = request.getParameter("teamId");

        // Validate dữ liệu đầu vào (cơ bản)
        if (name == null || name.trim().isEmpty() ||
            description == null || description.trim().isEmpty() ||
            milestoneIdStr == null || milestoneIdStr.trim().isEmpty() ||
            teamIdStr == null || teamIdStr.trim().isEmpty()) {
            response.sendRedirect("AddRequirement.jsp?msg=empty");
            return;
        }

        int milestoneId = Integer.parseInt(milestoneIdStr);
//        int ownerId = Integer.parseInt(ownerIdStr);
        int teamId = Integer.parseInt(teamIdStr);

        // Tạo Requirement mới
        Requirement req = new Requirement();
        req.setName(name);
        req.setDescription(description);
        req.setMilestoneid(milestoneId);
        req.setOwnerid(8);
        req.setTeamid(teamId);
        req.setStatus(0); // mặc định Doing

        RequirementDAO dao = new RequirementDAO();
        boolean success = dao.addRequirement(req);

        // Chuyển về RequirementList hoặc trang thông báo
        if (success) {
            response.sendRedirect("RequirementList?teamId=" + teamId + "&msg=success");
        } else {
            response.sendRedirect("AddRequirement.jsp?msg=fail");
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
