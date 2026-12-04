package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

/**
 * Hard level code :-> LeetCode 124
 */
public class BinaryTreeMaxPathSum {
    public static void main(String[] args) {
        Integer[] tree  = {1,2,3,4,5,6};
        Node root =  ConstructBinaryTreeFromArray.constructTree(tree, 0);
        System.out.println(maxSum(root) + " and actual result is "+ maxSum);


    }
    static int maxSum = Integer.MIN_VALUE;
    static  int maxSum(Node root)
    {
        if (root == null)
        {
            return  0;
        }

        int leftSum = maxSum(root.left);
        int rightSum = maxSum(root.right);

        int below_root_we_found_max = leftSum + rightSum + root.data; //We are not going above root
        int any_one_of_child_tree_max = Math.max (leftSum, rightSum) + root.data;
        int only_root_giving_max = root.data;

        maxSum = maxAmong(maxSum, below_root_we_found_max, any_one_of_child_tree_max, only_root_giving_max);

        return Math.max(any_one_of_child_tree_max, only_root_giving_max);
    }

    private static int maxAmong(int maxSum, int belowRootWeFoundMax, int anyOneOfChildTreeMax, int onlyRootGivingMax) {
        int maxofAB = Math.max(belowRootWeFoundMax, anyOneOfChildTreeMax);
        int maxOfABC = Math.max(maxofAB, onlyRootGivingMax);
        int maxSumLocal = Math.max(maxSum, maxOfABC);
        return maxSumLocal;
    }
}
