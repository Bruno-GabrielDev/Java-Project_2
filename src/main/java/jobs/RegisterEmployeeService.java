package jobs;

public class RegisterEmployeeService {
    private Repository<String, Employee> repository;

    public RegisterEmployeeService(Repository<String, Employee> repository) {
        this.repository = repository;
    }

    public void register(Employee employee) {
        if (repository.findById(employee.getId()) == null) {
            repository.save(employee);
            System.out.println("Employee registered successfully: " + employee.getName());
        } else {
            System.out.println("Employee already registered with ID: " + employee.getId());
        }
    }
}