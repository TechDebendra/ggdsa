package com.dsa.ds21gaps;

/**
 * <h2>Find Missing and Repeating Number (GFG / LC 645 "Set Mismatch") — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * An array of size n contains numbers 1..n. Exactly one number {@code A} appears twice and one
 * number {@code B} is missing. Return {@code [A, B]}.
 *
 * <h3>Example</h3>
 * <pre>[3, 1, 3] → repeating 3, missing 2 → [3, 2]</pre>
 *
 * <h3>Approach 1 — Math (sum and sum of squares)</h3>
 * <pre>
 * S  = Σarr − n(n+1)/2               = A − B
 * S2 = Σarr² − n(n+1)(2n+1)/6        = A² − B² = (A − B)(A + B)
 * A + B = S2 / S  →  A = (S + S2/S)/2,  B = A − S
 * </pre>
 * Use {@code long} to avoid overflow.
 *
 * <h3>Approach 2 — Index marking (implemented as {@link #findByMarking(int[])})</h3>
 * For each value v, flip sign of {@code arr[|v|-1]}. If already negative, |v| is the repeating number.
 * Afterwards, the index still positive (+1) is the missing number. Modifies input (we work on a copy).
 *
 * <h3>Approach 3 — XOR</h3>
 * XOR of all elements and 1..n gives {@code A ^ B}; split by a set bit into two groups.
 *
 * <h3>Complexity</h3>
 * All three: Time O(n), Space O(1).
 */
public class _05MissingAndRepeatingNumber {

    public static int[] findByMath(int[] arr) {
        long n = arr.length;
        long expectedSum = n * (n + 1) / 2;
        long expectedSq = n * (n + 1) * (2 * n + 1) / 6;
        long sum = 0, sq = 0;
        for (int v : arr) {
            sum += v;
            sq += (long) v * v;
        }
        long diff = sum - expectedSum;          // A - B
        long sumAB = (sq - expectedSq) / diff;  // A + B
        long repeating = (diff + sumAB) / 2;
        long missing = repeating - diff;
        return new int[]{(int) repeating, (int) missing};
    }

    public static int[] findByMarking(int[] input) {
        int[] arr = input.clone();
        int repeating = -1, missing = -1;
        for (int v : arr) {
            int idx = Math.abs(v) - 1;
            if (arr[idx] < 0) repeating = Math.abs(v);
            else arr[idx] = -arr[idx];
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                missing = i + 1;
                break;
            }
        }
        return new int[]{repeating, missing};
    }

    public static void main(String[] args) {
        Check.eq("math", new int[]{3, 2}, findByMath(new int[]{3, 1, 3}));
        Check.eq("marking", new int[]{3, 2}, findByMarking(new int[]{3, 1, 3}));
        Check.eq("math larger", new int[]{5, 1}, findByMath(new int[]{4, 3, 6, 2, 5, 5}));
        Check.eq("marking larger", new int[]{5, 1}, findByMarking(new int[]{4, 3, 6, 2, 5, 5}));
    }
}
