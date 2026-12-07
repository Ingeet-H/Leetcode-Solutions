class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int[] sorted = Arrays.copyOf(arr,arr.length);
        Arrays.sort(sorted);
        int n = 0;
        //moving distinct values to the front
        for(int i = 0;i<sorted.length;i++){
            if(i==0||sorted[i]!=sorted[i-1])
            sorted[n++] = sorted[i];
        }
        int[] rank = new int[arr.length];
        for(int i = 0;i<arr.length;i++){
            rank[i] = (binarySearch(sorted,n,arr[i]));
        }
        return rank;
    }
    int binarySearch(int[] a,int n,int target){
        //we search only till distinct values
        int l = 0, u = n-1,mid = 0;
        while(l<=u){
            mid = l + (u-l)/2;
            if(a[mid]>target)
            u = mid-1;
            else if(a[mid]<target)
            l = mid+1;
            else
            return mid+1;
        }
        return -1;
    }
}