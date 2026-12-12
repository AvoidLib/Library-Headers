package net.minecraftforge.client.settings;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.function.Supplier;

public enum KeyModifier {
    CONTROL {
        @Override
        public boolean matches(InputConstants.Key key) {
            throw new RuntimeException("Implemented");
        }

        @Override
        public boolean isActive(IKeyConflictContext conflictContext) {
            throw new RuntimeException("Implemented");
        }

        @Override
        public Component getCombinedName(InputConstants.Key key, Supplier<Component> defaultLogic) {
            throw new RuntimeException("Implemented");
        }
    },
    SHIFT {
        @Override
        public boolean matches(InputConstants.Key key) {
            throw new RuntimeException("Implemented");
        }

        @Override
        public boolean isActive(IKeyConflictContext conflictContext) {
            throw new RuntimeException("Implemented");
        }

        @Override
        public Component getCombinedName(InputConstants.Key key, Supplier<Component> defaultLogic) {
            throw new RuntimeException("Implemented");
        }
    },
    ALT {
        @Override
        public boolean matches(InputConstants.Key key) {
            throw new RuntimeException("Implemented");
        }

        @Override
        public boolean isActive(IKeyConflictContext conflictContext) {
            throw new RuntimeException("Implemented");
        }

        @Override
        public Component getCombinedName(InputConstants.Key keyCode, Supplier<Component> defaultLogic) {
            throw new RuntimeException("Implemented");
        }
    },
    NONE {
        @Override
        public boolean matches(InputConstants.Key key) {
            return false;
        }

        @Override
        public boolean isActive(IKeyConflictContext conflictContext) {
            throw new RuntimeException("Implemented");
        }

        @Override
        public Component getCombinedName(InputConstants.Key key, Supplier<Component> defaultLogic) {
            return defaultLogic.get();
        }
    };

    private static final KeyModifier[] VALUES = {SHIFT, CONTROL, ALT};
    private static final List<KeyModifier> VALUES_LIST = List.of(SHIFT, CONTROL, ALT);
    private static final List<KeyModifier> ALL = List.of(SHIFT, CONTROL, ALT, NONE);
    public static final List<KeyModifier> getValues(boolean includeNone) {
        return includeNone ? ALL : VALUES_LIST;
    }

    public static KeyModifier getModifier(InputConstants.Key key) {
        for (var modifier : VALUES) {
            if (modifier.matches(key))
                return modifier;
        }
        return null;
    }

    public static boolean isKeyCodeModifier(InputConstants.Key key) {
        for (KeyModifier keyModifier : VALUES) {
            if (keyModifier.matches(key))
                return true;
        }
        return false;
    }

    public static KeyModifier valueFromString(String stringValue) {
        try {
            return valueOf(stringValue);
        } catch (NullPointerException | IllegalArgumentException ignored) {
            return NONE;
        }
    }

    public abstract boolean matches(InputConstants.Key key);

    public abstract boolean isActive(IKeyConflictContext conflictContext);

    public abstract Component getCombinedName(InputConstants.Key key, Supplier<Component> defaultLogic);
}
