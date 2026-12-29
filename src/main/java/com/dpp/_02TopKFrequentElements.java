package com.dpp;

import java.util.*;

public class _02TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer,Integer> freq = new HashMap<>();

        for (int x : nums){
            freq.put(x,freq.getOrDefault(x,0)+1);
        }
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
                Comparator.comparingInt(freq::get)
        );

        for (Map.Entry<Integer,Integer> entry : freq.entrySet()){
            minHeap.offer(entry.getKey());

            if (minHeap.size()>k){
                minHeap.poll();
            }
        }

        int[] result = new int[k];

        for (int i=0;i< k ;i++){
            result[i] = minHeap.poll();
        }

        return result;
    }

    public int[] topKFrequentBucketSorting(int[] nums, int k) {

        Map<Integer,Integer> freq = new HashMap<>();

        for (int x : nums){
            freq.put(x,freq.getOrDefault(x,0)+1);
        }

        List<Integer>[] bucket = new List[nums.length+1];

        for (Map.Entry<Integer,Integer> entry : freq.entrySet()){
            int element = entry.getKey();
            int frequencies = entry.getValue();

            if (bucket[frequencies] == null){
                bucket[frequencies] = new ArrayList<>();
            }

            bucket[frequencies].add(element);
        }

        int[] result = new int[k];
        int index = 0;
        for (int i=bucket.length -1;i>0 ;i--){
            if (bucket[i] != null){
                for (int x : bucket[i]){
                    result[index++]=x;

                    if (index == k){
                        return result;
                    }
                }
            }
        }

        return result;
    }
}
