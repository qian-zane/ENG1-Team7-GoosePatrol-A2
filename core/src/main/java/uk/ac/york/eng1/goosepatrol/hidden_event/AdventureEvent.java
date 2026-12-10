package uk.ac.york.eng1.goosepatrol.hidden_event;

import uk.ac.york.eng1.goosepatrol.item.*;

/** A2: Single-use hidden events using round-owned gameplay state. */
public final class AdventureEvent extends HiddenEvent {

    public enum Type {
        BACKPACK("Lost Backpack: +5 Oats, +2 Bread"),
        ANGRY_GEESE("Goose Ambush: nearby geese accelerated"),
        RELAXATION_BREAK("Quiet Corner: stand still to recover"),
        RAIN("Sudden Rain: avoid the puddles"),
        SECRET_DUCK("Secret Duck discovered!");

        private final String message;

        Type(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }

    private final Type type;

    public AdventureEvent(float x, float y, Type type) {
        super(x, y);
        this.type = java.util.Objects.requireNonNull(type);
    }

    public Type getType() {
        return type;
    }

    public boolean trigger(
            Inventory bag,
            CampusEventZones zones) {

        if (getIsActivated()) return false;

        switch (type) {
            case BACKPACK -> {
                bag.addItem(new Oats(5, uk.ac.york.eng1.goosepatrol.item.GameplayBalance.OATS_RADIUS));
                bag.addItem(new Bread(2, uk.ac.york.eng1.goosepatrol.item.GameplayBalance.BREAD_RADIUS));
            }
            case ANGRY_GEESE, RELAXATION_BREAK, RAIN -> {
                float[] position=getPos();
                zones.discover(type,position[0],position[1]);
            }

            case SECRET_DUCK -> {
                // Recorded by the round achievement system.
            }
        }

        activate();
        return true;
    }
}
