import javax.swing.*;
import java.sql.*;

public class UpdateMedicine extends JFrame {

    public UpdateMedicine() {

        try {
            int id = Integer.parseInt(
                    JOptionPane.showInputDialog("Enter ID"));

            String name = JOptionPane.showInputDialog("New Name");
            String company = JOptionPane.showInputDialog("New Company");
            double price = Double.parseDouble(
                    JOptionPane.showInputDialog("New Price"));
            int quantity = Integer.parseInt(
                    JOptionPane.showInputDialog("New Quantity"));

            Connection con = DBConnection.getConnection();

            String query = "UPDATE medicines SET name=?, company=?, price=?, quantity=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, company);
            ps.setDouble(3, price);
            ps.setInt(4, quantity);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                JOptionPane.showMessageDialog(this, "Updated ✅");
            else
                JOptionPane.showMessageDialog(this, "Not Found");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}