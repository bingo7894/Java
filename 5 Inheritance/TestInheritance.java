public class TestInheritance {
    public static void main(String[] args) {
        Employee employee = new Employee();
        System.out.println(employee.getDetails());

        Manager manager = new Manager();
        System.out.println(manager.getDetails());
    }
}
