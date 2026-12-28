// Name: Nelsa Cadbury
// Student ID: 22477432
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "S001", 4000),
            new HourlyEmployee("Kofi Boateng", "S002", 20, 170),
            new CommissionEmployee("Esi Owusu", "S003", 2000, 10000, 0.05),
            new Intern("Yaw Asare", "S004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("Bonus (10%): GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("Bonus (15%): GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
