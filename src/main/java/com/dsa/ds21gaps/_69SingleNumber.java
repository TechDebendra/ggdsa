package com.dsa.ds21gaps;

/**
 * <h2>Single Number I / II (LeetCode 136 / 137) — 🔴 P0</h2>
 *
 * <h3>I — every element appears twice except one</h3>
 * XOR everything. XOR properties: {@code a ^ a = 0}, {@code a ^ 0 = a}, commutative and associative →
 * pairs cancel, the single value remains. Time O(n), space O(1).
 *
 * <h3>II — every element appears three times except one</h3>
 * <b>Bit counting:</b> for each of the 32 bits, count how many numbers have it set. Counts from
 * triples are multiples of 3; {@code count % 3} is the single number's bit. Time O(32n), space O(1).
 * <p><b>Bitmask state machine (ones/twos):</b>
 * <pre>
 * ones = (ones ^ x) &amp; ~twos;
 * twos = (twos ^ x) &amp; ~ones;
 * </pre>
 * {@code ones} holds bits seen 1 (mod 3) times, {@code twos} bits seen 2 times; seeing a bit a third
 * time clears both. Answer = ones. O(n), O(1).
 *
 * <h3>XOR cheat sheet</h3>
 * <ul>
 *   <li>Swap without temp: a ^= b; b ^= a; a ^= b.</li>
 *   <li>Missing number: XOR indices and values ({@link _71MissingNumber}).</li>
 *   <li>Two singles: split by lowest set bit of their XOR ({@link _72TwoOddOccurringNumbers}).</li>
 * </ul>
 */
public class _69SingleNumber {

    public static int singleNumber(int[] nums) {
        int x = 0;
        for (int n : nums) x ^= n;
        return x;
    }

    public static int singleNumberIIBitCount(int[] nums) {
        int result = 0;
        for (int bit = 0; bit < 32; bit++) {
            int count = 0;
            for (int n : nums) count += (n >>> bit) & 1;
            if (count % 3 != 0) result |= 1 << bit;
        }
        return result;
    }

    public static int singleNumberII(int[] nums) {
        int ones = 0, twos = 0;
        for (int x : nums) {
            ones = (ones ^ x) & ~twos;
            twos = (twos ^ x) & ~ones;
        }
        return ones;
    }

    public static void main(String[] args) {
        Check.eq("I", 4, singleNumber(new int[]{4, 1, 2, 1, 2}));
        Check.eq("I single", 1, singleNumber(new int[]{1}));
        Check.eq("II bit count", 3, singleNumberIIBitCount(new int[]{2, 2, 3, 2}));
        Check.eq("II negative", -4, singleNumberIIBitCount(new int[]{-4, 5, 5, 5}));
        Check.eq("II state machine", 99, singleNumberII(new int[]{0, 1, 0, 1, 0, 1, 99}));
    }
}
