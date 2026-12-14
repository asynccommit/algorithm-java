package array;

/**
 * LeetCode 1732, easy, tags: array, prefix sum.
 */
public final class FindHighestAltitude {
    private FindHighestAltitude() {}

    /** Returns the highest altitude, including the starting point at zero. O(n) time, O(1) space. */
    public static int largestAltitude(int[] gain) {
        int altitude = 0;
        int highest = 0;
        for (int change : gain) {
            altitude += change;
            highest = Math.max(highest, altitude);
        }
        return highest;
    }
}
