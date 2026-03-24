import java.util.Map;

public class Slot {
    private int id;
    private SlotType type;
    private boolean available;
    private Map<Integer, Integer> distancesFromGates;

    public Slot(int id, SlotType type, Map<Integer, Integer> distancesFromGates) {
        this.id = id;
        this.type = type;
        this.distancesFromGates = distancesFromGates;
        this.available = true;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getDistanceToGate(int gateId) {
        return distancesFromGates.getOrDefault(gateId, Integer.MAX_VALUE);
    }

    public SlotType getType() {
        return type;
    }
    
    public int getId() {
        return id;
    }
}
