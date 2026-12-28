public class VehicleTest {

    public static void main(String[] args) {

        Vehicle vehicle1 = new Vehicle("GR-1459-17", 10, 30.00);
        Taxi Taxi1 = new Taxi("GC-1226-22", 4, 10.00, true);
        Trotro Trotro1 = new Trotro("AS-4446-23", 15, 4.00);
        IntercityBus Intercity1 = new IntercityBus("GR-2222-24", 50, 25.00, "Metro Mass");
        VipBus VipBus1 = new VipBus("GR-5780-26", 60, 45.00, "VIP", true);


        Vehicle[] vehicles = {vehicle1, Taxi1, Trotro1, Intercity1, VipBus1};

        for (int i = 0; i < vehicles.length; i++) {
            System.out.println(vehicles[i]);
            System.out.println("Fare:" + vehicles[i].calculateFare(20.00));
        }
    }


}
