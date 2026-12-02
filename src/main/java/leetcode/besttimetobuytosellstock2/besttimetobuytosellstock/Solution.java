package leetcode.besttimetobuytosellstock2.besttimetobuytosellstock;

public class Solution {
    /*
    - 하루에 한번 주식을 사거나 팔 수 있으며, 보유한 주식은 한주를 넘기지 않는다.
    - 같은날 팔고 사는것이 가능한다.
    얻을 수 있는 최대 수익을 구하라.
    */
    public int maxProfit(int[] prices) {
        int answer = 0;
        int n = prices.length;

        int buyPrice = prices[0];
        for (int i = 1; i < n; i++) {
            if (buyPrice < prices[i]) {
                answer += prices[i] - buyPrice; // selling
            }
            buyPrice = prices[i];
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.maxProfit(new int[]{7,1,5,3,6,4}));
        System.out.println(s.maxProfit(new int[]{1, 2, 3, 4, 5}));
        System.out.println(s.maxProfit(new int[]{7,6,4,3,1}));
    }
}