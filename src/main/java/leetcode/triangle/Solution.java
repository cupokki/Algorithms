package leetcode.triangle;

import java.util.*;

public class Solution {
    // 0부터 i행까지 내려간 경로의 요소의 합 최솟값을 구한다.

    public int minimumTotal(List<List<Integer>> triangle) {
        int answer = Integer.MAX_VALUE;

        int n = triangle.size();
        int m = triangle.get(n - 1).size();

        memo = new int[n][];

        for (int i = 0; i < n; i++) {
            memo[i] = new int[i + 1];
            Arrays.fill(memo[i], Integer.MAX_VALUE);
        }

        memo[0][0] = triangle.get(0).get(0);

        for (int i = 1; i < n; i++) {
            memo[i][0] = memo[i - 1][0] +  triangle.get(i).get(0);
            memo[i][i] = memo[i - 1][i - 1] + triangle.get(i).get(i);
        }

        for (int c = 0; c < m; c++) {
            answer = Math.min(getMinimum(triangle, n - 1, c), answer);
        }

        return answer;
    }
    int[][] memo; // r행 높이의 삼각형의 c번째 요소까지 최솟값
    int getMinimum(List<List<Integer>> triangle, int r, int c) {
        int current = triangle.get(r).get(c);
        if (memo[r][c] != Integer.MAX_VALUE) {
            return memo[r][c];
        }

        memo[r][c] = Math.min(
                getMinimum(triangle, r - 1, c - 1) + current,
                getMinimum(triangle, r - 1, c) + current
        );

        return memo[r][c];
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        List<List<Integer>> input = List.of(
                List.of(2),
                List.of(3, 4),
                List.of(6, 5, 7),
                List.of(4, 1, 8, 3)
        );
        System.out.println(s.minimumTotal(input));
    }
}
