package jobs;

public class FakeEmployeeRepository implements Repository<String, Employee> {
    private Employee[] employees;
    private int count;
    private static final int MAX_EMPLOYEES = 100;

    public FakeEmployeeRepository() {
        this.employees = new Employee[MAX_EMPLOYEES];
        this.count = 0;
    }

    @Override
    public void save(Employee employee) {
        for (int i = 0; i < count; i++) {
            if (employees[i].getId().equals(employee.getId())) {
                employees[i] = employee;
                return;
            }
        }

        if (count < MAX_EMPLOYEES) {
            employees[count] = employee;
            count++;
        } else {
            System.out.println("Erro: Repositório está cheio. Não é possível adicionar mais funcionários.");
        }
    }

    @Override
    public Employee findById(String id) {
        for (int i = 0; i < count; i++) {
            if (employees[i].getId().equals(id)) {
                return employees[i];
            }
        }
        return null;
    }

    public int getCount() {
        return count;
    }
}