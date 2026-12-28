public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private double hoursWorked;
    public HourlyEmployee(String name, String staffId, double monthlySalary, double hourlyRate, double hoursWorked){
        super(name, staffId, monthlySalary);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    @Override
    public double calculatePay(){
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        } else {
            return 160 * hourlyRate
                    + hoursWorked - 160 * hourlyRate * 1.5;
        }
    }
    @Override
    public String getRole(){
        return "hourly";
    }
    public double getHoursWorked(){
        return hoursWorked;
    }
}
