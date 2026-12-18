import java.util.*;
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
class BusRouteManagement {
    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice, pos;
        String stop;
        do {
            System.out.println("\n1. Add Stop at Beginning");
            System.out.println("2. Add Stop at End");
            System.out.println("3. Add Stop at Specified Position");
            System.out.println("4. Remove Stop by Name");
            System.out.println("5. Remove Stop by Position");
            System.out.println("6. Search Stop");
            System.out.println("7. Display Route");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter bus stop name: ");
                    stop = sc.nextLine();
                    route.addFirst(stop);
                    System.out.println("Bus stop added successfully.");
                    break;

                case 2:
                    System.out.print("Enter bus stop name: ");
                    stop = sc.nextLine();
                    route.addLast(stop);
                    System.out.println("Bus stop added successfully.");
                    break;

                case 3:
                    System.out.print("Enter bus stop name: ");
                    stop = sc.nextLine();
                    System.out.print("Enter position: ");
                    pos = sc.nextInt();

                    if (pos >= 1 && pos <= route.size() + 1) {
                        route.add(pos - 1, stop);
                        System.out.println("Bus stop added successfully.");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 4:
                    System.out.print("Enter bus stop name to remove: ");
                    stop = sc.nextLine();

                    if (route.remove(stop)) {
                        System.out.println("Bus stop removed successfully.");
                    } else {
                        System.out.println("Bus stop not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove: ");
                    pos = sc.nextInt();

                    if (pos >= 1 && pos <= route.size()) {
                        route.remove(pos - 1);
                        System.out.println("Bus stop removed successfully.");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 6:
                    System.out.print("Enter bus stop to search: ");
                    stop = sc.nextLine();

                    if (route.contains(stop)) {
                        System.out.println("Bus stop found at position: " + (route.indexOf(stop) + 1));
                    } else {
                        System.out.println("Bus stop not found.");
                    }
                    break;

                case 7:
                    if (route.isEmpty()) {
                        System.out.println("No bus stops in the route.");
                    } else {
                        System.out.println("Bus Route: " + route);
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 8);

        sc.close();
    }
}