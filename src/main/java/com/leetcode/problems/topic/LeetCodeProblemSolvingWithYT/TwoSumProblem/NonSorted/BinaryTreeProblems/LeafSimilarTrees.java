package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

/**
 * https://www.youtube.com/watch?v=rlWJlXQNt0Q&list=PLpIkg8OmuX-K23LhcamOcDlTBisiNJy5E&index=15
 * 2 trees and their leaf sequence should be in same order
 */
public class LeafSimilarTrees {
    public static void main(String[] args) {
        
        Node root1, root2;
        Integer array1[] =  {3,5,1,6,2,9, 8, null, null, 7, 4};
        Integer array2[] = {3,5,1,6,7,4, 2, null, null,null, null, null, null, 9, 8};
         root1 =  ConstructBinaryTreeFromArray.constructTree(array1, 0);
         root2 =  ConstructBinaryTreeFromArray.constructTree(array2, 0);
        System.out.println(leafSimilar(root1, root2));
    }

    private static boolean leafSimilar(Node root1, Node root2) {
        StringBuilder s1 = new StringBuilder();
        inOrderTraversal(root1, s1);
        StringBuilder s2 = new StringBuilder();
        inOrderTraversal(root2, s2);

        return String.valueOf(s1).equals(String.valueOf(s2));

    }

    public  static  void inOrderTraversal(Node root, StringBuilder str)
    {
        if(root == null)
        {
            return;
        }

        if (root.left == null && root.right == null)
        {
            str.append(root.data);
            return;
        }

        inOrderTraversal(root.left, str);
        inOrderTraversal(root.right, str);
    }


}
