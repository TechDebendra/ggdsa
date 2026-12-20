package com.dsa.ds21gaps;

import java.util.Arrays;
import java.util.Objects;

/**
 * Tiny assertion helper used by the {@code main} demo methods in this package.
 * <p>
 * Prints {@code PASS} / {@code FAIL} with expected and actual values so that every
 * solution can be verified quickly by running its {@code main} method.
 * Arrays (including nested arrays) are compared by content.
 */
final class Check {

    private Check() {
    }

    static void eq(String label, Object expected, Object actual) {
        boolean ok = Objects.deepEquals(expected, actual);
        System.out.println((ok ? "PASS " : "FAIL ") + label
                + " -> expected=" + str(expected) + ", actual=" + str(actual));
    }

    private static String str(Object o) {
        if (o instanceof int[] a) return Arrays.toString(a);
        if (o instanceof long[] a) return Arrays.toString(a);
        if (o instanceof char[] a) return Arrays.toString(a);
        if (o instanceof boolean[] a) return Arrays.toString(a);
        if (o instanceof Object[] a) return Arrays.deepToString(a);
        return String.valueOf(o);
    }
}
