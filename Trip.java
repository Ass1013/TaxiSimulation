public class Trip {
    Passenger passenger;
    Driver driver;
    Car car;
    boolean accepted = false;

    public Trip(Passenger passenger, Driver driver, Car car) {
        this.passenger = passenger;
        this.driver = driver;
        this.car = car;
    }

    public void start() {
        if (!accepted) {
            System.out.println("Trip cannot start. Not accepted.");
            return;
        }
        System.out.println("Trip started.");
    }

    public void finish() {
        System.out.println("Trip finished.");
    }
}