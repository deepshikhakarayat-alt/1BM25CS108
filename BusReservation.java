class BusReservation {
    int seats = 1;
    synchronized void bookSeat(String name) {
        if (seats > 0) {
            System.out.println(name + " is booking the seat");
            seats--;
            System.out.println(name + " successfully booked the seat");
        }
        else {
            System.out.println(name + " : Seat not available");
        }
    }
}

class Customer extends Thread {
    BusReservation bus;
    Customer(BusReservation b, String name) {
        bus = b;
        this.setName(name);
    }
    public void run() {
        bus.bookSeat(getName());
    }
}
class Bus_Reservation {
    public static void main(String[] args) {
        BusReservation b = new BusReservation();
        Customer c1 = new Customer(b, "Customer 1");
        Customer c2 = new Customer(b, "Customer 2");
        c1.start();
        c2.start();
    }
}
