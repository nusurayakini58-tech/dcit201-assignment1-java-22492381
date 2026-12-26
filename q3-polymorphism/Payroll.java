// Name: ABDUL NUSURA YAKINI
// Student ID: 22492381
// Question 3: Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] employees) {
        double total = 0.0;

        for (Employee employee : employees) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee employee) {
        return employee.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * (percent / 100.0);
    }

    public static void describe(Employee employee) {

        if (employee instanceof HourlyEmployee hourly) {
            System.out.println(employee.getName()
                    + " worked " + hourly.getHoursWorked() + " hours.");

        } else if (employee instanceof CommissionEmployee commission) {
            System.out.println(employee.getName()
                    + " made sales of GHS "
                    + String.format("%.2f", commission.getSalesTotal()) + ".");

        } else if (employee instanceof Intern) {
            System.out.println(employee.getName()
                    + " receives a fixed stipend of GHS 1200.00.");

        } else {
            System.out.println(employee.getName()
                    + " receives a fixed monthly salary of GHS "
                    + String.format("%.2f", employee.calculatePay()) + ".");
        }
    }
}