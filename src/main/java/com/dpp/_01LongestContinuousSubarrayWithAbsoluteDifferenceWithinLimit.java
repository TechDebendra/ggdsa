package com.dpp;

import java.util.ArrayDeque;
import java.util.Deque;

public class _01LongestContinuousSubarrayWithAbsoluteDifferenceWithinLimit {
    public static void main(String[] args) {
        int[] input = {10,1,2,4,7,2};
        int limit = 5;
        System.out.println(longestSubArray(input,limit));
    }
    public static int longestSubArray(int[] arr, int limit) {
        Deque<Integer> maxDeque = new ArrayDeque<>();
        Deque<Integer> minDeque = new ArrayDeque<>();

        int left = 0;
        int result = 0;

        for (int right = 0 ; right < arr.length ; right++){

            while (!maxDeque.isEmpty() && arr[maxDeque.peekLast()] < arr[right]){
                maxDeque.pollLast();
            }
            maxDeque.offerLast(right);

            while (!minDeque.isEmpty() && arr[minDeque.peekLast()] > arr[right]){
                minDeque.pollLast();
            }

            minDeque.offerLast(right);

            while (arr[maxDeque.peekFirst()] - arr[minDeque.peekFirst()] > limit ){

                if (minDeque.peekFirst() == left){
                    minDeque.pollFirst();
                }

                if (maxDeque.peekFirst() == left){
                    maxDeque.pollFirst();
                }
                left++;
            }
            result = Math.max(right - left+1, result);
        }


        return result;
    }
}
