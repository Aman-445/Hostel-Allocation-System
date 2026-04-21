package client;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.Socket;

public class ClientGUI extends JFrame implements ActionListener {

    JTextField rollField, nameField, deptField, yearField, genderField;
    JTextArea outputArea;

    JButton registerBtn, checkBtn;

    public ClientGUI() {
        setTitle("Student Panel");
        setSize(400, 400);
        setLocationRelativeTo(null);

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Roll No:"), gbc);
        gbc.gridx = 1;
        rollField = new JTextField(15);
        add(rollField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(15);
        add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Department:"), gbc);
        gbc.gridx = 1;
        deptField = new JTextField(15);
        add(deptField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        add(new JLabel("Year:"), gbc);
        gbc.gridx = 1;
        yearField = new JTextField(15);
        add(yearField, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        add(new JLabel("Gender:"), gbc);
        gbc.gridx = 1;
        genderField = new JTextField(15);
        add(genderField, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        registerBtn = new JButton("Register");
        add(registerBtn, gbc);

        gbc.gridx = 1;
        checkBtn = new JButton("Check Status");
        add(checkBtn, gbc);

        gbc.gridx = 0; gbc.gridy = 6;
        gbc.gridwidth = 2;

        outputArea = new JTextArea(6, 20);
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), gbc);

        registerBtn.addActionListener(this);
        checkBtn.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try (Socket socket = new Socket("localhost", 5000);
             BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter pw = new PrintWriter(socket.getOutputStream(), true)) {

            String response = "";

            if (e.getSource() == registerBtn) {

                String request = "REGISTER|" +
                        rollField.getText() + "|" +
                        nameField.getText() + "|" +
                        deptField.getText() + "|" +
                        yearField.getText() + "|" +
                        genderField.getText();

                pw.println(request);
                response = br.readLine();

                outputArea.setText("Register: " + response);
            }

            else if (e.getSource() == checkBtn) {

                pw.println("CHECK|" + rollField.getText());
                response = br.readLine();

                outputArea.setText("Status: " + response);
            }

        } catch (Exception ex) {
            outputArea.setText("Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new ClientGUI();
    }
}