package zl03;

public class TicketApp {
    public static void main(String[] args) {
        Ticket ticket1 = new Ticket("Koncert", 120);
        Ticket ticket2 = new Ticket("Teatr", 60);
        Ticket ticket3 = new Ticket("Kino");

        System.out.println(ticket1.getInfo());
        System.out.println(ticket2.getInfo());
        System.out.println(ticket3.getInfo());

        Ticket copy = new Ticket(ticket1);
        System.out.println(copy.getInfo());


        System.out.println(Ticket.getCreatedCount());
    }
}
