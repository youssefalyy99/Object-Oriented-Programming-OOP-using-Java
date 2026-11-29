package BackEnd;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AddEmployeePanel extends JPanel{
@Override
protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Image img = new ImageIcon(
        getClass().getResource("/BackEnd/BackG.png")
    ).getImage();
    g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
}

    AddEmployeePanel(CardLayout cl,JPanel CardPanel, EmployeeManager em, DepartmentManager dm,FileHandler fh){
        setLayout(null);
        JButton back = new JButton("BACK");
        JButton AddEmployeebtn = new JButton("Add Employee");
        AddEmployeebtn.setBounds(260, 550, 150, 25);
        back.setBounds(260, 600, 150, 25);
        back.setBackground(Color.RED);
        String[] empType = {"Full Time","Part Time"};
        

        List<Department> deps = dm.getAllDepartments();

            try {
                deps = fh.loadDepartments();
            } catch (IOException e) {
                e.printStackTrace();
            }
            String[] depNames = new String[deps.size()];
            for (int i = 0; i < deps.size(); i++) {
                depNames[i] = deps.get(i).getName();
            }


        JLabel idL = new JLabel("Employee ID:");
        JLabel FullNameL = new JLabel("Full Name:");
        JLabel PosistionL = new JLabel("Position:");
        JLabel AgeL = new JLabel("Age:");
        JLabel depL = new JLabel("Department:");
        JLabel typeL = new JLabel("Employee Type:");
        JLabel BasicSalaryhourlyRateL = new JLabel("Basic Salary / Hourly Rate:");
        JLabel BonushoursWorkedL = new JLabel("Bonus / Hours Worked:");

        JTextArea id = new JTextArea();
        JTextArea FullName = new JTextArea();
        JTextArea Position = new JTextArea();
        JTextArea Age = new JTextArea();
        JComboBox <String> dep = new JComboBox<>(depNames);
        JComboBox <String> type = new JComboBox<>(empType);
        JTextArea BasicSalaryhourlyRate = new JTextArea();
        JTextArea BonushoursWorked = new JTextArea();

        back.addActionListener(e->{
            cl.show(CardPanel,"Dashboard");
        });

AddEmployeebtn.addActionListener(e -> {

    String buff1 = id.getText();
    String buff2 = FullName.getText();
    String buff3 = Position.getText();
    String buff4 = Age.getText();
    String buff5 = dep.getSelectedItem().toString();
    String buff6 = type.getSelectedItem().toString();
    String buff7 = BasicSalaryhourlyRate.getText();
    String buff8 = BonushoursWorked.getText();

    try {
        if (buff6.equals("Full Time")) {
            em.addFullTimeEmployee(
                Integer.parseInt(buff1),
                buff2,
                Integer.parseInt(buff4),
                buff3,
                dm.findByName(buff5),
                Integer.parseInt(buff7),
                Integer.parseInt(buff8)
            );
        } else if (buff6.equals("Part Time")) {
            em.addPartTimeEmployee(
                Integer.parseInt(buff1),
                buff2,
                Integer.parseInt(buff4),
                buff3,
                dm.findByName(buff5),
                Integer.parseInt(buff7),
                Integer.parseInt(buff8)
            );
        }
        JOptionPane.showMessageDialog(
            null,
            "Employee added successfully!",
            "Success",
            JOptionPane.INFORMATION_MESSAGE
        );
        id.setText("");
        FullName.setText("");
        Position.setText("");
        Age.setText("");
        BasicSalaryhourlyRate.setText("");
        BonushoursWorked.setText("");
        dep.setSelectedIndex(0);
        type.setSelectedIndex(0);
    } catch (NumberFormatException e1) {
        JOptionPane.showMessageDialog(
            null,
            "Please enter valid numbers in the numeric fields!",
            "Input Error",
            JOptionPane.ERROR_MESSAGE
        );
    } catch (IOException e1) {
        JOptionPane.showMessageDialog(
            null,
            "Failed to save the employee!",
            "File Error",
            JOptionPane.ERROR_MESSAGE
        );
    } catch (IllegalArgumentException e1) {
        JOptionPane.showMessageDialog(
            null,
            e1.getMessage(),
            "Invalid Employee",
            JOptionPane.ERROR_MESSAGE
        );
    }
});

        idL.setBounds(100, 200, 150, 20);
        FullNameL.setBounds(100, 240, 150, 20);
        PosistionL.setBounds(100, 280, 150, 20);
        AgeL.setBounds(100, 320, 150, 20);
        depL.setBounds(100, 360, 150, 20);
        typeL.setBounds(100, 400, 150, 20);
        BasicSalaryhourlyRateL.setBounds(100, 440, 150, 20);
        BonushoursWorkedL.setBounds(100, 480, 150, 20);

        id.setBounds(260, 200, 150, 25);
        id.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        FullName.setBounds(260, 240, 150, 25);
        FullName.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        Position.setBounds(260, 280, 150, 25);
        Position.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        Age.setBounds(260, 320, 150, 25);
        Age.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        dep.setBounds(260, 360, 150, 25);
        dep.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        type.setBounds(260, 400, 150, 25);
        type.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        BasicSalaryhourlyRate.setBounds(260, 440, 150, 25);
        BasicSalaryhourlyRate.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        BonushoursWorked.setBounds(260, 480, 150, 25);
        BonushoursWorked.setBorder(BorderFactory.createLineBorder(Color.BLACK));


        add(back);
        add(id);
        add(FullName);
        add(Position);
        add(Age);
        add(dep);
        add(type);
        add(BasicSalaryhourlyRate);
        add(BonushoursWorked);add(idL);
        add(FullNameL);
        add(PosistionL);
        add(AgeL);
        add(depL);
        add(typeL);
        add(BasicSalaryhourlyRateL);
        add(BonushoursWorkedL);
        add(AddEmployeebtn);
    }

public static void main(String[] args) {
    MainFrame x = new MainFrame();
}
}


