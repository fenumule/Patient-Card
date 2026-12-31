package app;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/card")
public class CardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("patientId") == null) {
            res.sendRedirect("register.html");
            return;
        }
        int id = (Integer) s.getAttribute("patientId");
        String sql = "SELECT p.name, a.specialist, a.visit_date, a.visit_time "
            + "FROM patients p JOIN appointments a ON a.patient_id = p.id WHERE p.id=?";
        try (Connection c = DBUtil.connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet r = ps.executeQuery();
            if (!r.next()) {
                res.sendError(404);
                return;
            }
            String name = r.getString(1).replace("&", "&amp;").replace("<", "&lt;");
            res.setContentType("text/html;charset=UTF-8");
            res.getWriter().println("<link rel='stylesheet' href='style.css'>"
                + "<div class='card'><h2>Card number: P" + (1000 + id) + "</h2>"
                + "<p>Name: " + name + "</p><p>Doctor: " + r.getString(2) + "</p>"
                + "<p>Date: " + r.getDate(3) + "</p><p>Time: " + r.getTime(4) + "</p></div>"
               + "<a href='logout'>Log out</a>");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}