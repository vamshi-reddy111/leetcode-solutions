class Solution {
    public boolean isPrefixString(String s, String[] words) {

        String str = "";

        for(String k : words) {

            str = str + k;

            if(str.equals(s)) {
                return true;
            }

            if(str.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}