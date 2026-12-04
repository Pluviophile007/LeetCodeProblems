package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

public class LowestCommonAncestorInBinaryTree {
    public static void main(String[] args) {
        // What is lowest Common Ancestor in binary tree
        // common ancestor at highest level is called lowest common ancestor
        // 2 conditions
        // Level order traversal of binary tree
        // array: [3, 5, 1, 6, 2 , 0 , 8 , null, null, 7 , 4], p = 5 q= 1
        // output is 3 as 3's left side has p =5 and right side has q =1
        //https://www.youtube.com/watch?v=Oi3_06ultic&list=PLpIkg8OmuX-K23LhcamOcDlTBisiNJy5E&index=4
        // 2nd inpur : 1,2 p=1 q=2: in this case p is the answer
        // 1- suppose we get left side and right side so common
        Integer array[] = {3, 5, 1, 6, 2 , 0 , 8 , null, null, 7 , 4};
        Node root =  ConstructBinaryTreeFromArray.constructTree(array, 0);
        Node node = lowestCommonAncestor(root, 5, 1);
        System.out.println("Lowest common ancestor = "+ node.data);
    }

    private static Node lowestCommonAncestor(Node root, int p, int q) {
        if (root == null)
            return null;

        if(root.data == p || root.data ==q)
        {
            return root;
        }
        Node leftN = lowestCommonAncestor(root.left, p, q);
        Node rightN = lowestCommonAncestor(root.right, p, q);

        if(leftN != null && rightN != null)
            return root;

        if(leftN != null)
            return leftN;

        return rightN;
    }

}
