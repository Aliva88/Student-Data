import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.JOptionPane;
public class DeleteFrame extends Frame implements ActionListener {
    TextField roll;
    Button ok;
    MainMenu menu;   
    DeleteFrame(MainMenu m) {
        menu = m;
        setTitle("Delete Data");
        setSize(350,200);
        setLayout(new GridLayout(2,2,10,10));
        setLocationRelativeTo(null);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
                menu.setVisible(true); 
            }
        });
        Font f = new Font("Verdana", Font.BOLD, 14);
        Label l1 = new Label("Roll No:");
        l1.setFont(f);
        roll = new TextField();
        roll.setFont(f);
        ok = new Button("OK");
        ok.setFont(f);
        ok.setPreferredSize(new Dimension(120,40));
        add(l1);
        add(roll);
        add(new Label());
        Panel p = new Panel(new FlowLayout(FlowLayout.CENTER));
        p.add(ok);
        add(p);
        ok.addActionListener(this);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        try {
            if(roll.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this, "Please insert data");
            return;
            }
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "delete from student where roll_no=?"
            );
            ps.setInt(1, Integer.parseInt(roll.getText()));
            int rows = ps.executeUpdate();
            if(rows > 0){
                JOptionPane.showMessageDialog(this, "Deleted Successfully");
                dispose();
                menu.setVisible(true);   
            } else {
                JOptionPane.showMessageDialog(this, "Data Not Found");
            }
            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}



