package app;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String name = req.getParameter("name");
        String age = req.getParameter("age");
        String phone = req.getParameter("phone");
        String specialist = req.getParameter("specialist");
        String day = req.getParameter("date");

        if (name == null || name.isBlank() || age == null || !age.matches("\\d{1,3}")
                || phone == null || !phone.matches("\\+?\\d{7,15}")
                || specialist == null || day == null || !day.matches("\\d{4}-\\d{2}-\\d{2}")
                || !List.of("General", "Skin", "ENT (ear, nose and throat)", "Eye", "Dentist")
                        .contains(specialist)) {
            res.sendError(400, "Please check the form");
            return;
        }
        LocalDate date = LocalDate.parse(day);
        if (!date.isAfter(LocalDate.now(ZoneId.of("Africa/Addis_Ababa")))) {
            res.sendError(400, "Choose a date from tomorrow onwards");
            return;
        }
        try {
            int id = PatientDao.register(name.trim(), Integer.parseInt(age), phone, specialist, date);
            if (id == 0) {
                res.sendError(409, "That day is full. Go back and choose another date");
                return;
            }
            req.getSession().setAttribute("patientId", id);
            res.sendRedirect("card");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}