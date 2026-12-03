package leetcode.besttimetobuytosellstock3;

import java.util.*;

public class Solution {
    /**
     * 거래를 최대 두번 할 수 있다.
     * 주식을 사기 전에 팔아야한다.
     */
    public int maxProfit(int[] prices) {
        // int answer = 0;

        // int n = prices.length;
        // int min = prices[0];

        // PriorityQueue<Integer> pq = new PriorityQueue<>();
        // pq.offer(0);
        // for (int i = 0; i < n; i++) {
        //     if (prices[i] - min > pq.peek()) {
        //         pq.offer(prices[i] - min);
        //         if (pq.size() > 2) pq.poll();
        //         min = prices[i];
        //     }
        //     min = Math.min(prices[i], min);

        // }
        // answer = 0;
        // while (!pq.isEmpty()) {
        //     answer += pq.poll();
        // }

        // return answer;

        int answer = 0;

        int n = prices.length;
        int[] dpA = new int[n]; // 0부터 i 까지 최댓값 기록
        int[] dpB = new int[n]; // i부터 n 까지 최댓값 기록

        int min = prices[0];
        for (int i = 1; i < n; i++) {
            dpA[i] = dpA[i - 1];
            if (prices[i] > min) {
                dpA[i] = Math.max(dpA[i], prices[i] - min);
            }
            min = Math.min(min, prices[i]);
        }

        int max = prices[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            dpB[i] = dpB[i + 1];
            if (max > prices[i]) {
                dpB[i] = Math.max(dpB[i], max - prices[i]);
            }
            max = Math.max(max, prices[i]);
        }


        for (int i = 0; i < n; i++) {
            answer = Math.max(dpA[i] + dpB[i], answer);
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.maxProfit(new int[]{3,3,5,0,0,3,1,4})); // 6
        System.out.println(s.maxProfit(new int[]{1, 2, 3, 4, 5})); // 4
        System.out.println(s.maxProfit(new int[]{7,6,4,3,1})); // 0
    }
}