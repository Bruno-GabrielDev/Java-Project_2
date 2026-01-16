package jobs;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Criar o repositório
        Repository<String, Employee> repository = new FakeEmployeeRepository();

        // Criar os serviços
        RegisterEmployeeService registerService = new RegisterEmployeeService(repository);
        FindEmployeeService findService = new FindEmployeeService(repository);

        // Criar alguns employees
        Employee emp1 = new Employee("E001", "João Silva", "Desenvolvedor", 5000.0, LocalDate.of(2020, 1, 15));
        Employee emp2 = new Employee("E002", "Maria Santos", "Gerente", 8000.0, LocalDate.of(2018, 5, 10));

        // Registrar employees
        registerService.register(emp1);
        registerService.register(emp2);

        // Tentar registrar um employee novamente
        registerService.register(emp1);

        // Buscar employees
        Employee foundEmp = findService.findById("E001");
        if (foundEmp != null) {
            System.out.println("Anos de serviço: " + foundEmp.getYearsOfService());
            System.out.println("Bônus calculado: " + foundEmp.calculateBonus());
        }

        // Buscar employee inexistente
        findService.findById("E003");

        // Acessar a contagem de funcionários (assumindo que podemos fazer cast)
        if (repository instanceof FakeEmployeeRepository) {
            FakeEmployeeRepository fakeRepo = (FakeEmployeeRepository) repository;
            System.out.println("Total de funcionários no repositório: " + fakeRepo.getCount());
        }
    }
}
