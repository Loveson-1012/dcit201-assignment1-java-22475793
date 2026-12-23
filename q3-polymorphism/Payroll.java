// Name: Okyere Priscilla Oduraa Akosua
// Student ID: 22475793
// Question: 3 - Polymorphism

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee employee : staff) {
            total += employee.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 10.0);
    }

    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee employee) {
        if (employee instanceof HourlyEmployee hourly) {
            return hourly.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        }
        if (employee instanceof CommissionEmployee commission) {
            return commission.getName() + " sold GHS " +
                    String.format("%.2f", commission.getSalesTotal()) + ".";
        }
        return employee.getName() + " is on a fixed amount.";
    }
}
