import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.JOptionPane;
public class UpdateFrame extends Frame implements ActionListener {
    TextField roll, name;
    TextArea address;
    Button ok;
    MainMenu menu;  
    UpdateFrame(MainMenu m) {
        menu = m;
        setTitle("Update Data");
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
        Label l2 = new Label("New Name:");
        Label l3 = new Label("New Address:");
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
            PreparedStatement ps = con.prepareStatement(
                "update student set name=?, address=? where roll_no=?"
            );
            ps.setString(1, name.getText());
            ps.setString(2, address.getText());
            ps.setInt(3, Integer.parseInt(roll.getText()));
            int rows = ps.executeUpdate();
            if(rows > 0){
                JOptionPane.showMessageDialog(this, "Updated Successfully");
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


