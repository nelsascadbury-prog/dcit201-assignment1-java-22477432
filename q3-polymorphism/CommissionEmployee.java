// Name: Nelsa Cadbury
// Student ID: 22477432
// Question 3

public class CommissionEmployee extends Employee {
    private double sales;
    private double rate;

    public CommissionEmployee(String name, String staffId, double baseSalary, double sales, double rate) {
        super(name, staffId, baseSalary);
        this.sales = sales;
        this.rate = rate;
    }

    public double getSales() { return sales; }

    @Override
    public double calculatePay() {
        return super.calculatePay() + sales * rate;
    }

    @Override
    public String getRole() { return "Commission"; }
}
