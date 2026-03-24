import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class ParkingLot {
    private List<Slot> slots;
    private int ticketCounter;
    private int billCounter;

    public ParkingLot(List<Slot> slots) {
        this.slots = slots;
        this.ticketCounter = 0;
        this.billCounter = 0;
    }

    public Ticket park(Vehicle vehicle, long entryTime, SlotType type, int gateId) {
        List<SlotType> allowedTypes = getCompatibleSlotTypes(type);
        
        Slot bestSlot = null;
        int minDistance = Integer.MAX_VALUE;

        for (Slot slot : slots) {
            if (slot.isAvailable() && allowedTypes.contains(slot.getType())) {
                int dist = slot.getDistanceToGate(gateId);
                if (dist < minDistance) {
                    minDistance = dist;
                    bestSlot = slot;
                }
            }
        }

        if (bestSlot == null) {
            return null; // or throw Exception
        }

        bestSlot.setAvailable(false);
        ticketCounter++;
        String ticketId = "T-" + ticketCounter;
        
        return new Ticket(ticketId, vehicle, bestSlot, entryTime);
    }

    public Map<SlotType, Integer> status() {
        Map<SlotType, Integer> counts = new HashMap<>();
        for (SlotType st : SlotType.values()) {
            counts.put(st, 0);
        }
        for (Slot slot : slots) {
            if (slot.isAvailable()) {
                counts.put(slot.getType(), counts.get(slot.getType()) + 1);
            }
        }
        return counts;
    }

    public Bill exit(Ticket ticket, long exitTime) {
        Slot slot = ticket.getAllocatedSlot();
        slot.setAvailable(true);
        
        double hours = Math.ceil((exitTime - ticket.getEntryTime()) / (1000.0 * 60 * 60));
        if (hours == 0) hours = 1; // minimum 1 hour
        
        double amount = hours * slot.getType().getHourlyRate();
        
        billCounter++;
        String billId = "B-" + billCounter;
        
        return new Bill(billId, ticket, exitTime, amount);
    }

    private List<SlotType> getCompatibleSlotTypes(SlotType vehicleRequestedType) {
        List<SlotType> compatible = new ArrayList<>();
        if (vehicleRequestedType == SlotType.SMALL) {
            compatible.add(SlotType.SMALL);
            compatible.add(SlotType.MEDIUM);
            compatible.add(SlotType.LARGE);
        } else if (vehicleRequestedType == SlotType.MEDIUM) {
            compatible.add(SlotType.MEDIUM);
            compatible.add(SlotType.LARGE);
        } else if (vehicleRequestedType == SlotType.LARGE) {
            compatible.add(SlotType.LARGE);
        }
        return compatible;
    }
}
