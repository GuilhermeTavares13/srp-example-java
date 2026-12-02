public class EmployeeDemo {
    public static void main(String[] args) {
        EmployeeFacade employee = new EmployeeFacade("Ana", 45, 25);

        System.out.println("Regular pay: " + employee.calculatePay());
        System.out.println("Reported regular hours: " + employee.reportHours());
        employee.save();
    }
}