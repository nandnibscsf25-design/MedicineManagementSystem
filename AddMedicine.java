import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddMedicine extends JFrame {

    public AddMedicine() {
        setTitle("Add Medicine");
        setSize(300,350);
        setLayout(new GridLayout(6,2));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextField id = new JTextField();
        JTextField name = new JTextField();
        JTextField company = new JTextField();
        JTextField price = new JTextField();
        JTextField quantity = new JTextField();

        JButton addBtn = new JButton("Add");

        add(new JLabel("ID"));
        add(id);

        add(new JLabel("Name"));
        add(name);

        add(new JLabel("Company"));
        add(company);

        add(new JLabel("Price"));
        add(price);

        add(new JLabel("Quantity"));
        add(quantity);

        add(addBtn);

        addBtn.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();

                String query = "INSERT INTO medicines VALUES (?, ?, ?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(query);

                ps.setInt(1, Integer.parseInt(id.getText()));
                ps.setString(2, name.getText());
                ps.setString(3, company.getText());
                ps.setDouble(4, Double.parseDouble(price.getText()));
                ps.setInt(5, Integer.parseInt(quantity.getText()));

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Added Successfully ✅");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        setVisible(true);
    }
}