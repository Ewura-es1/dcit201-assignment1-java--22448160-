public class Intern extends Employee {
    private final double stipend = 1200.00;

    public Intern(String name, String staffId, double monthlySalary, double stipend){
        super(name, staffId, monthlySalary);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
