public class Ticket {
    private String ticketId;
    private Vehicle vehicle;
    private Slot allocatedSlot;
    private long entryTime;

    public Ticket(String ticketId, Vehicle vehicle, Slot allocatedSlot, long entryTime) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.allocatedSlot = allocatedSlot;
        this.entryTime = entryTime;
    }

    public String getTicketId() {
        return ticketId;
    }

    public Slot getAllocatedSlot() {
        return allocatedSlot;
    }

    public long getEntryTime() {
        return entryTime;
    }
    
    public Vehicle getVehicle() {
        return vehicle;
    }
}
