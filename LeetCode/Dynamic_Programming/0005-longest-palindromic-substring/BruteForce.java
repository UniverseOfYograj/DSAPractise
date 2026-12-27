// LeetCode 5. Longest Palindromic Substring (Medium)
// Status: 144/145 test cases passed (TLE) | Time: O(n^3) | Space: O(n)
class Solution {
    public boolean isPalindrome(String str){
        int left=0,right=str.length()-1;

        while(left<=right){
            if(str.charAt(left++)!=str.charAt(right--))return false;
        }
        return true;
    }
    public String longestPalindrome(String s) {  if(s.length()==1)return s; 
          
        int n=s.length();
           String ans="";
           int max=0;

        for(int i=0;i<n;i++){
            String str="";
            for(int j=i;j<n;j++){
                str+=s.charAt(j);
             if(isPalindrome(str) && str.length()>max){
              max=str.length();
              ans=str;
             }
            }
        }
        return ans;
    }
}
