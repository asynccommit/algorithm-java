package array;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FindHighestAltitudeTest {
    @Test
    void findsHighestAltitudeBeforeTheLastPoint() {
        assertEquals(1, FindHighestAltitude.largestAltitude(new int[]{-5, 1, 5, 0, -7}));
    }

    @Test
    void includesStartingAltitudeWhenEveryLaterPointIsBelowZero() {
        assertEquals(0, FindHighestAltitude.largestAltitude(new int[]{-4, -3, -2, -1, 4, 3, 2}));
    }

    @Test
    void handlesTiedHighestAltitudes() {
        assertEquals(2, FindHighestAltitude.largestAltitude(new int[]{2, 0, -1, 1, -3}));
    }

    @Test
    void handlesOneGainAtEitherBound() {
        assertEquals(100, FindHighestAltitude.largestAltitude(new int[]{100}));
        assertEquals(0, FindHighestAltitude.largestAltitude(new int[]{-100}));
    }

    @Test
    void accumulatesMaximumGainsAcrossTheLongestRoute() {
        int[] gain = new int[100];
        Arrays.fill(gain, 100);
        assertEquals(10_000, FindHighestAltitude.largestAltitude(gain));
    }
}
