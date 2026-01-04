//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Passenger passenger = new Passenger("Ali");
        Driver driver = new Driver("John");
        Car car = new Car("Toyota");

        Trip trip = passenger.requestTrip(driver, car);
        driver.acceptTrip(trip);

        trip.start();
        trip.finish();

        passenger.rateDriver(5);
    }
}