public enum SlotType {
    SMALL,
    MEDIUM,
    LARGE;

    public double getHourlyRate() {
        switch (this) {
            case SMALL: return 10.0;
            case MEDIUM: return 20.0;
            case LARGE: return 30.0;
            default: return 0.0;
        }
    }
}
