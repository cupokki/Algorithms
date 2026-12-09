package leetcode.n131;

import java.util.*;

public class Solution {
    /*
    소문자 영문 문자열 s가 주어질때, 팰린드롬 부분 문자열을 모두 출력하라.
    s는 최대 16길이의 문자열
    */
    public List<List<String>> partition(String s) {
        int len = s.length();
        answer = new ArrayList<>();
        spliter = new boolean[len];
        dfs(s, len, 0, 0);

        return answer;
    }
    List<List<String>> answer;
    boolean[] spliter;
    void dfs (String s, int n, int idx, int start) {
        if (idx == n) {
            List<String> result = new ArrayList<>();
            int prev = 0;
            for (int i = 1; i <= n; i++) {
                if (spliter[i - 1]) {
                    if (isPalindrome(s, prev, i)) {
                        result.add(s.substring(prev, i));
                        prev = i;
                    }
                }
            }
            if (prev != n && isPalindrome(s, prev, n - 1)) {
                result.add(s.substring(prev, n - 1));
            }
            answer.add(result);
            return;
        }

        for (int i = start; i < n; i++) {
            spliter[idx] = true;
            dfs(s, n, idx + 1, start + 1);
            spliter[idx] = false;

        }
    }

    boolean isPalindrome(String s, int start, int end) {
        int n = (end - start) / 2;
        for (int i = 0; i < n; i++) {
            if (s.charAt(start + i) != s.charAt(end - i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        s.partition("aab");
    }
}