import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class FetchFrame extends Frame {
    TextArea area;
    FetchFrame() {
        setTitle("Fetch Data");
        setSize(500,350);   
        setLocationRelativeTo(null);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });
        area = new TextArea();
        area.setFont(new Font("Monospaced", Font.BOLD, 14)); 
        area.setEditable(false);   
        area.setFocusable(false); 
        add(area);
        setVisible(true);
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from student");
            boolean hasData = false;
            area.append(String.format("%-10s %-15s %-25s\n", "RollNo", "Name", "Address"));
            area.append("-------------------------------------------------------------\n");
            while(rs.next()){
                hasData = true;
                area.append(String.format("%-10d %-15s %-25s\n",
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3)
                ));
            }
            if(!hasData){
                area.setText("Data Not Available");
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}




