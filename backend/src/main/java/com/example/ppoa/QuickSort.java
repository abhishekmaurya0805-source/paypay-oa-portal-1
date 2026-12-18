package com.example.ppoa;

/** PP-022: in-place quicksort. */
public final class QuickSort {
    private QuickSort() {}

    /** Sorts the array in place. Average O(n log n), worst O(n^2). */
    public static void solve(int[] nums) {
        sort(nums, 0, nums.length - 1);
    }

    private static void sort(int[] nums, int low, int high) {
        if (low >= high) {
            return; // 0 or 1 element is already sorted
        }
        int pivotIndex = partition(nums, low, high);
        sort(nums, low, pivotIndex - 1);
        sort(nums, pivotIndex + 1, high);
    }

    /** Lomuto partition: last element is the pivot; smaller values are moved to the left side. */
    private static int partition(int[] nums, int low, int high) {
        int pivot = nums[high];
        int boundary = low; // everything before boundary is < pivot
        for (int i = low; i < high; i++) {
            if (nums[i] < pivot) {
                swap(nums, i, boundary);
                boundary++;
            }
        }
        swap(nums, boundary, high); // put pivot in its final place
        return boundary;
    }

    private static void swap(int[] nums, int a, int b) {
        int tmp = nums[a];
        nums[a] = nums[b];
        nums[b] = tmp;
    }

    /** Simple selection sort for comparison. O(n^2). */
    public static void bruteForce(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int smallest = i;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] < nums[smallest]) {
                    smallest = j;
                }
            }
            swap(nums, i, smallest);
        }
    }
}
