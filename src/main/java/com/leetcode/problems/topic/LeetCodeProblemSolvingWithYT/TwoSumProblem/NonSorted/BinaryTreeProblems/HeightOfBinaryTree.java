package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

import static java.lang.Math.max;

public class HeightOfBinaryTree {
    public static void main(String[] args) {

        Integer array[] = {3, 5, 1, 6, 2 , 0 , 8 , null, null, 7 , 4};
        Node root =  ConstructBinaryTreeFromArray.constructTree(array, 0);
        System.out.println("Total Heights of Binary Tree =>"+ heightOfTree(root));
    }



    static int heightOfTree(Node root)
    {
        if (root == null)
            return 0;

        int leftHeight = heightOfTree(root.left);

        int rightHeight = heightOfTree(root.right);

        return  1+ max(leftHeight, rightHeight);
    }
}
