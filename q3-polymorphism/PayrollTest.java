// Name: ABDUL NUSURA YAKINI
// Student ID: 22492381
// Question 3: Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] employees = {
            new Employee("Abdul Yakini", "ST001", 3000.00),
            new HourlyEmployee("Amina Mensah", "ST002", 20.00, 180),
            new CommissionEmployee("Kwame Owusu", "ST003", 2000.00, 10000.00, 0.05),
            new Intern("Akosua Boateng", "ST004")
        };

        System.out.println("========== EMPLOYEE PAYROLL ==========");

        for (Employee employee : employees) {
            System.out.println(employee);
        }

        System.out.println("\n========== TOTAL PAYROLL ==========");
        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(employees));

        System.out.println("\n========== BONUS CALCULATIONS ==========");
        System.out.printf("10%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(employees[2]));

        System.out.printf("15%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(employees[2], 15));

        System.out.println("\n========== EMPLOYEE DESCRIPTIONS ==========");

        for (Employee employee : employees) {
            Payroll.describe(employee);
        }
    }
}