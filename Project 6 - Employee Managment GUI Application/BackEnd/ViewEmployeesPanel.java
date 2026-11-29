
package BackEnd;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ViewEmployeesPanel extends JPanel {

    private DefaultTableModel model;
    private EmployeeManager em;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Image img = new ImageIcon(
            getClass().getResource("/BackEnd/BackG.png")
        ).getImage();

        g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
    }

    ViewEmployeesPanel(CardLayout cl, JPanel CardPanel,DepartmentManager dm, EmployeeManager em,FileHandler fh) {
        this.em = em;
        setLayout(null);
        JButton back = new JButton("BACK");
        back.setBounds(20, 20, 100, 30);
        JButton refresh = new JButton("REFRESH");
        refresh.setBounds(540, 20, 110, 30);

        String[] columns = {
            "ID", "Name", "Position", "Age",
            "Department", "Type",
            "Basic Salary / Hourly Rate",
            "Bonus / Hours Worked"
        };
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable EmpTable = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(EmpTable);
        scrollPane.setBounds(50, 100, 600, 450);
        refreshTable();
        refresh.addActionListener(e -> {
            refreshTable();
            JOptionPane.showMessageDialog(
                this,
                "Employee table refreshed!",
                "Refresh",
                JOptionPane.INFORMATION_MESSAGE
            );
        });
        back.addActionListener(e -> {
            cl.show(CardPanel, "Dashboard");
        });
        add(back);
        add(refresh);
        add(scrollPane);
    }
    private void refreshTable() {
        model.setRowCount(0);
        ArrayList<Employee> empsRow = em.getAllEmployees();
        for (Employee emp : empsRow) {
            Object salary;
            Object bonus;
            if (emp instanceof FullTimeEmployee) {
                FullTimeEmployee ft = (FullTimeEmployee) emp;
                salary = ft.getBasicSalary();
                bonus = ft.getBonus();
            } else {
                PartTimeEmployee pt = (PartTimeEmployee) emp;
                salary = pt.getHourlyRate();
                bonus = pt.getHoursWorked();
            }
            model.addRow(new Object[]{
                emp.getID(),
                emp.getFullName(),
                emp.getPosition(),
                emp.getAge(),
                emp.getDep().getName(),
                emp.getType(),
                salary,
                bonus
            });
        }
    }
}
