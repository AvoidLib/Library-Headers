package net.neoforged.neoforge.client.settings;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;

import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;

public class KeyMappingLookup {
    private final EnumMap<KeyModifier, Map<InputConstants.Key, Collection<KeyMapping>>> map = ThisDoesNotExistInNeoforge();

    private static <T> T ThisDoesNotExistInNeoforge() {
        throw new RuntimeException("Implemented");
    }
}
