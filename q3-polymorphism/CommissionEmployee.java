public class CommissionEmployee extends Employee{
    private double salary;
    private double salesTotal;
    private double commissionRate;
    public CommissionEmployee(String name, String staffId, double monthlySalary, double salary, double salesTotal, double commissionRate){
        super(name, staffId, monthlySalary);
        this.salary = salary;
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }

    public double getSalesTotal() {
        return salesTotal;
    }
}
