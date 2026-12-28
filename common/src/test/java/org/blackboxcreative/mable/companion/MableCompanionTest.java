package org.blackboxcreative.mable.companion;

import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.blackboxcreative.mable.companion.impl.DefaultMableCompanion;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;

class MableCompanionTest {
    private static final Level NO_LEVEL = null;

    @Test
    void answersWithoutMable() {
        assertInstanceOf(DefaultMableCompanion.class, MableCompanion.INSTANCE);
        assertNull(MableCompanion.INSTANCE.getContaining(NO_LEVEL, 3, 4));
        assertFalse(MableCompanion.INSTANCE.isInPlotGrid(NO_LEVEL, 3, 4));
        Vec3 pos = new Vec3(1.5, 2.5, 3.5);
        assertEquals(pos, MableCompanion.INSTANCE.projectOutOfSubLevel(NO_LEVEL, pos));
        assertEquals(25, MableCompanion.INSTANCE.distanceSquaredWithSubLevels(NO_LEVEL, pos, new Vec3(4.5, 6.5, 3.5)));
    }
}
