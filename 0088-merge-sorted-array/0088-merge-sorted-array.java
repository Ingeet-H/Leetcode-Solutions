class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] merge = new int[m+n];
        int left = 0,right = 0,k = 0;
        while(left<m && right<n){
            if(nums1[left]<nums2[right])
            merge[k++] = nums1[left++];
            else
            merge[k++] = nums2[right++];
        }
        while(left<m)
        merge[k++] = nums1[left++];
        while(right<n)
        merge[k++] = nums2[right++];
        for(int i = 0;i<m+n;i++)
        nums1[i] = merge[i];
    }
}