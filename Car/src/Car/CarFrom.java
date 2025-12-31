package Car;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class CarFrom extends JFrame {

 
	// GUI components (JTextField and JButton)
    private JTextField txtColor = new JTextField(12);
    private JTextField txtReg = new JTextField(12);
    private JTextField txtBrand = new JTextField(12);
    private JTextField txtModel = new JTextField(12);
    private JTextField txtMileage = new JTextField(12);
    private JButton btnSave = new JButton("Save Car to database");

    public CarFrom() {
        // Set window properties
        setTitle("Car Information System");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2, 10, 10));

        // Add labels and textfields to the frame
        add(new JLabel(" Car Color: "));
        add(txtColor);
        add(new JLabel(" Registration number: "));
        add(txtReg);
        add(new JLabel(" Brand: "));
        add(txtBrand);
        add(new JLabel(" Model Year: "));
        add(txtModel);
        add(new JLabel(" Mileage: "));
        add(txtMileage);
        add(new JLabel("")); // Placeholder for grid alignment
        add(btnSave);

        // Action listener for the save button
        btnSave.addActionListener(e -> processForm());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void processForm() {
        // Capture data and handle validation exceptions
        try {
            String color = txtColor.getText();
            String brand = txtBrand.getText();
            int reg = Integer.parseInt(txtReg.getText());
            int year = Integer.parseInt(txtModel.getText());
            double miles = Double.parseDouble(txtMileage.getText());

            // Create a new Car object
            Car myCar = new Car(color, reg, brand, year, miles);

            // Save the object to the database
            saveToDatabase(myCar);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Input Error: ensure registration number, modelYear, and mileage are numeric.",
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

 // Method to save car data to MySQL database
    private void saveToDatabase(Car car) {
        String url = "jdbc:mysql://localhost:3306/carform_db";
        String user = "root";
        String password = "NewPass123!"; // Replace with your MySQL password

        String sql = "INSERT INTO cars (color, registrationNumber, brand, modelYear, mileage) VALUES (?,?,?,?,?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection con = DriverManager.getConnection(url, user, password);
                 PreparedStatement pstmt = con.prepareStatement(sql)) {

                pstmt.setString(1, car.getColor());
                pstmt.setInt(2, car.getRegistrationNumber());
                pstmt.setString(3, car.getBrand());
                pstmt.setInt(4, car.getModelYear());
                pstmt.setDouble(5, car.getMileage());

                int rowsInserted = pstmt.executeUpdate();
                if (rowsInserted > 0) {
                    JOptionPane.showMessageDialog(this, "Successfully saved to database!");
                    clearFields();
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
        }
    }

    // Method to clear input fields
    private void clearFields() {
        txtColor.setText("");
        txtReg.setText("");
        txtBrand.setText("");
        txtModel.setText("");
        txtMileage.setText("");
    }

    public static void main(String[] args) {
        // Run the GUI in the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new CarFrom());
    }
}