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
        splitter = new boolean[len - 1];
        dfs(s, len - 1, 0, 0);

        return answer;
    }
    List<List<String>> answer;
    boolean[] splitter;
    void dfs (String s, int n, int idx, int start) {
        if (idx == n) {
            List<String> result = new ArrayList<>();
            int prev = 0;
            for (int i = 0; i < n; i++) {
                if (splitter[i]) {
                    if (isPalindrome(s, prev, i)) {
                        result.add(s.substring(prev, i + 1));
                        prev = i + 1;
                    }
                }
            }
            if (isPalindrome(s, prev, n)) {
                result.add(s.substring(prev));
                prev = n;
            }
            if (prev == n) {
                answer.add(result);
            }
            return;
        }

        for (int i = start; i < n; i++) {
            dfs(s, n, idx + 1, start + 1);
            splitter[i] = true;
            dfs(s, n, idx + 1, start + 1);
            splitter[i] = false;
        }
    }

    boolean isPalindrome(String s, int start, int end) {
        int n = (end - start) / 2;
        for (int i = 0; i <= n; i++) {
            if (s.charAt(start + i) != s.charAt(end - i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
//        s.partition("aab");
        s.partition("bb");
    }
}