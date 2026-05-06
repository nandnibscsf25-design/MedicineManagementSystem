import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("Medicine Management System");
        setSize(400, 400);
        setLayout(new GridLayout(6,1,10,10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton add = new JButton("Add Medicine");
        JButton search = new JButton("Search Medicine");
        JButton update = new JButton("Update Medicine");
        JButton delete = new JButton("Delete Medicine");
        JButton view = new JButton("View All");
        JButton exit = new JButton("Exit");

        add(add);
        add(search);
        add(update);
        add(delete);
        add(view);
        add(exit);

        add.addActionListener(e -> new AddMedicine());
        search.addActionListener(e -> new SearchMedicine());
        update.addActionListener(e -> new UpdateMedicine());
        delete.addActionListener(e -> new DeleteMedicine());

        view.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM medicines");

                String data = "";

                while (rs.next()) {
                    data += "ID: " + rs.getInt("id") +
                            ", Name: " + rs.getString("name") +
                            ", Company: " + rs.getString("company") +
                            ", Price: " + rs.getDouble("price") +
                            ", Quantity: " + rs.getInt("quantity") + "\n";
                }

                if (data.equals("")) data = "No Data Found";

                JOptionPane.showMessageDialog(this, data);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        exit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }
}