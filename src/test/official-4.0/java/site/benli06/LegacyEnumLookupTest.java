package site.benli06;

import org.junit.jupiter.api.Test;
import org.mtr.core.tool.EnumHelper;

import static org.junit.jupiter.api.Assertions.assertSame;

class LegacyEnumLookupTest {
    private enum Direction {
        NORTH,
        SOUTH {
            @Override
            public String toString() {
                return "south";
            }
        }
    }

    private enum Axis {
        EAST,
        NORTH
    }

    private enum Initializing {
        FIRST,
        SECOND;

        Initializing() {
            assertSame(this, LegacyEnumLookup.valueOf(this, "SECOND"));
        }
    }

    @Test
    void lookupDuringEnumInitializationCanRetryLater() {
        assertSame(Initializing.SECOND, LegacyEnumLookup.valueOf(Initializing.FIRST, "SECOND"));
    }

    @Test
    void matchesNativeLookupForKnownUnknownAndAbsentNames() {
        for (String name : new String[]{null, "", "NORTH", "SOUTH", "south", " NORTH ", "EAST"}) {
            for (Direction fallback : Direction.values()) {
                assertSame(EnumHelper.valueOf(fallback, name), LegacyEnumLookup.valueOf(fallback, name));
            }
            for (Axis fallback : Axis.values()) {
                assertSame(EnumHelper.valueOf(fallback, name), LegacyEnumLookup.valueOf(fallback, name));
            }
            assertSame(EnumHelper.<Direction>valueOf(null, name), LegacyEnumLookup.<Direction>valueOf(null, name));
        }
    }
}
