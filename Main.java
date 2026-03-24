import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("Initializing new Parking Lot structure...");
        
        List<Slot> slots = new ArrayList<>();
        Map<Integer, Integer> distGate1 = new HashMap<>();
        distGate1.put(1, 10);
        slots.add(new Slot(1, SlotType.SMALL, distGate1));
        
        Map<Integer, Integer> distGate2 = new HashMap<>();
        distGate2.put(1, 5);
        slots.add(new Slot(2, SlotType.MEDIUM, distGate2));
        
        ParkingLot lot = new ParkingLot(slots);
        
        System.out.println("Status: " + lot.status());
        
        Vehicle bike = new Vehicle("BIKE-123", VehicleType.TWO_WHEELER);
        long entryTime = System.currentTimeMillis();
        Ticket t1 = lot.park(bike, entryTime, SlotType.SMALL, 1);
        
        if (t1 != null) {
            System.out.println("Parked bike at slot: " + t1.getAllocatedSlot().getId() + " Ticket: " + t1.getTicketId());
        }
        
        System.out.println("Status after parking bike: " + lot.status());
        
        long exitTime = entryTime + (1000 * 60 * 60 * 2); // 2 hours later
        Bill bill = lot.exit(t1, exitTime);
        System.out.println("Bike left. Bill ID: " + bill.getBillId() + " Amount: $" + bill.getAmount());
        
        System.out.println("Status after exit: " + lot.status());
    }
}
