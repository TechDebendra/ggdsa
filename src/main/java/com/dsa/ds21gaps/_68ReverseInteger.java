package com.dsa.ds21gaps;

/**
 * <h2>Reverse Integer (LeetCode 7) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Reverse the digits of a signed 32-bit integer. If the result overflows 32 bits, return 0.
 * <b>Constraint: assume you cannot store 64-bit integers</b> (so no {@code long} trick).
 * <pre>123 → 321     -123 → -321     120 → 21     1534236469 → 0 (overflow)</pre>
 *
 * <h3>Algorithm — pop and push digits</h3>
 * <pre>
 * digit = x % 10;   x /= 10;          // pop (Java's % keeps the sign: -123 % 10 = -3)
 * result = result * 10 + digit;       // push
 * </pre>
 * Because Java's {@code %} and {@code /} truncate toward zero, negative numbers work with no special casing.
 *
 * <h3>Overflow check BEFORE pushing</h3>
 * <pre>
 * result &gt; MAX/10 || (result == MAX/10 &amp;&amp; digit &gt; 7)  → overflow
 * result &lt; MIN/10 || (result == MIN/10 &amp;&amp; digit &lt; -8) → underflow
 * </pre>
 * (MAX = 2147483647 ends in 7, MIN = −2147483648 ends in 8.) In practice the equality case can't happen
 * for a reversed 10-digit input, but stating it shows rigor.
 *
 * <h3>Complexity</h3>
 * Time O(log₁₀ x) = O(1) for 32-bit, space O(1).
 *
 * <h3>Related</h3>
 * Palindrome Number (LC 9, reverse half the number), String to Integer ({@link _20StringToInteger}).
 */
public class _68ReverseInteger {

    public static int reverse(int x) {
        int result = 0;
        while (x != 0) {
            int digit = x % 10;
            x /= 10;
            if (result > Integer.MAX_VALUE / 10 || (result == Integer.MAX_VALUE / 10 && digit > 7)) return 0;
            if (result < Integer.MIN_VALUE / 10 || (result == Integer.MIN_VALUE / 10 && digit < -8)) return 0;
            result = result * 10 + digit;
        }
        return result;
    }

    /** LC 9 — reverse only the second half; no overflow risk. */
    public static boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) return false;
        int half = 0;
        while (x > half) {
            half = half * 10 + x % 10;
            x /= 10;
        }
        return x == half || x == half / 10;
    }

    public static void main(String[] args) {
        Check.eq("123", 321, reverse(123));
        Check.eq("-123", -321, reverse(-123));
        Check.eq("120", 21, reverse(120));
        Check.eq("overflow", 0, reverse(1534236469));
        Check.eq("min value", 0, reverse(Integer.MIN_VALUE));
        Check.eq("palindrome 121", true, isPalindrome(121));
        Check.eq("palindrome 10", false, isPalindrome(10));
        Check.eq("palindrome -121", false, isPalindrome(-121));
    }
}
