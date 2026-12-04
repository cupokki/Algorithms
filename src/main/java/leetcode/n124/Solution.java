package leetcode.n124;

import java.util.*;

public class Solution {

    // Definition for a binary tree node.
    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public int maxPathSum(TreeNode root) {
        /**
         * answer: 경로 상 노드의 val 합
         * 경로: 노드를 한번씩만 거친다. 반드시 루트를 통과할 필요는 없다.

         노드를 기준으로 자식 노드의 모든 경로 합을 구한다.

         turnNode: 경로상 꺾이는 지점, 새로운 루트
         sum(node:TreeNode): real root부터 node까지 val 합
         Max(sum(a) + sum(b) - sum(turnNode) * 2);

         => 모든 노드의 root 까지 sum(i)를 구한다.
         => 모든 노드를 순회하며 i = turnNode로 지정, 위 모든 노드 노드와 비교..? 하
         */

        Map<TreeNode, Integer> memo = new HashMap<>();
        memo.put(root, 0);

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            TreeNode parent = q.poll();
            TreeNode left = parent.left;
            TreeNode right = parent.right;

            if (left != null) {
                memo.put(left, left.val + memo.get(parent));
                q.offer(left);
            }

            if (right != null) {
                memo.put(right, right.val + memo.get(parent));
                q.offer(right);
            }
        }
        int answer = 0;

        for (Map.Entry<TreeNode, Integer> entry : memo.entrySet()) {
//            TreeNode
        }

        return answer;
    }
}