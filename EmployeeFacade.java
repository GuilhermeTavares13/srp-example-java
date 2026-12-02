public final class EmployeeFacade {
    private final EmployeeData employee;
    private final PayCalculator payCalculator = new PayCalculator();
    private final HourReporter hourReporter = new HourReporter();
    private final EmployeeSaver employeeSaver = new EmployeeSaver();

    public EmployeeFacade(String name, int hoursWorked, int hourlyRate) {
        this.employee = new EmployeeData(name, hoursWorked, hourlyRate);
    }

    public int calculatePay() {
        return payCalculator.calculatePay(employee);
    }

    public int reportHours() {
        return hourReporter.reportHours(employee);
    }

    public void save() {
        employeeSaver.saveEmployee(employee);
    }
}