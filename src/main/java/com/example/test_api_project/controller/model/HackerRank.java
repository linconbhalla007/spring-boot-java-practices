package com.example.test_api_project.controller.model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class HackerRank {


    public static void main(String[] args) {
        // Example usage
//        List<Integer> nums = List.of(10, 20, 7);
//        int k = 4;
//        int result = minSum(nums, k);
//        System.out.println("Result: " + result); // Output: 14

//        Integer[] nums = {4, 7, 2, 10, 5};
//        int k = 3;
//        int result = minSum(nums, k);
//        System.out.println("Result: " + result);

        // Example usage
        int[] num = {1,2,3};
        int k = 4;
        int result = minimumSumAfterOperations(num, k);
        System.out.println("Result: " + result);
    }

//    public static int minSum(List<Integer> nums, int k) {
//        // Create a Min Heap (PriorityQueue)
//        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
//
//        // Add all elements of the array to the Min Heap
//        minHeap.addAll(nums);
//
//        // Perform k operations
//        for (int i = 0; i < k; i++) {
//            // Remove the smallest element from the heap
//            int smallest = minHeap.poll();
//
//            // Divide the element by 2 and round up using ceil function
//            int updatedElement = (int) Math.ceil(smallest / 2.0);
//
//            // Insert the updated element back into the heap
//            minHeap.offer(updatedElement);
//        }
//
//        // Calculate the sum of elements in the final array
//        int sum = 0;
//        while (!minHeap.isEmpty()) {
//            sum += minHeap.poll();
//        }
//
//        return sum;
//    }


//    public static int minSum(Integer[] nums, int k) {
//        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Arrays.asList(nums));
//
//        for (int i = 0; i < k; i++) {
//            int maxElement = maxHeap.poll();
//            int newElement = (int) Math.ceil((double) maxElement / 2);
//            maxHeap.offer(newElement);
//        }
//
//        return maxHeap.stream().mapToInt(Integer::intValue).sum();
//    }

    public static int minimumSumAfterOperations(int [] arr, int k){
        int sum=0;
        int length = arr.length;

        PriorityQueue<Integer> queue = new PriorityQueue<>(Collections.reverseOrder());

        for(int i=0; i<length; i++){
            queue.add(arr[i]); }

        while(!queue.isEmpty() && k>0){
            double maxElement = queue.poll();

            queue.add((int)Math.ceil(maxElement/2));

            k--;
        }

        for(Integer number: queue){
            System.out.println("Queue is:" +number);
            sum+=number;
        }

        return sum;
    }
}
