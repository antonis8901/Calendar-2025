package ActionListeners;

import Objects.Date;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class AddButtonActionListener implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e){

        String[] months = {"JANUARY", "FEBRUARY", "MARCH", "APRIL", "MAY", "JUNE",
                "JULY", "AUGUST", "SEPTEMBER", "OCTOBER", "NOVEMBER", "DECEMBER"};

        String[] days = {
                "1", "2", "3", "4", "5", "6", "7", "8", "9", "10",
                "11", "12", "13", "14", "15", "16", "17", "18", "19", "20",
                "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"
        };

        String[] hours = {
                "1", "2", "3", "4", "5", "6", "7", "8", "9", "10",
                "11", "12", "13", "14", "15", "16", "17", "18", "19", "20",
                "21", "22", "23", "24"
        };



        String month = (String) JOptionPane.showInputDialog(
            null,
            "Select Month",
            "Month input",
            JOptionPane.QUESTION_MESSAGE,
            null,
            months,
            months[0]);

        String day = (String)JOptionPane.showInputDialog(
                null,
                "Select day of the month",
                "Day input",
                JOptionPane.QUESTION_MESSAGE,
                null,
                days,
                days[0]);

        String time = (String) JOptionPane.showInputDialog(
                null,
                "Select hour of the day",
                "Time input",
                JOptionPane.QUESTION_MESSAGE,
                null,
                hours,
                hours[0]);

        String notes = JOptionPane.showInputDialog(
                null,
                "Enter notes",
                "Notes input",
                JOptionPane.QUESTION_MESSAGE);

        addNote(month, day, time, notes);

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
