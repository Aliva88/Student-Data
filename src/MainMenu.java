import java.awt.*;
import java.awt.event.*;
public class MainMenu extends Frame implements ActionListener {
    Button insert, update, delete, fetch;
    MainMenu() {
        setTitle("Student Database");
        setSize(500,300); 
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 50)); 
        Font f = new Font("Verdana", Font.BOLD, 14);
        insert = new Button("INSERT DATA");
        update = new Button("UPDATE DATA");
        delete = new Button("DELETE DATA");
        fetch = new Button("FETCH DATA");
        insert.setFont(f);
        update.setFont(f);
        delete.setFont(f);
        fetch.setFont(f);
        insert.setPreferredSize(new Dimension(150,40));
        update.setPreferredSize(new Dimension(150,40));
        delete.setPreferredSize(new Dimension(150,40));
        fetch.setPreferredSize(new Dimension(150,40));
        add(insert);
        add(update);
        add(delete);
        add(fetch);
        insert.addActionListener(this);
        update.addActionListener(this);
        delete.addActionListener(this);
        fetch.addActionListener(this);
        setLocationRelativeTo(null);
        setVisible(true);
        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                dispose();
            }
        });
    }
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==insert){
            setVisible(false);
            new InsertFrame(this);
        }
        if(e.getSource()==update){
            setVisible(false);
            new UpdateFrame(this);
        }
        if(e.getSource()==delete){
            setVisible(false);
            new DeleteFrame(this);
        }
        if(e.getSource()==fetch){
            new FetchFrame();
        }
    }
    public static void main(String[] args) {
        new MainMenu();
    }
}



