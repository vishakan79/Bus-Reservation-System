import java.util.*;
public class Ticket {
    private int TicketId;
    private Bus bus;
    private List<Integer> bookSeat;
    private double fare;
    private int customerId;

    public Ticket(int ticketId, Bus bus, double fare, int customerId) {
        TicketId = ticketId;
        this.bus = bus;
        this.bookSeat = new ArrayList<>();
        this.fare = fare;
        this.customerId = customerId;
    }

    public int getTicketId() {
        return TicketId;
    }

    public void setTicketId(int ticketId) {
        TicketId = ticketId;
    }

    public Bus getBus() {
        return bus;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public List<Integer> getBookSeat() {
        return bookSeat;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "TicketId=" + TicketId +
                ", bus=" + bus +
                ", bookSeat=" + bookSeat +
                ", fare=" + fare +
                ", customerId=" + customerId +
                '}';
    }

    public void setBus(Bus bus) {
        this.bus = bus;
    }
    public void addSeat (int seat){
        bookSeat.add(seat);
    }
}
