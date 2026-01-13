import java.util.ArrayList;

public class EmployeeService {

    private ArrayList<Employee> employeeList = new ArrayList<>();

    // Add employee
    public void addEmployee(Employee emp) {
        employeeList.add(emp);
        System.out.println("Employee added successfully.");
    }

    // View all employees
    public void viewEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\n----- Employee List -----");
        for (Employee emp : employeeList) {
            System.out.println(emp);
        }
    }

    // Search employee by ID
    public Employee searchEmployee(int id) {
        for (Employee emp : employeeList) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }

    // Delete employee
    public boolean deleteEmployee(int id) {
        Employee emp = searchEmployee(id);
        if (emp != null) {
            employeeList.remove(emp);
            return true;
        }
        return false;
    }
}
