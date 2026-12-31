package app;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String user = req.getParameter("username").trim();
        String pass = req.getParameter("password").trim();
        boolean patient = user.matches("P\\d{4,9}");
        String sql = patient
            ? "SELECT 1 FROM patients WHERE id=? AND phone=?"
            : "SELECT 1 FROM users WHERE username=? AND password=?";
        try (Connection c = DBUtil.connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            if (patient) ps.setInt(1, Integer.parseInt(user.substring(1)) - 1000);
            else ps.setString(1, user);
            ps.setString(2, pass);
            if (!ps.executeQuery().next()) {
                res.sendError(401, "Wrong username or password");
                return;
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        HttpSession old = req.getSession(false);
        if (old != null) old.invalidate();
        HttpSession s = req.getSession();
        if (patient) {
            s.setAttribute("patientId", Integer.parseInt(user.substring(1)) - 1000);
            res.sendRedirect("card");
        } else {
            s.setAttribute("reception", true);
            res.sendRedirect("list");
        }
    }
}