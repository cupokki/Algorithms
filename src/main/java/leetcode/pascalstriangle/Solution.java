package leetcode.pascalstriangle;

import java.util.*;

class Solution {
    // 1 <= numRows <= 30
    public List<List<Integer>> generate(int numRows) {
        int[][] table = new int[numRows][];

        for (int i = 0; i < numRows; i++) {
            table[i] = new int[i + 1];
            table[i][i] = 1;
            table[i][0] = 1;
        }

        for (int i = 1; i < numRows; i++) {
            for (int j = 1; j < i; j++) {
                table[i][j] = table[i - 1][j] + table[i - 1][j - 1];
            }
        }

        List<List<Integer>> answer = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            answer.add(row);
            for (int j = 0; j <= i; j++) {
                row.add(table[i][j]);
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        sol.generate(5);

        sol.generate(1);
    }
}