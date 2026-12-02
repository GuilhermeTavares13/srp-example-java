final class HourReporter {
    int reportHours(EmployeeData employee) {
        return Math.min(employee.hoursWorked, 40);
    }
}