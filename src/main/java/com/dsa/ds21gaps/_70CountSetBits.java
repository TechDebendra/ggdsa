package com.dsa.ds21gaps;

/**
 * <h2>Count Set Bits — Brian Kernighan (LeetCode 191) and Counting Bits (LeetCode 338) — 🔴 P0</h2>
 *
 * <h3>Number of 1 bits (Hamming weight)</h3>
 * <ul>
 *   <li><b>Naive:</b> check each of 32 bits: {@code (n >>> i) & 1}. O(32).</li>
 *   <li><b>Brian Kernighan:</b> {@code n &= (n − 1)} clears the <b>lowest set bit</b>; count iterations.
 *       O(number of set bits). Why: n − 1 flips the lowest 1 to 0 and all lower 0s to 1; AND-ing
 *       removes exactly that bit.</li>
 *   <li><b>Library:</b> {@code Integer.bitCount(n)} (uses a SWAR popcount, often a CPU intrinsic).</li>
 * </ul>
 * Use {@code >>>} (unsigned shift) for negatives in Java; {@code n != 0} as loop condition handles that
 * in Kernighan.
 *
 * <h3>Counting Bits: count for every i in 0..n in O(n)</h3>
 * DP over bits:
 * <pre>
 * bits[i] = bits[i &gt;&gt; 1] + (i &amp; 1)      // drop the last bit
 * bits[i] = bits[i &amp; (i − 1)] + 1        // drop the lowest set bit (Kernighan)
 * </pre>
 *
 * <h3>Related tricks</h3>
 * <ul>
 *   <li>Power of two: {@code n > 0 && (n & (n − 1)) == 0}.</li>
 *   <li>Lowest set bit: {@code n & −n}.</li>
 *   <li>Hamming distance (LC 461): {@code bitCount(x ^ y)}.</li>
 * </ul>
 */
public class _70CountSetBits {

    public static int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= n - 1;
            count++;
        }
        return count;
    }

    public static int[] countBits(int n) {
        int[] bits = new int[n + 1];
        for (int i = 1; i <= n; i++) bits[i] = bits[i >> 1] + (i & 1);
        return bits;
    }

    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {
        Check.eq("11 = 1011b", 3, hammingWeight(11));
        Check.eq("negative -1", 32, hammingWeight(-1));
        Check.eq("matches bitCount", Integer.bitCount(0xF0F0F0F0), hammingWeight(0xF0F0F0F0));
        Check.eq("countBits 5", new int[]{0, 1, 1, 2, 1, 2}, countBits(5));
        Check.eq("power of two 64", true, isPowerOfTwo(64));
        Check.eq("power of two 0", false, isPowerOfTwo(0));
        Check.eq("power of two MIN", false, isPowerOfTwo(Integer.MIN_VALUE));
    }
}
