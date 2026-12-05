class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int[] l1 = new int[1001];
        int[] l2 = new int[1001];
        for (int x : nums1) l1[x]++;
        for (int x : nums2) l2[x]++;

        int[] res = new int[Math.min(nums1.length, nums2.length)];
        int j = 0;
        for (int i = 0; i < l1.length; i++) {
            int times = Math.min(l1[i], l2[i]);
            for (int k = 0; k < times; k++) {
                res[j++] = i;
            }
        }
        return java.util.Arrays.copyOfRange(res, 0, j);
    }
}