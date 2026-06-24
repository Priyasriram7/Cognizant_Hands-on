
public class Main {

    public static void main(String[] args) {

        EmployeeManagement em
                = new EmployeeManagement(5);

        em.addEmployee(
                new Employee(101,
                        "Priya",
                        "Developer",
                        50000));

        em.addEmployee(
                new Employee(102,
                        "Arun",
                        "Manager",
                        70000));

        em.addEmployee(
                new Employee(103,
                        "Kiran",
                        "Tester",
                        45000));

        System.out.println("Employees:");

        em.displayEmployees();

        System.out.println("\nSearch Result:");

        System.out.println(
                em.searchEmployee(102));

        em.deleteEmployee(102);
        System.out.println("\nAfter Deletion:");

        em.displayEmployees();

    }

}
