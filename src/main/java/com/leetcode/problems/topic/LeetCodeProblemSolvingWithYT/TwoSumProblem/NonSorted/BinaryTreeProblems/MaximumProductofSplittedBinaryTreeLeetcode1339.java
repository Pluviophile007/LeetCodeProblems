package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

public class MaximumProductofSplittedBinaryTreeLeetcode1339 {
    public static void main(String[] args) {
        Integer[] tree  = {1,2,3,4,5,6};
        Node root =  ConstructBinaryTreeFromArray.constructTree(tree, 0);
        System.out.println(maxProduct(root));
    }

    static int totalSum(Node root)
    {
        if(root == null)
            return 0;

        int leftSubTreeSum = totalSum(root.left);
        int rightSubTreeSum = totalSum(root.right);
        return root.data+ leftSubTreeSum + rightSubTreeSum;
    }


    static int find(Node root)
    {
        if (root == null)
            return 0;

        int leftSubTree = find(root.left);
        int rightSubTree = find(root.right);

        int subTreeSum = root.data + leftSubTree + rightSubTree;  // S1
        //s2 = TotalSum - s1
        int remainingSum  = sum  - subTreeSum;

        maxP = Math.max(maxP, subTreeSum * remainingSum);


        return subTreeSum;
    }
    static  int maxP = 0;
    static  int sum = 0;
    static  int maxProduct(Node root)
    {

        // Total Sum of the og tree
        sum = totalSum(root);
        find(root); /// Products
        return maxP;
    }
}
