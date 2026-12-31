package app;

import java.io.IOException;
import java.io.PrintWriter;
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

@WebServlet("/list")
public class ListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("reception") == null) {
            res.sendRedirect("login.html");
            return;
        }
        String sql = "SELECT p.name, a.specialist, a.visit_date, a.visit_time FROM appointments a "
            + "JOIN patients p ON p.id = a.patient_id ORDER BY a.visit_date, a.visit_time";
        try (Connection c = DBUtil.connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ResultSet r = ps.executeQuery();
            res.setContentType("text/html;charset=UTF-8");
            PrintWriter out = res.getWriter();
            out.println("<link rel='stylesheet' href='style.css'><h1>Appointments</h1>");
            while (r.next()) {
                String name = r.getString(1).replace("&", "&amp;").replace("<", "&lt;");
                out.println("<p class='card'>" + r.getDate(3) + " " + r.getTime(4) + "<br>"
                    + name + " - " + r.getString(2) + "</p>");
            }
            out.println("<a href='logout'>Log out</a>");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}