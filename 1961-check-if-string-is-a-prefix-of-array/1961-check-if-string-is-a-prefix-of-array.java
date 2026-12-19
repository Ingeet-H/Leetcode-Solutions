class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int x = 0;
        String p = "";
        while(p.length()<=s.length()&&x<words.length){
            p = p + words[x++];
            if(p.equals(s))
            return true;
        }
        return false;
    }
}