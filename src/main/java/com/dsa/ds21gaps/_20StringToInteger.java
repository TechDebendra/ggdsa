package com.dsa.ds21gaps;

/**
 * <h2>String to Integer — atoi (LeetCode 8) — 🟠 P1</h2>
 *
 * <h3>Problem</h3>
 * Convert a string to a 32-bit signed integer following these rules:
 * <ol>
 *   <li>Skip leading whitespace.</li>
 *   <li>Optional single sign '+' or '-'.</li>
 *   <li>Read digits until a non-digit or end. Ignore the rest.</li>
 *   <li>No digits → 0.</li>
 *   <li>Clamp to [−2³¹, 2³¹ − 1] on overflow.</li>
 * </ol>
 *
 * <h3>Examples</h3>
 * <pre>
 * "42" → 42,  "   -42" → -42,  "4193 with words" → 4193,
 * "words 987" → 0,  "-91283472332" → -2147483648
 * </pre>
 *
 * <h3>What the interviewer is checking</h3>
 * Not the algorithm (it's linear) but <b>edge-case discipline</b> and <b>overflow detection without
 * using long</b>:
 * <pre>
 * if (result &gt; MAX/10 || (result == MAX/10 &amp;&amp; digit &gt; MAX%10)) → overflow
 * </pre>
 * Accumulating as a positive number and checking against {@code Integer.MAX_VALUE} works for both
 * signs because MIN = −(MAX + 1) is handled by clamping.
 *
 * <h3>Complexity</h3>
 * Time O(n), space O(1).
 */
public class _20StringToInteger {

    public static int myAtoi(String s) {
        int i = 0, n = s.length();
        while (i < n && s.charAt(i) == ' ') i++;

        int sign = 1;
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            sign = s.charAt(i) == '-' ? -1 : 1;
            i++;
        }

        int result = 0;
        while (i < n && Character.isDigit(s.charAt(i))) {
            int digit = s.charAt(i) - '0';
            if (result > Integer.MAX_VALUE / 10
                    || (result == Integer.MAX_VALUE / 10 && digit > Integer.MAX_VALUE % 10)) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            result = result * 10 + digit;
            i++;
        }
        return result * sign;
    }

    public static void main(String[] args) {
        Check.eq("42", 42, myAtoi("42"));
        Check.eq("spaces + sign", -42, myAtoi("   -42"));
        Check.eq("trailing words", 4193, myAtoi("4193 with words"));
        Check.eq("leading words", 0, myAtoi("words and 987"));
        Check.eq("negative overflow", Integer.MIN_VALUE, myAtoi("-91283472332"));
        Check.eq("positive overflow", Integer.MAX_VALUE, myAtoi("2147483648"));
        Check.eq("exact min", Integer.MIN_VALUE, myAtoi("-2147483648"));
        Check.eq("double sign", 0, myAtoi("+-12"));
    }
}
