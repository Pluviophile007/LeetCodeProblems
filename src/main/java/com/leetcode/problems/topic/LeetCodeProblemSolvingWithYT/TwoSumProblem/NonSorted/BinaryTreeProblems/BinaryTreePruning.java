package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

import com.leetcode.problems.topic.tree.TreeTraversals;


/**
 * LeetCode #814
 * https://www.youtube.com/watch?v=bzQIbtlnBW0&list=PLpIkg8OmuX-K23LhcamOcDlTBisiNJy5E&index=9
 */
public class BinaryTreePruning {
    public static void main(String[] args) {

//        Integer array[] = {1, null, 0, null, null,  0, 1};
        Integer array[] = {1, 1, 0, 1, 1,  0, 1, 0};

        Node root =  ConstructBinaryTreeFromArray.constructTree(array, 0);
        pruning(root);
        // Please  check if  breaks when only 1 node as 0 or 1:->
        //
        System.out.println(root);
        preOrder(root);
    }

    private static Node pruning(Node root) {

        if(root == null)
        {
          return null;
        }

        root.left = pruning(root.left);
        root.right = pruning(root.right);

        if(null == root.left && null == root.right && root.data == 0)
        {
            return null;
        }

        return root;
    }

    public static void preOrder(Node root) {

        if (root == null)
            return;
        System.out.print(root.data+" ");
        preOrder(root.left);
        preOrder(root.right);
    }

}
