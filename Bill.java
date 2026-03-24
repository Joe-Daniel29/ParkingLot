public class Bill {
    private String billId;
    private Ticket ticket;
    private long exitTime;
    private double amount;

    public Bill(String billId, Ticket ticket, long exitTime, double amount) {
        this.billId = billId;
        this.ticket = ticket;
        this.exitTime = exitTime;
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
    
    public String getBillId() { return billId; }
    public Ticket getTicket() { return ticket; }
    public long getExitTime() { return exitTime; }
}
