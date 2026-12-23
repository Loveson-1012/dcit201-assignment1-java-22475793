// Name: Okyere Priscilla Oduraa Akosua
// Student ID: 22475793
// Question: 3 - Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "EMP-001", 3500.0),
            new HourlyEmployee("Kojo Badu", "EMP-002", 20.0, 170),
            new CommissionEmployee("Esi Doe", "EMP-003", 2500.0, 12000.0, 0.05),
            new Intern("Yaw Ofori", "EMP-004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("Total payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for Esi: GHS %.2f%n",
                Payroll.calculateBonus(staff[2]));
        System.out.printf("15%% bonus for Esi: GHS %.2f%n",
                Payroll.calculateBonus(staff[2], 15));

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
