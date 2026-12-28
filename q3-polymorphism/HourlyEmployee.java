// Name:Nelsa Cadbury
// Student ID: 22477432
// Question 3

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hours;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hours) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hours = hours;
    }

    public double getHours() { return hours; }

    @Override
    public double calculatePay() {
        if (hours <= 160) {
            return hours * hourlyRate;
        }
        return 160 * hourlyRate + (hours - 160) * hourlyRate * 1.5;
    }

    @Override
    public String getRole() { return "Hourly"; }
}
