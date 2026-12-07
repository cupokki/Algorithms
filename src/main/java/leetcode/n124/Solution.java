package leetcode.n124;

import java.util.*;

public class Solution {

    // Definition for a binary tree node.
    public static class TreeNode {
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
         => 모든 노드를 순회하며 i = turnNode로 지정, 위 모든 노드 노드와 비교..?
         */


        int answer = Integer.MIN_VALUE;

        memo = new HashMap<>();

        Queue<TreeNode> q = new LinkedList<>();

        q.offer(root);

//        while (!q.isEmpty()) {
//            TreeNode current = q.poll();
//            TreeNode left = current.left;
//            TreeNode right = current.right;
//
//            int a = 0, b = 0;
//
//            if (left != null) {
//                a = getMaxChildPath(left);
//                q.offer(left);
//            }
//
//            if (right != null) {
//                b = getMaxChildPath(right);
//                q.offer(right);
//            }
//
//            answer = Math.max(answer, current.val);
//            answer = Math.max(a + current.val, answer);
//            answer = Math.max(b + current.val, answer);
//            answer = Math.max(a + b + current.val, answer);
//        }
//
        result = Integer.MIN_VALUE;
        getMaxChildPath(root);
        answer = result;
        return answer;
    }

    Map<TreeNode, Integer> memo;

    int result;
    int getMaxChildPath(TreeNode parent) {
        if (memo.containsKey(parent)) {
            return memo.get(parent);
        }

        TreeNode lNode = parent.left;
        TreeNode rNode = parent.right;

        int left = 0;
        int right = 0;
        if (lNode != null) {
            left = Math.max(0, getMaxChildPath(lNode));
        }

        if (rNode != null) {
            right = Math.max(0, getMaxChildPath(rNode));
        }


        int answer = parent.val;
        answer = Math.max(answer, left + parent.val);
        answer = Math.max(answer, right + parent.val);
        answer = Math.max(answer, left + right + parent.val);
        result = Math.max(answer, result);

        int singlePath = parent.val + Math.max(left, right);
        memo.put(parent, singlePath);
        return singlePath;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
//        System.out.println(sol.maxPathSum(root));
//        TreeNode root2 = initTree(Arrays.asList(1, 2, null, 3, null, 4, null, 5));
//        System.out.println(sol.maxPathSum(root2));
        TreeNode root3 = initTree(Arrays.asList(1, -2, 3));
        System.out.println(sol.maxPathSum(root3));

    }

    static TreeNode initTree(List<Integer> list) {
        if (list == null || list.isEmpty() || list.get(0) == null) {
            return null;
        }

        TreeNode root = new TreeNode(list.get(0));
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;
        while (!queue.isEmpty() && i < list.size()) {
            TreeNode current = queue.poll();

            if (list.get(i) != null) {
                current.left = new TreeNode(list.get(i));
                queue.offer(current.left);
            }
            i++;

            if (i < list.size() && list.get(i) != null) {
                current.right = new TreeNode(list.get(i));
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }
}