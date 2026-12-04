package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

/**
 * https://www.youtube.com/watch?v=2XTXL7a6ItI
 *
 * LeetCode 222:
 */
public class CountNodesInCBTInLessThanO_n_ {
    public static void main(String[] args) {
        Integer array[] = {1,2,3,4,5,6,null};
        Node root =  ConstructBinaryTreeFromArray.constructTree(array, 0);
      int count =   countNodesInOptimizedWayForCBT(root);
        System.out.println("total Count of CBT  = "+count);
    }

    static int countNodesInOptimizedWayForCBT(Node root )
    {
        if (root == null)
            return 0;

        int leftHeight  = leftHeight(root.left);
        int rightHeight = rightHeight(root.right);

        if(leftHeight == rightHeight) // Perfect Binary Tree
        {
            return (int)(Math.pow(2, leftHeight)-1);
        }

        return countNodesInOptimizedWayForCBT(root.left) + countNodesInOptimizedWayForCBT(root.right) +1;
    }

    private static int leftHeight(Node root) {
        Node temp = root;
        int height = 1;
        while (temp != null)
        {
            temp = temp.left;
            height++;
        }
        return height;
    }

    private static int rightHeight(Node root) {
        Node temp = root;
        int height = 1;
        while (temp != null)
        {
            temp = temp.right;
            height++;
        }
        return height;
    }
}
