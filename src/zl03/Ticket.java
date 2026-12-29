package zl03;

public class Ticket {
    private int number;
    private String event;
    private double price;
    private static int ticketCounter;

    public Ticket(String event, double price) {
        ticketCounter++;
        this.number = ticketCounter;
        this.event = event;
        this.price = price;
    }

    public Ticket(String event) {
        this(event, 50);
    }

    public Ticket(Ticket other) {
        this(other.getEvent(), other.getPrice());
    }

    public double getPrice() {
        return price;
    }

    public String getEvent() {
        return event;
    }

    public int getNumber() {
        return number;
    }

    public String getInfo() {
        return "Bilet #" + number + ": " + event + ", " + price + " zł";
    }

    public static int getCreatedCount() {
        return ticketCounter;

    }

}
