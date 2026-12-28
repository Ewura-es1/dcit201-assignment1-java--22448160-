public class Taxi extends Vehicle{
    boolean airConditioned;

    public Taxi(String registrationNumber,int capacity, double baseFare, boolean airConditioned){

        super(registrationNumber, capacity, baseFare);
        this.airConditioned = airConditioned;
    }

    private final int capacity = 4;


    public double calculateFare() {
        if (airConditioned){
            return calculateFare() + (calculateFare() * 0.20);
        }
        return calculateFare(1.00);
    }

    @Override
    public String getDetails() {
        return super.getDetails()+ "Air Condition:" + airConditioned;
    }
}
