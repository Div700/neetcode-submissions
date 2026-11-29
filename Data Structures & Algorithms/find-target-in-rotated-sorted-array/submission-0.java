class Solution {
    public int search(int[] nums, int target) 
    {
        int right = nums.length - 1;
        int left = 0;
        while(right >= left) {
            int mid = (left+right)/2;
            if(nums[mid] == target) return mid;
            if(nums[mid]<nums[right]) {
                // right side is guaranteed sorted
                if((target > nums[mid]) && target <= nums[right]) {
                    left = left + 1;
                }
                else {
                    right = mid - 1;
                }
            }
            else {
                //left side is guaranteed sorted
                if((target < nums[mid]) && target>=nums[left]) {
                    right = mid-1;
                }
                else {
                    left = left + 1;
                }
            }
        }
        return -1;
    }
}
