package enums;

public enum TimeSlot {
    SLOT_06_10("06:00-10:00"),
    SLOT_10_14("10:00-14:00"),
    SLOT_14_18("14:00-18:00"),
    SLOT_18_22("18:00-22:00"),;

    private final String text;

    TimeSlot(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        return this.text;
    }

    public static TimeSlot fromText(String text) {
        for (TimeSlot slot : values()) {
            if (slot.text.equals(text)) {
                return slot;
            }
        }
        throw new IllegalArgumentException("Unknown time slot: " + text);
    }

}
