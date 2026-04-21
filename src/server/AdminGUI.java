package server;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.Socket;

public class AdminGUI extends JFrame implements ActionListener {

    JTextField rollField, roomField;
    JTextArea area;
    JButton allocateBtn, requestBtn, roomsBtn;

    public AdminGUI() {
        setTitle("Admin Panel");
        setSize(450, 450);
        setLocationRelativeTo(null);

        setLayout(new FlowLayout());

        add(new JLabel("Roll No:"));
        rollField = new JTextField(10);
        add(rollField);

        add(new JLabel("Room No:"));
        roomField = new JTextField(10);
        add(roomField);

        allocateBtn = new JButton("Allocate Room");
        requestBtn = new JButton("View Requests");
        roomsBtn = new JButton("View Rooms");

        add(allocateBtn);
        add(requestBtn);
        add(roomsBtn);

        area = new JTextArea(15, 35);
        area.setEditable(false);
        add(new JScrollPane(area));

        allocateBtn.addActionListener(this);
        requestBtn.addActionListener(this);
        roomsBtn.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try (Socket socket = new Socket("localhost", 5000);
             BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter pw = new PrintWriter(socket.getOutputStream(), true)) {

            String response = "";

            if (e.getSource() == allocateBtn) {

                pw.println("ALLOCATE|" + rollField.getText() + "|" + roomField.getText());
                response = br.readLine();

                area.setText("Allocation:\n" + response);
            }

            else if (e.getSource() == requestBtn) {

                pw.println("VIEW_REQUESTS");
                response = br.readLine();

                response = response.replace("@", "\n");
                area.setText("Pending Requests:\n" + response);
            }

            else if (e.getSource() == roomsBtn) {

                pw.println("VIEW_ROOMS");
                response = br.readLine();

                response = response.replace("@", "\n");
                area.setText("Available Rooms:\n" + response);
            }

        } catch (Exception ex) {
            area.setText("Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new AdminGUI();
    }
}