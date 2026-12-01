package leetcode.besttimetobuytosellstock;

import java.util.*;

public class Solution {
    /*
    prices[i]는 i번째날 주식의 가격
    어떤날에 주식 하나를 사고, 미래의 다른날에 주식을 팔아 수익을 최대화한다.
    return: 거래로 얻을 수 있는 최대 수익, 수익을 얻을 수 없다면 0을 출력
    */
    public int maxProfit(int[] prices) {
        int n = prices.length;

        int min = prices[0];

        int answer = 0;
        for (int i = 1; i < n; i++) {
            answer = Math.max(answer, prices[i] - min);
            min = Math.min(min, prices[i]);
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.maxProfit(new int[]{7,1,5,3,6,4}));
        System.out.println(s.maxProfit(new int[]{7,6,4,3,1}));
        System.out.println(s.maxProfit(new int[]{1, 2}));
    }
}