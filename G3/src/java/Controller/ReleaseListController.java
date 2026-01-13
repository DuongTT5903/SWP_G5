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
import jakarta.servlet.http.HttpSession;
import java.util.List;
import model.RequirementInfor;
import model.RequirementInfor2;
import model.TeamStudentInfo;
import model.User;

/**
 *
 * @author LAPTOP
 */
@WebServlet(name="ReleaseListController", urlPatterns={"/ReleaseListController"})
public class ReleaseListController extends HttpServlet {
   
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
            out.println("<title>Servlet ReleaseListController</title>");  
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ReleaseListController at " + request.getContextPath () + "</h1>");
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
        RequirementDAO r = new RequirementDAO();
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        String milestoneIdStr = request.getParameter("milestoneId");
        Integer milestoneId = (milestoneIdStr != null && !milestoneIdStr.isEmpty()) ? Integer.parseInt(milestoneIdStr) : null;
        List<RequirementInfor2> list = r.getDoneRequirementsByOwnerAndMilestone(user.getUserId(), milestoneId);
        request.setAttribute("listR", list);
        request.setAttribute("selectedMilestoneId", milestoneId);
        request.getRequestDispatcher("submitRequirement.jsp").forward(request, response);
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
        switch (action) {
            case "search" -> {
                searchRequirement(request, response);
            }
            case "filter" -> {
                filterMember(request, response);
            }
        }
    }
    protected void filterMember(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int teamId = Integer.parseInt(request.getParameter("teamId"));
        String memberId = request.getParameter("memberId");
        RequirementDAO dao = new RequirementDAO();

        List<RequirementInfor> list;
        if (memberId != null && !memberId.isEmpty()) {
            list = dao.getRequirementByTeamAndMember(teamId, Integer.parseInt(memberId));
        } else {
            list = dao.getAllRequirementByTeam(teamId);
        }
        List<TeamStudentInfo> listT = dao.getTeamStudentInfo(teamId);
        request.setAttribute("listR", list);
        request.setAttribute("listT", listT);
        request.setAttribute("selectedMemberId", memberId);
        request.setAttribute("teamId", teamId);
        request.getRequestDispatcher("submitRequirement.jsp").forward(request, response);
    }
    private void searchRequirement(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int teamId = Integer.parseInt(request.getParameter("teamId"));
        String keyword = request.getParameter("keyword"); // Có thể null hoặc rỗng

        RequirementDAO dao = new RequirementDAO();
        List<RequirementInfor> list = dao.searchRequirement(teamId, keyword);
        List<TeamStudentInfo> listT = dao.getTeamStudentInfo(teamId);

        request.setAttribute("listR", list);
        request.setAttribute("listT", listT);
        request.setAttribute("teamId", teamId);
        request.setAttribute("keyword", keyword); // Giữ lại keyword trên input
        request.getRequestDispatcher("submitRequirement.jsp").forward(request, response);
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
