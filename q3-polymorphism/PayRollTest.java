public class PayRollTest {
        public static void main(String[] args) {

            Employee employee1 = new Employee("Ama Mensah", "E001", 3000);

            HourlyEmployee employee2 = new HourlyEmployee("Kofi Asare", "E002", 00.00, 20,170);

            CommissionEmployee employee3 = new CommissionEmployee("Yaw Boateng", "E003", 00.00, 1500, 10000,0.50);

            Intern employee4 = new Intern("Akosua Owusu", "E004",00.00,1200);

            Employee[] staff = new Employee[4];

            staff[0] = employee1;
            staff[1] = employee2;
            staff[2] = employee3;
            staff[3] = employee4;

            System.out.println("EMPLOYEE DETAILS");

            for (int i = 0; i < staff.length; i++) {
                System.out.println(staff[i]);
            }

            System.out.println("\nTOTAL PAYROLL");
            System.out.println("GHS " + PayRoll.totalPayroll(staff));

            System.out.println("\nEMPLOYEE BONUS");
            System.out.println("10% Bonus: GHS " + PayRoll.calculateBonus(employee1));

            System.out.println("20% Bonus: GHS " + PayRoll.calculateBonus(employee1, 20));

            System.out.println("\nEMPLOYEE DESCRIPTIONS");

            for (int i = 0; i < staff.length; i++) {
                System.out.println(PayRoll.describe(staff[i]));
            }
        }
    }


