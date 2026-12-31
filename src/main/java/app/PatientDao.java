package app;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

class PatientDao {
    // Returns the new patient's id, or 0 if the day is full
    static int register(String name, int age, String phone, String specialist, LocalDate date)
            throws SQLException {
        try (Connection c = DBUtil.connect()) {
            c.setAutoCommit(false);

            Set<LocalTime> taken = new HashSet<>();
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT visit_time FROM appointments WHERE specialist=? AND visit_date=?")) {
                ps.setString(1, specialist);
                ps.setDate(2, Date.valueOf(date));
                ResultSet r = ps.executeQuery();
                while (r.next()) taken.add(r.getTime(1).toLocalTime());
            }

            LocalTime time = LocalTime.of(8, 30);
            while (taken.contains(time)) time = time.plusMinutes(30);
            if (!time.isBefore(LocalTime.of(16, 30))) return 0;

            int id;
            try (PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO patients(name, age, phone) VALUES (?,?,?)",
                    Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setString(3, phone);
                ps.executeUpdate();
                ResultSet k = ps.getGeneratedKeys();
                k.next();
                id = k.getInt(1);
            }

            try (PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO appointments(patient_id, specialist, visit_date, visit_time) VALUES (?,?,?,?)")) {
                ps.setInt(1, id);
                ps.setString(2, specialist);
                ps.setDate(3, Date.valueOf(date));
                ps.setTime(4, Time.valueOf(time));
                ps.executeUpdate();
            }
            c.commit();
            return id;
        }
    }
}