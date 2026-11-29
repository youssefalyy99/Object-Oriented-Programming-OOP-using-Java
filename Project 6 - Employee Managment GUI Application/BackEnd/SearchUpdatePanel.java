
package BackEnd;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class SearchUpdatePanel extends JPanel {

    private Employee selectedEmployee;
    private JComboBox<String> department;
    private DepartmentManager dm;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Image img = new ImageIcon(
            getClass().getResource("/BackEnd/BackG.png")
        ).getImage();

        g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
    }

    SearchUpdatePanel(CardLayout cl, JPanel CardPanel,EmployeeManager em, DepartmentManager dm,FileHandler fh) {
        this.dm = dm;
        setLayout(null);
        JLabel title = new JLabel("Search / Update Employee");
        title.setBounds(200, 20, 300, 40);
        add(title);
        JLabel searchLabel = new JLabel("Employee ID:");
        searchLabel.setBounds(50, 80, 120, 30);
        add(searchLabel);
        JTextField searchID = new JTextField();
        searchID.setBounds(180, 80, 200, 30);
        add(searchID);
        JButton searchBtn = new JButton("Search");
        searchBtn.setBounds(400, 80, 100, 30);
        add(searchBtn);
        JLabel idLabel = new JLabel("ID:");
        idLabel.setBounds(50, 150, 150, 30);
        add(idLabel);
        JTextField id = new JTextField();
        id.setBounds(220, 150, 250, 30);
        add(id);
        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setBounds(50, 195, 150, 30);
        add(nameLabel);
        JTextField name = new JTextField();
        name.setBounds(220, 195, 250, 30);
        add(name);
        JLabel positionLabel = new JLabel("Position:");
        positionLabel.setBounds(50, 240, 150, 30);
        add(positionLabel);
        JTextField position = new JTextField();
        position.setBounds(220, 240, 250, 30);
        add(position);
        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setBounds(50, 285, 150, 30);
        add(ageLabel);
        JTextField age = new JTextField();
        age.setBounds(220, 285, 250, 30);
        add(age);
        JLabel departmentLabel = new JLabel("Department:");
        departmentLabel.setBounds(50, 330, 150, 30);
        add(departmentLabel);
        department = new JComboBox<>();
        department.setBounds(220, 330, 250, 30);
        add(department);
        refreshDepartments();
        JLabel typeLabel = new JLabel("Employee Type:");
        typeLabel.setBounds(50, 375, 150, 30);
        add(typeLabel);
        JComboBox<String> type = new JComboBox<>(
            new String[]{"Full Time", "Part Time"}
        );
        type.setBounds(220, 375, 250, 30);
        add(type);
        JLabel salaryLabel = new JLabel("Basic Salary / Hourly Rate:");
        salaryLabel.setBounds(50, 420, 170, 30);
        add(salaryLabel);
        JTextField salary = new JTextField();
        salary.setBounds(220, 420, 250, 30);
        add(salary);
        JLabel bonusLabel = new JLabel("Bonus / Hours Worked:");
        bonusLabel.setBounds(50, 465, 170, 30);
        add(bonusLabel);
        JTextField bonus = new JTextField();
        bonus.setBounds(220, 465, 250, 30);
        add(bonus);
        JButton updateBtn = new JButton("Update Employee");
        updateBtn.setBounds(220, 520, 180, 35);
        updateBtn.setEnabled(false);
        add(updateBtn);
        JButton back = new JButton("Back");
        back.setBounds(20, 20, 100, 30);
        add(back);
        searchBtn.addActionListener(e -> {
            try {
                int employeeID = Integer.parseInt(searchID.getText());
                selectedEmployee = em.findById(employeeID);
                if (selectedEmployee == null) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Employee not found!",
                        "Search Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                    updateBtn.setEnabled(false);
                    return;
                }
                id.setText(String.valueOf(selectedEmployee.getID()));
                name.setText(selectedEmployee.getFullName());
                position.setText(selectedEmployee.getPosition());
                age.setText(String.valueOf(selectedEmployee.getAge()));
                refreshDepartments();
                department.setSelectedItem(
                    selectedEmployee.getDep().getName()
                );
                type.setSelectedItem(selectedEmployee.getType());
                if (selectedEmployee instanceof FullTimeEmployee) {
                    FullTimeEmployee ft =
                        (FullTimeEmployee) selectedEmployee;
                    salary.setText(String.valueOf(ft.getBasicSalary()));
                    bonus.setText(String.valueOf(ft.getBonus()));
                } else if (selectedEmployee instanceof PartTimeEmployee) {
                    PartTimeEmployee pt =
                        (PartTimeEmployee) selectedEmployee;
                    salary.setText(String.valueOf(pt.getHourlyRate()));
                    bonus.setText(String.valueOf(pt.getHoursWorked()));
                }
                updateBtn.setEnabled(true);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid employee ID!",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });
        updateBtn.addActionListener(e -> {
            try {
                int newID = Integer.parseInt(id.getText());
                String newName = name.getText();
                String newPosition = position.getText();
                int newAge = Integer.parseInt(age.getText());
                if (department.getSelectedItem() == null || type.getSelectedItem() == null) {
                    throw new IllegalArgumentException("Please select a department and employee type.");
                }
                String selectedDepartment =
                    department.getSelectedItem().toString();
                String selectedType = type.getSelectedItem().toString();
                double value1 = Double.parseDouble(salary.getText());
                double value2 = Double.parseDouble(bonus.getText());
                Department dep = dm.findByName(selectedDepartment);
                Employee updatedEmployee;
                if (selectedType.equals("Full Time")) {
                    updatedEmployee = new FullTimeEmployee(
                        newID,
                        newName,
                        newAge,
                        newPosition,
                        dep,
                        value1,
                        value2
                    );
                } else {
                    updatedEmployee = new PartTimeEmployee(
                        newID,
                        newName,
                        newAge,
                        newPosition,
                        dep,
                        value1,
                        value2
                    );
                }
                em.updateEmployee(selectedEmployee, updatedEmployee);
                selectedEmployee = updatedEmployee;
                JOptionPane.showMessageDialog(
                    this,
                    "Employee updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numeric values!",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
                );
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
                    "Failed to save employee changes!",
                    "File Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });
        back.addActionListener(e -> {
            cl.show(CardPanel, "Dashboard");
        });
    }
    public void refreshDepartments() {
        department.removeAllItems();
        for (Department d : dm.getAllDepartments()) {
            department.addItem(d.getName());
        }
    }
}
