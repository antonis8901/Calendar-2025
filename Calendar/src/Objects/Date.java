package Objects;
import ActionListeners.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Date {
    private String month;
    private String day;
    private String time;
    private String notes;

    public Date() {};

    public Date(String month, String day, String time, String notes) {
        this.month = month;
        this.day = day;
        this.time = time;
        this.notes = notes;
    }

    public String getMonth() {
        return month;
    }

    public String getDay() {
        return day;
    }

    public String getTime() {
        return time;
    }

    public String getNotes() {
        return notes;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }


    public static List<Date> getResults(String month, String day) {
        List<Date> list = new ArrayList<>();
        try {
            String url = ""; // <- add database path here

            try (Connection c = DriverManager.getConnection(url);
                 PreparedStatement s = c.prepareStatement("SELECT time, notes FROM calendar WHERE month = ? AND day = ?;")) {
                s.setString(1, month);
                s.setString(2, day);

            try(ResultSet r = s.executeQuery()) {
            while (r.next()) {
                Date d = new Date(
                        month,
                        day,
                        r.getString("time"),
                        r.getString("notes")
                );
            list.add(d);}
            }
            }
        } catch (SQLException e) {
            System.out.println(e);
        } catch (Exception e) {
            System.out.println("Something went wrong");
        } finally {
            System.out.println("Closing connection");
        }
        return list;
    }

    public static void addNote(String month, String day,String time,String notes) {
        try {
            Date d = new Date(month, day, time, notes);
            String url = ""; // <- add database path here

            try (Connection c = DriverManager.getConnection(url);
                 PreparedStatement s = c.prepareStatement("INSERT INTO calendar (month, day, time, notes) VALUES (?, ?, ?, ?)")) {
                s.setString(1, d.getMonth());
                s.setString(2, d.getDay());
                s.setString(3, d.getTime());
                s.setString(4, d.getNotes());
                s.executeUpdate();
                c.commit();
            }
        } catch (SQLException e) {
            System.out.println(e);
        } catch (Exception e) {
            System.out.println("Something went wrong");
        } finally {
            System.out.println("Closing connection");
        }
    }
}
