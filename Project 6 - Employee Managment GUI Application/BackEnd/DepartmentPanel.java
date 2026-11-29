
package BackEnd;

import java.awt.*;
import java.io.IOException;
import javax.swing.*;

public class DepartmentPanel extends JPanel {

    private Department selectedDepartment;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Image img = new ImageIcon(
            getClass().getResource("/BackEnd/BackG.png")
        ).getImage();

        g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
    }

    DepartmentPanel(CardLayout cl, JPanel CardPanel, DepartmentManager dm) {

        setLayout(null);
        JLabel title = new JLabel("Search / Update Department");
        title.setBounds(200, 30, 350, 40);
        add(title);
        JLabel searchLabel = new JLabel("Department ID:");
        searchLabel.setBounds(50, 100, 120, 30);
        add(searchLabel);
        JTextField searchID = new JTextField();
        searchID.setBounds(180, 100, 200, 30);
        add(searchID);
        JButton searchBtn = new JButton("Search");
        searchBtn.setBounds(400, 100, 100, 30);
        add(searchBtn);
        JLabel idLabel = new JLabel("Department ID:");
        idLabel.setBounds(50, 200, 150, 30);
        add(idLabel);
        JTextField id = new JTextField();
        id.setBounds(220, 200, 250, 30);
        id.setEditable(false);
        add(id);
        JLabel nameLabel = new JLabel("Department Name:");
        nameLabel.setBounds(50, 260, 150, 30);
        add(nameLabel);
        JTextField name = new JTextField();
        name.setBounds(220, 260, 250, 30);
        add(name);
        JButton updateBtn = new JButton("Update Department");
        updateBtn.setBounds(220, 330, 180, 35);
        updateBtn.setEnabled(false);
        add(updateBtn);
        JButton back = new JButton("Back <-");
        back.setBounds(20, 20, 100, 30);
        add(back);
        searchBtn.addActionListener(e -> {
            try {
                int departmentID = Integer.parseInt(searchID.getText());
                selectedDepartment = dm.findById(departmentID);
                if (selectedDepartment == null) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Department not found!",
                        "Search Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                    updateBtn.setEnabled(false);
                    return;
                }
                id.setText(String.valueOf(
                    selectedDepartment.getDepartmentID()
                ));
                name.setText(selectedDepartment.getName());
                updateBtn.setEnabled(true);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid department ID!",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
                );
                updateBtn.setEnabled(false);
            }
        });
        updateBtn.addActionListener(e -> {
            try {
                int departmentID = Integer.parseInt(id.getText());
                String newName = name.getText();
                dm.updateDepartment(departmentID, newName);
                JOptionPane.showMessageDialog(
                    this,
                    "Department updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );
                selectedDepartment = dm.findById(departmentID);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Update Error",
                    JOptionPane.ERROR_MESSAGE
                );
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Failed to save department changes!",
                    "File Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });
        back.addActionListener(e -> {
            cl.show(CardPanel, "Dashboard");
        });
    }
}
