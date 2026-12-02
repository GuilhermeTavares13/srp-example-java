final class PayCalculator {
    int calculatePay(EmployeeData employee) {
        int regularHours = Math.min(employee.hoursWorked, 35);
        return regularHours * employee.hourlyRate;
    }
}