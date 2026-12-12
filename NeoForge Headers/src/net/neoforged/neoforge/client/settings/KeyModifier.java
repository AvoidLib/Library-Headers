package net.neoforged.neoforge.client.settings;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public enum KeyModifier {
    CONTROL {
        private static final InputConstants.Key[] KEYS = ThisDoesNotExistInNeoforge();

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

        @Override
        public InputConstants.Key[] codes() {
            return KEYS;
        }
    },

    CONTROL_OR_COMMAND {
        private static final InputConstants.Key[] COMMAND_KEYS = ThisDoesNotExistInNeoforge();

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

        @Override
        public InputConstants.Key[] codes() {
            throw new RuntimeException("Implemented");
        }
    },
    SHIFT {
        private static final InputConstants.Key[] KEYS = ThisDoesNotExistInNeoforge();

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

        @Override
        public InputConstants.Key[] codes() {
            return KEYS;
        }
    },
    ALT {
        private static final InputConstants.Key[] KEYS = ThisDoesNotExistInNeoforge();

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

        @Override
        public InputConstants.Key[] codes() {
            return KEYS;
        }
    },
    NONE {
        private static final InputConstants.Key[] KEYS = new InputConstants.Key[0];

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

        @Override
        public InputConstants.Key[] codes() {
            return KEYS;
        }
    };

    public static final KeyModifier[] MODIFIER_VALUES = ThisDoesNotExistInNeoforge();

    public static List<KeyModifier> getActiveModifiers() {
        List<KeyModifier> modifiers = new ArrayList<>();
        for (KeyModifier keyModifier : MODIFIER_VALUES) {
            if (keyModifier.isActive(null)) {
                modifiers.add(keyModifier);
            }
        }
        return modifiers;
    }

    public static KeyModifier getKeyModifier(InputConstants.Key key) {
        for (KeyModifier keyModifier : MODIFIER_VALUES) {
            if (keyModifier.matches(key)) {
                return keyModifier;
            }
        }
        return NONE;
    }

    public static boolean isKeyCodeModifier(InputConstants.Key key) {
        return getKeyModifier(key) != NONE;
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

    public abstract InputConstants.Key[] codes();

    protected static <T> T ThisDoesNotExistInNeoforge() {
        throw new RuntimeException("Implemented");
    }
}
