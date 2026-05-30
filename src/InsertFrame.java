import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.JOptionPane;
public class InsertFrame extends Frame implements ActionListener {
    TextField roll, name;
    TextArea address;
    Button ok;
    MainMenu menu;
    InsertFrame(MainMenu m) {
        menu = m;
        setTitle("Insert Data");
        setSize(400,300);
        setLayout(new GridLayout(4,2,10,10));
        setLocationRelativeTo(null);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
                menu.setVisible(true);  
            }
        });
        Font f = new Font("Verdana", Font.BOLD, 14);
        Label l1 = new Label("Roll No:");
        Label l2 = new Label("Name:");
        Label l3 = new Label("Address:");
        l1.setFont(f);
        l2.setFont(f);
        l3.setFont(f);
        roll = new TextField();
        name = new TextField();
        address = new TextArea(3,20);
        roll.setFont(f);
        name.setFont(f);
        address.setFont(f);
        ok = new Button("OK");
        ok.setFont(f);
        ok.setPreferredSize(new Dimension(120,40));
        add(l1);
        add(roll);
        add(l2);
        add(name);
        add(l3);
        add(address);
        add(new Label());
        Panel p = new Panel(new FlowLayout(FlowLayout.CENTER));
        p.add(ok);
        add(p);
        ok.addActionListener(this);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        try {
            if(roll.getText().trim().isEmpty() || 
            name.getText().trim().isEmpty() || 
            address.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this, "Please insert data");
            return;
            }
            Connection con = DBConnection.getConnection();
            int rollNo = Integer.parseInt(roll.getText());
            PreparedStatement check = con.prepareStatement(
                "select * from student where roll_no=?"
            );
            check.setInt(1, rollNo);
            ResultSet rs = check.executeQuery();
            if(rs.next()){
                JOptionPane.showMessageDialog(this, "Cannot be inserted");
            } else {
                PreparedStatement ps = con.prepareStatement(
                    "insert into student values(?,?,?)"
                );
                ps.setInt(1, rollNo);
                ps.setString(2, name.getText());
                ps.setString(3, address.getText());
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Inserted Successfully");
                dispose();
                menu.setVisible(true);  
            }
            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}



