class Solution {
    public boolean isPalindrome(String s) {
        String t = s.toLowerCase().replaceAll("[^a-z0-9]", "");        
        String rev = "";
        for(int i=t.length()-1;i>=0;i--){
            rev+=t.charAt(i);
        }
        if(t.equals(rev)){
            return true;
        }
        return false;
    }
}