package uk.ac.york.eng1.goosepatrol.hidden_event;

import uk.ac.york.eng1.goosepatrol.effects.*;
import uk.ac.york.eng1.goosepatrol.item.*;
import uk.ac.york.eng1.goosepatrol.mechanics.PlayerVitals;

/** A2: Single-use hidden events using round-owned gameplay state. */
public final class AdventureEvent extends HiddenEvent {

    public enum Type {
        BACKPACK("Lost Backpack: +5 Oats, +2 Bread"),
        ANGRY_GEESE("Angry Geese: speed increased"),
        RELAXATION_BREAK("Relaxation Break: composure restored"),
        RAIN("Sudden Rain: movement slowed"),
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
            PlayerVitals vitals,
            EffectManager effects) {

        if (getIsActivated()) return false;

        switch (type) {
            case BACKPACK -> {
                bag.addItem(new Oats(5, uk.ac.york.eng1.goosepatrol.item.GameplayBalance.OATS_RADIUS));
                bag.addItem(new Bread(2, uk.ac.york.eng1.goosepatrol.item.GameplayBalance.BREAD_RADIUS));
            }
            case ANGRY_GEESE ->
                effects.activate(EffectType.GOOSE_BOOST, 10f);

            case RELAXATION_BREAK -> vitals.restoreComposure(25);

            case RAIN ->
                effects.activate(EffectType.PLAYER_SLOW, 4f);

            case SECRET_DUCK -> {
                // Recorded by the round achievement system.
            }
        }

        activate();
        return true;
    }
}
