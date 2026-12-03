class Solution {
    public String largestGoodInteger(String num) {
        for(int i = 999;i>=0;i=i-111){
           String s = String.format("%03d", i);
            if(num.contains(s)){
                return s;
            }
        }
        return "";
    }
}