class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
         int[] c = new int[nums1.length + nums2.length];
        System.arraycopy(nums1, 0, c, 0, nums1.length);
        System.arraycopy(nums2, 0, c, nums1.length, nums2.length);

        // sort the concatenated array
        Arrays.sort(c);

        int len = c.length;

        // if length of array is even
        if (len % 2 == 0)
            return (c[len / 2] + c[len / 2 - 1]) / 2.0;

        // if length of array is odd
        else
            return c[len / 2];
    }
}
