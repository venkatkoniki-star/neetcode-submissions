class Solution {
    int maxLength = 0;
    int start = 0;
    public String longestPalindrome(String s) {
        for(int i =0;i<s.length();i++){
            //for odd palindromic substring
            expand(s,i,i);
            //for even palindromic substring cause even palindromic substrings have 2 centre points
            expand(s,i,i+1);
        }

        return s.substring(start,start+maxLength);
    }
    private void expand(String s , int left , int right){
        while(left >= 0 && right < s.length() && (s.charAt(left) == s.charAt(right))){
            left--;
            right++;
        }
        int length = right - left - 1;
        if(length > maxLength){
            maxLength = length;
            start = left + 1;
        }
    }

}
