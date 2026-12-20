package com.dsa.ds21gaps;

import java.util.ArrayList;
import java.util.List;

/**
 * <h2>Generate Parentheses (LeetCode 22) — 🔴 P0</h2>
 *
 * <h3>Problem</h3>
 * Generate all combinations of n pairs of well-formed parentheses.
 * <pre>n = 3 → ["((()))","(()())","(())()","()(())","()()()"]</pre>
 *
 * <h3>Approach — backtracking with validity constraints</h3>
 * Build the string one character at a time, adding only characters that keep it a valid prefix:
 * <ul>
 *   <li>Add '(' if {@code open < n}.</li>
 *   <li>Add ')' if {@code close < open} (never close more than opened).</li>
 *   <li>Record when length == 2n.</li>
 * </ul>
 * This never generates invalid strings, unlike brute force (generate all 2^(2n) and validate).
 *
 * <h3>Complexity</h3>
 * The count is the n-th <b>Catalan number</b> C(n) = (2n)! / ((n+1)! n!) ≈ 4^n / (n^1.5 √π).
 * Time O(4^n / √n) (each result costs O(n) to build), space O(n) recursion.
 *
 * <h3>Catalan numbers also count</h3>
 * Unique BSTs with n nodes (LC 96), ways to triangulate a polygon, valid stack push/pop sequences.
 */
public class _54GenerateParentheses {

    public static List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(new StringBuilder(), 0, 0, n, result);
        return result;
    }

    private static void backtrack(StringBuilder sb, int open, int close, int n, List<String> result) {
        if (sb.length() == 2 * n) {
            result.add(sb.toString());
            return;
        }
        if (open < n) {
            sb.append('(');
            backtrack(sb, open + 1, close, n, result);
            sb.deleteCharAt(sb.length() - 1);
        }
        if (close < open) {
            sb.append(')');
            backtrack(sb, open, close + 1, n, result);
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    public static void main(String[] args) {
        Check.eq("n=3", List.of("((()))", "(()())", "(())()", "()(())", "()()()"), generateParenthesis(3));
        Check.eq("n=1", List.of("()"), generateParenthesis(1));
        Check.eq("n=4 count (Catalan 14)", 14, generateParenthesis(4).size());
    }
}
