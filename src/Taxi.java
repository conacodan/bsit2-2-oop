package semifinal;

public class Taxi extends Ride {

    public Taxi(String passenger, double km) {
        super(passenger, km);
    }

    @Override
    public double fare() {
        return 45.00 + getKm() * 13.50;
    }

    @Override
    public String vehicle() {
        return "Taxi";
    }

    public static void main(String[] args) {
        Taxi taxi = new Taxi("John", 10);
        System.out.println("Vehicle: " + taxi.vehicle());
        System.out.println("Fare: " + taxi.fare());
    }
}
