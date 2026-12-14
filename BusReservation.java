class BusReservation {
    int seats = 1;
    void bookSeat(String name) {
        if (seats > 0) {
            System.out.println(name + " is booking the seat");
            seats--;
            System.out.println(name + " successfully booked the seat");
        }
        else {
            System.out.println(name + " : Seat not available");
        }
    }
    synchronized void bookSeatSync(String name) {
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
    boolean sync;
    Customer(BusReservation b, String name, boolean sync) {
        bus = b;
        this.setName(name);
        this.sync = sync;
    }
    public void run() {
        if (sync)
            bus.bookSeatSync(getName());
        else
            bus.bookSeat(getName());
    }
}
class Main {
    public static void main(String[] args) {
        System.out.println("WITHOUT SYNCHRONIZATION");
        BusReservation b1 = new BusReservation();
        Customer c1 = new Customer(b1, "Customer 1", false);
        Customer c2 = new Customer(b1, "Customer 2", false);
        c1.start();
        c2.start();
        try {
            c1.join();
            c2.join();
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println("\nWITH SYNCHRONIZATION");
        BusReservation b2 = new BusReservation();
        Customer c3 = new Customer(b2, "Customer 1", true);
        Customer c4 = new Customer(b2, "Customer 2", true);
        c3.start();
        c4.start();
    }
}
