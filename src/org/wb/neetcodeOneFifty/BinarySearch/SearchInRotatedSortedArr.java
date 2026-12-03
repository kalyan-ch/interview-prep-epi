package org.wb.neetcodeOneFifty.BinarySearch;

public class SearchInRotatedSortedArr {
    public static void main(String[] args) {
        int[] nums = {11, 15, 17, 2, 4, 5, 8, 10};
        System.out.println(search(nums, 4));
        int[] nums2 = {4,5,6,7,0,1,2};
        System.out.println(search(nums2, 0));
    }

    public static int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = (right + left) / 2;

            if (target == nums[mid]) {
                return mid;
            }

            // left sorted portion
            if(nums[left] <= nums[mid]) {
                if (target > nums[mid] || target < nums[left]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            // right sorted portion
            } else {
                if (target < nums[mid] || target > nums[right]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
        }

        return -1;
    }
}
