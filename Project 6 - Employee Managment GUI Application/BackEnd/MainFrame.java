package BackEnd;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MainFrame {
    public ArrayList<Employee> el = new ArrayList<>();
    public ArrayList<Department> dl = new ArrayList<>();
    public FileHandler fh = new FileHandler();
    public DepartmentManager dm = new DepartmentManager(dl, fh);
    public EmployeeManager em = new EmployeeManager(el, fh, dm);

    MainFrame() {
                try {
                dm.load();
                em.load();
            } catch (Exception e) {
                e.printStackTrace();
            }
        JFrame mainF = new JFrame();
        CardLayout CardLay = new CardLayout();
        JPanel CardPanel = new JPanel(CardLay);

        DashboardPanel dp = new DashboardPanel(CardLay,CardPanel,mainF);
        DepartmentPanel depP = new DepartmentPanel(CardLay,CardPanel,dm);
        AddEmployeePanel addEmpPa = new AddEmployeePanel(CardLay,CardPanel,em,dm,fh);
        SearchUpdatePanel searchUp = new SearchUpdatePanel(CardLay, CardPanel,em,dm,fh);
        ViewEmployeesPanel ViewEmp = new ViewEmployeesPanel(CardLay, CardPanel,dm,em,fh);

        CardPanel.add(dp,"Dashboard");
        CardPanel.add(depP,"Manage Departments");
        CardPanel.add(addEmpPa,"Add Employee");
        CardPanel.add(searchUp,"Search / Update Employee");
        CardPanel.add(ViewEmp,"View All Employees");
        CardLay.show(CardPanel,"Dashboard");

        mainF.add(CardPanel);
        mainF.setTitle("Managment System");
        mainF.setSize(700,700);
        mainF.setResizable(false);
        mainF.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainF.setVisible(true);
    }

}
