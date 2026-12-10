class Solution {
    public boolean canMeasureWater(int x, int y, int target) {
         return target <= x + y && target % gcd(x, y) == 0;
    }
    int gcd(int a,int b){
        if(a==0) return b;
        return gcd(b%a,a);
    }
}