package Zad_2;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        TicketOffice office = new TicketOffice();
        Cashier c1 = new Cashier("C1", office);
        Cashier c2 = new Cashier("C2", office);
        Cashier c3 = new Cashier("C3", office);
        Cashier c4 = new Cashier("C4", office);

        c1.start();
        c2.start();
        c3.start();
        c4.start();

        c1.join();
        c2.join();
        c3.join();
        c4.join();

        System.out.println("Remaining: " + office.getTickets());
    }
}