import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class App extends JFrame {
    private DefaultListModel<String> taskListModel;
    private JPanel taskPanel;
    private JTextField taskfield;
    private JButton addb, deleteb, doneb;

    public App(){
        setTitle("To-Do-List");
        setSize(420,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //Heading
        JLabel title=new JLabel("Simple To-Do List", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setOpaque(true);
        title.setBackground(Color.decode("#F4C2C2"));
        title.setForeground(Color.decode("#4B2E2E"));
        title.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        add(title, BorderLayout.NORTH);

        //ListModel
        taskPanel=new JPanel();
        taskPanel.setLayout(new BoxLayout(taskPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane=new JScrollPane(taskPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        add(scrollPane, BorderLayout.CENTER);

        //Input area
        JPanel inputPanel=new JPanel(new FlowLayout());
        taskfield=new JTextField(20);
        addb=new JButton();
        deleteb=new JButton();
        doneb=new JButton();

        addb.setText("Add Task");
        deleteb.setText("Remove");
        doneb.setText("Mark Done");

        addb.setBackground(new Color(46,204,113));
        deleteb.setBackground(new Color(231,76,60));
        doneb.setBackground(new Color(241,196,15));
        addb.setForeground(Color.WHITE);
        deleteb.setForeground(Color.WHITE);
        doneb.setForeground(Color.WHITE);

        addb.setFocusPainted(false);
        deleteb.setFocusPainted(false);
        doneb.setFocusPainted(false);

        inputPanel.add(taskfield);
        inputPanel.add(addb);
        inputPanel.add(deleteb);
        inputPanel.add(doneb);

        add(inputPanel, BorderLayout.SOUTH);

        //add button action
        addb.addActionListener(e->{
                String task = taskfield.getText().trim();
                if(!task.isEmpty()){
                    JCheckBox taskCheckBox=new JCheckBox(task);
                    taskCheckBox.setFont(new Font("Arial", Font.PLAIN, 16));
                    taskPanel.add(taskCheckBox);
                    taskPanel.revalidate();
                    taskfield.setText("");
                }else{
                    JOptionPane.showMessageDialog(null, "Enter a task first!");
                }
        });

        deleteb.addActionListener(e->{
                for(int i=taskPanel.getComponentCount()-1;i>=0;i--){
                    JCheckBox cb=(JCheckBox) taskPanel.getComponent(i);
                    if(cb.isSelected()){
                        taskPanel.remove(cb);
                    }
                }
                taskPanel.revalidate();
                taskPanel.repaint();
        });


        doneb.addActionListener(e->{
            for (Component comp: taskPanel.getComponents()){
                JCheckBox cb=(JCheckBox) comp;
                if(cb.isSelected()){
                    cb.setFont(new Font("Arial", Font.ITALIC+Font.BOLD,16));
                    cb.setForeground(Color.GRAY);
                }
            }
        });

        getContentPane().setBackground(Color.decode("#FFF8F0"));
        taskPanel.setBackground(Color.decode("#FFF8F0"));

        setVisible(true);

    }



    public static void main(String[] args) {
        new App();
    }
}