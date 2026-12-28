public class VipBus extends IntercityBus{
    boolean Wifi;
    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean Wifi) {
        super(registrationNumber, capacity, baseFare, company );
        this.Wifi = Wifi;
    }


    public double calculateFare() {
        return calculateFare(1.00) * 1.5;
    }
    @Override
    public String getDetails(){
        return super.getDetails() + "Wi-Fi: " + Wifi;
    }
}
