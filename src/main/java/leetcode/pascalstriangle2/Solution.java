package leetcode.pascalstriangle2;

import java.util.*;

public class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> prev = new ArrayList<>();
        prev.add(1);

        for (int i = 1; i <= rowIndex; i++) {
            List<Integer> current = new ArrayList<>();
            current.add(1);
            for (int j = 1; j < i; j++) {
                current.add(prev.get(j) + prev.get(j - 1));
            }
            current.add(1);
            prev = current;
        }

        List<Integer> answer = prev;
        return answer;
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        // 1, 3, 3, 1
        s.getRow(3);
    }
}