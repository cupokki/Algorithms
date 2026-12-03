package leetcode.longestpalindromicsubstring;

public class Solution {

    /*
    가장 긴 펠린드롬 부분 문자열을 찾아낸다.

    1 <= s.length <= 1000
     */

    public String longestPalindrome(String s) {

        int len = s.length();
        String answer = "";
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < i; j++) {
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        //bab
        System.out.println(sol.longestPalindrome("babad"));

        //bb
        System.out.println(sol.longestPalindrome("cbbd"));
    }
}

