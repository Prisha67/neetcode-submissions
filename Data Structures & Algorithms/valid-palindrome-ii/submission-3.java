class Solution {
    public boolean validPalindrome(String s) {
        int len = s.length();
        int l = 0 ; int r = len - 1 ;

        while (l<r){
            if (s.charAt(l)!=s.charAt(r)){
               return isPalindrome(s.substring(0,l) + s.substring(l+1)) || isPalindrome(s.substring(0,r) + s.substring(r+1)) ;
            }
            r--;
            l++;
        }
        return true;
    }

    public boolean isPalindrome(String s){
        int l = 0 ; int r = s.length() - 1 ;
        while (l<r){
            if (s.charAt(l)!=s.charAt(r)){
                return false;
               
            }
             l++;
                r--;
        }
        return true;
    }
}