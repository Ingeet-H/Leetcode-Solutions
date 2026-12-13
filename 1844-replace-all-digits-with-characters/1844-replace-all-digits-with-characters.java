class Solution {
    public String replaceDigits(String s) {
        StringBuilder w = new StringBuilder();
        for(int i = 0;i<s.length();i++){
            if(i%2==0)
            w.append(s.charAt(i));
            else{
                char ans = shift(s.charAt(i-1),s.charAt(i));
                w.append(ans);
            }
        }
        return w.toString();
    }
    char shift(char a,char n){
        return (char)(a+(n-'0'));
    }
}