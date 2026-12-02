package Zad_2;

public class TicketOffice {
    private int tickets = 50;

    public synchronized boolean  sell() {
        if (tickets > 0) {
            tickets--;
            return true;
        }
        return false;
    }

    public int getTickets() {
        return tickets;
    }
}
