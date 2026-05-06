import javax.swing.*;
import java.sql.*;

public class SearchMedicine extends JFrame {

    public SearchMedicine() {

        try {
            int id = Integer.parseInt(
                    JOptionPane.showInputDialog("Enter ID"));

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM medicines WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String data = "ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("name") +
                        ", Company: " + rs.getString("company") +
                        ", Price: " + rs.getDouble("price") +
                        ", Quantity: " + rs.getInt("quantity");

                JOptionPane.showMessageDialog(this, data);
            } else {
                JOptionPane.showMessageDialog(this, "Not Found");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}