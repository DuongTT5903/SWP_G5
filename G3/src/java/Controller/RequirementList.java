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
import model.TeamStudentInfo;
import model.User;

/**
 *
 * @author LAPTOP
 */
@WebServlet(name = "RequirementList", urlPatterns = {"/RequirementList"})
public class RequirementList extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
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
            out.println("<title>Servlet RequirmentList</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet RequirmentList at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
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
//        User user = (User) session.getAttribute("user");
//        int teamId = Integer.parseInt(request.getParameter("teamId"));
        List<RequirementInfor> list = r.getAllRequirementByClass(3); // Team ID cứng
        List<TeamStudentInfo> list1 = r.getTeamStudentInfo(1);
        request.setAttribute("listR", list);
        request.setAttribute("classid", 3);
        request.setAttribute("listT", list1);
        request.getRequestDispatcher("requirementList2.jsp").forward(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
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
            case "sortbytime" -> {
                sortByTime(request, response);
            }
            case "sortbystatus" -> {
                sortByStatus(request, response);
            }
            case "delete" -> {
                delete(request, response);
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
        request.getRequestDispatcher("requirementList2.jsp").forward(request, response);
    }

    private void sortByTime(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int classid = Integer.parseInt(request.getParameter("classid"));
        String sortByDeadline = request.getParameter("sortByDeadline"); // newest/oldest/null
        RequirementDAO dao = new RequirementDAO();

        List<RequirementInfor> list = dao.getAllRequirementByTeamSortDeadline(classid, sortByDeadline);
        List<TeamStudentInfo> listT = dao.getTeamStudentInfo(classid);

        request.setAttribute("listR", list);
        request.setAttribute("listT", listT);
        request.setAttribute("selectedSortByDeadline", sortByDeadline);
        request.setAttribute("classid", classid);
        request.getRequestDispatcher("requirementList2.jsp").forward(request, response);
    }

    private void sortByStatus(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int classid = Integer.parseInt(request.getParameter("classid"));
        String sortByStatus = request.getParameter("sortByStatus"); // "done", "doing", hoặc ""

        RequirementDAO dao = new RequirementDAO();
        List<RequirementInfor> list;

        // Map sang int để truyền cho DAO, hoặc truyền null nếu "All"
        Integer statusValue = null;
        if ("done".equalsIgnoreCase(sortByStatus)) {
            statusValue = 1;
        } else if ("doing".equalsIgnoreCase(sortByStatus)) {
            statusValue = 0;
        }
        list = dao.getRequirementByStatus(classid, statusValue);

        List<TeamStudentInfo> listT = dao.getTeamStudentInfo(classid);

        request.setAttribute("listR", list);
        request.setAttribute("listT", listT);
        request.setAttribute("classid", classid);
        request.setAttribute("selectedSortByStatus", sortByStatus); // truyền lại string "done"/"doing" hoặc ""
        request.getRequestDispatcher("requirementList2.jsp").forward(request, response);
    }

    private void searchRequirement(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int classid = Integer.parseInt(request.getParameter("classid"));
        String keyword = request.getParameter("keyword"); // Có thể null hoặc rỗng

        RequirementDAO dao = new RequirementDAO();
        List<RequirementInfor> list = dao.searchRequirement(classid, keyword);
        List<TeamStudentInfo> listT = dao.getTeamStudentInfo(classid);

        request.setAttribute("listR", list);
        request.setAttribute("listT", listT);
        request.setAttribute("classid", classid);
        request.setAttribute("keyword", keyword); // Giữ lại keyword trên input
        request.getRequestDispatcher("requirementList2.jsp").forward(request, response);
    }

    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int requirementId = Integer.parseInt(request.getParameter("requirementId"));
//        int teamId = Integer.parseInt(request.getParameter("teamId")); // để redirect về đúng list

        RequirementDAO dao = new RequirementDAO();
        dao.deleteRequirement(requirementId);

        // Xóa xong chuyển về list
        response.sendRedirect("RequirementList?classid=" + 3);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
