package jobs;

public class FindEmployeeService {
    private Repository<String, Employee> repository;

    public FindEmployeeService(Repository<String, Employee> repository) {
        this.repository = repository;
    }

    public Employee findById(String id) {
        Employee employee = repository.findById(id);
        if (employee != null) {
            System.out.println("Employee found: " + employee.getName());
        } else {
            System.out.println("No employee found with ID: " + id);
        }
        return employee;
    }
}