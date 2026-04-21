package server;

import database.DBConnection;
import java.io.*;
import java.net.Socket;
import java.sql.*;

public class ClientHandler extends Thread {

    Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try {
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);

            String request = br.readLine();

            if (request == null || request.trim().isEmpty()) {
                pw.println("INVALID_REQUEST");
                return;
            }

            String[] parts = request.split("\\|");

            Connection con = DBConnection.getConnection();

            // ================= REGISTER =================
            if (parts[0].equals("REGISTER")) {

                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO students VALUES (?,?,?,?,?,?,?)");

                ps.setInt(1, Integer.parseInt(parts[1]));
                ps.setString(2, parts[2]);
                ps.setString(3, parts[3]);
                ps.setInt(4, Integer.parseInt(parts[4]));
                ps.setString(5, parts[5]);
                ps.setNull(6, Types.INTEGER);
                ps.setString(7, "Pending");

                ps.executeUpdate();
                pw.println("REGISTERED");
            }

            // ================= CHECK STATUS =================
            else if (parts[0].equals("CHECK")) {

                PreparedStatement ps = con.prepareStatement(
                        "SELECT status, room_no FROM students WHERE roll_no=?");

                ps.setInt(1, Integer.parseInt(parts[1]));
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    String room = rs.getString("room_no");
                    if (room == null) room = "Not Allocated";

                    pw.println(rs.getString("status") + "|" + room);
                } else {
                    pw.println("NOT_FOUND");
                }
            }

            // ================= VIEW ROOMS =================
            else if (parts[0].equals("VIEW_ROOMS")) {

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(
                        "SELECT room_no, available_beds FROM rooms");

                String result = "";

                while (rs.next()) {
                    result += "Room " + rs.getInt("room_no") +
                              " | Beds: " + rs.getInt("available_beds") + " @ ";
                }

                if (result.isEmpty()) result = "No rooms!";
                pw.println(result);
            }

            // ================= VIEW REQUESTS =================
            else if (parts[0].equals("VIEW_REQUESTS")) {

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(
                        "SELECT roll_no, name FROM students WHERE status='Pending'");

                String result = "";

                while (rs.next()) {
                    result += "Roll: " + rs.getInt("roll_no") +
                              " | Name: " + rs.getString("name") + " @ ";
                }

                if (result.isEmpty()) result = "No requests!";
                pw.println(result);
            }

            // ================= ALLOCATE =================
            else if (parts[0].equals("ALLOCATE")) {

                int roll = Integer.parseInt(parts[1]);
                int room = Integer.parseInt(parts[2]);

                PreparedStatement roomCheck = con.prepareStatement(
                        "SELECT available_beds FROM rooms WHERE room_no=?");

                roomCheck.setInt(1, room);
                ResultSet rs = roomCheck.executeQuery();

                if (!rs.next()) {
                    pw.println("INVALID_ROOM");
                } else if (rs.getInt("available_beds") <= 0) {
                    pw.println("ROOM_FULL");
                } else {

                    // Update student
                    PreparedStatement ps1 = con.prepareStatement(
                            "UPDATE students SET room_no=?, status='Allocated' WHERE roll_no=?");

                    ps1.setInt(1, room);
                    ps1.setInt(2, roll);
                    ps1.executeUpdate();

                    // Update room
                    PreparedStatement ps2 = con.prepareStatement(
                            "UPDATE rooms SET available_beds = available_beds - 1 WHERE room_no=?");

                    ps2.setInt(1, room);
                    ps2.executeUpdate();

                    pw.println("ALLOCATED");
                }
            }

            // ================= INVALID =================
            else {
                pw.println("INVALID_REQUEST");
            }

            con.close();
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}