class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int partitionSize = (nums1.length + nums2.length + 1) / 2;
        /*the search space is from to high, where high is the maximum no of
        elements that can be taken from the lowest size array (referring to arr1) in
        the left side partition of the final sorted array
        */
        if (nums1.length < nums2.length) {
            return performBinarySearch(nums1, nums2, partitionSize);
        } else {
            return performBinarySearch(nums2, nums1, partitionSize);
        }
    }

    double performBinarySearch(int[] arr1, int[] arr2, int partitionSize) {
        int low = 0;
        int l1, l2, r1, r2;
        int high = Math.min(arr1.length, partitionSize);
        while (high >= low) {
            int mid1 = (low + high) / 2; // represents no of elements taken from array 1
            int mid2 = partitionSize - mid1;
            l1 = mid1 == 0 ? Integer.MIN_VALUE : arr1[mid1 - 1];
            l2 = mid2 == 0 ? Integer.MIN_VALUE : arr2[mid2 - 1];
            r1 = mid1 == arr1.length ? Integer.MAX_VALUE : arr1[mid1];
            r2 = mid2 == arr2.length ? Integer.MAX_VALUE : arr2[mid2];

            if ((l1 <= r2) && (l2 <= r1)) {
                if ((arr1.length + arr2.length) % 2 == 0) {
                    return (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
                } else {
                    return Math.max(l1, l2);
                }
            } else if (l2 > r1) {
                // we should take more elements from arr1 (more than mid1 elements)
                low = mid1 + 1;
            } else {
                high = mid1 - 1;
            }
        }
        return -1;
    }
}
