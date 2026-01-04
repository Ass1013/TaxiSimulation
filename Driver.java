public class Driver {
    String name;

    public Driver(String name) {
        this.name = name;
    }

    public void acceptTrip(Trip trip) {
        trip.accepted = true;
        System.out.println("Driver accepted the trip.");
    }
}

