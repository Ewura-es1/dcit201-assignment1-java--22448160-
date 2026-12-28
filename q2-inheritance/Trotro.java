public class Trotro extends Vehicle{

    public Trotro (String registrationNumber, int capacity, double baseFare){
        super(registrationNumber, capacity, baseFare);
    }

    public double calculateFare() {
        return baseFare + 0.80;
    }
    public String getDetails(){
        return super.getDetails();
    }
}
