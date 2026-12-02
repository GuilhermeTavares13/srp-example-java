public class Employee {
    private final String name;
    private final int hoursWorked;
    private final int hourlyRate;

    public Employee(String name, int hoursWorked, int hourlyRate) {
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public int calculatePay() {
        return regularHours() * hourlyRate;
    }

    public int reportHours() {
        return regularHours();
    }

    public void save() {
        System.out.println("Saving employee: " + name);
    }

    private int regularHours() {
        return Math.min(hoursWorked, 35);
    }

    public static void main(String[] args) {
        Employee employee = new Employee("Ana", 45, 25);

        System.out.println("Regular pay: " + employee.calculatePay());
        System.out.println("Reported regular hours: " + employee.reportHours());
        employee.save();
    }
}