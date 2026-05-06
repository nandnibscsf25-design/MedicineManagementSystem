import javax.swing.*;
import java.sql.*;

public class DeleteMedicine extends JFrame {

    public DeleteMedicine() {

        try {
            int id = Integer.parseInt(
                    JOptionPane.showInputDialog("Enter ID"));

            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM medicines WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                JOptionPane.showMessageDialog(this, "Deleted ✅");
            else
                JOptionPane.showMessageDialog(this, "Not Found");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}