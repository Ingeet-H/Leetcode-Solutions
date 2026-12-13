class Solution {
    public String replaceDigits(String s) {
        char[] a = s.toCharArray();
        for(int i = 1;i<s.length();i+=2){
            a[i] = shift(a[i-1],a[i]);
        }
        return new String(a);
    }
    char shift(char a,char n){
        return (char)(a+(n-'0'));
    }
}