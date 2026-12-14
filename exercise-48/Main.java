public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.setSalary(2500.00);
        System.out.printf("Employee salary = %.2f%n", employee.getSalary());

        employee.setSalary(-100.00);
        System.out.printf("Salary after invalid update = %.2f%n", employee.getSalary());
    }
}
