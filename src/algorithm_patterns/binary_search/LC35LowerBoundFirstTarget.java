package algorithm_patterns.binary_search;

public class LC35LowerBoundFirstTarget {
    public int searchInsert(int[] nums, int target) {
        int left =0, right = nums.length - 1;
        while (left <=right) {
            // Check the middle element.

            int mid = left + (right - left) /2;
            // If we find the target, return its index.
            if (nums[mid] == target) return mid;
            // If nums[mid] is smaller, search the right half.
            if (nums[mid]< target) left = mid+1;
            // If nums[mid] is larger, search the left half.
            else return right = mid-1;
        }
        return left;
    }
}
