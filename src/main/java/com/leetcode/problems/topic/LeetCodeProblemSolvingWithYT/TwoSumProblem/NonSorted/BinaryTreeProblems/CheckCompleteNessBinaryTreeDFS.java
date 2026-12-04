package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

//https://www.youtube.com/watch?v=5zyG8Nw9V78&list=PLpIkg8OmuX-K23LhcamOcDlTBisiNJy5E&index=6
// Leetcode 958
public class CheckCompleteNessBinaryTreeDFS {

    static  int count = 0;
    public static void main(String[] args) {
        Integer []binaryTree = {1,2,3,4,5,null,6};
        Node root = ConstructBinaryTreeFromArray.constructTree(binaryTree, 0);
//        myBasicSolution(root, binaryTree);

        System.out.println(codeWithMkSolution(root));


    }

    private static boolean codeWithMkSolution(Node root) {
        // codewithmksoln
        int count = countBinaryTreeNodes(root);
        int i = 1;
        return dfs(root, i, count);
    }

    private static boolean dfs(Node root, int index, int totalNodes) {
        if (root == null)
            return true;

        if(index > totalNodes)
            return false;

        return dfs(root.left, 2*index, totalNodes) && dfs(root.right, (2*index)+1, totalNodes);
    }

    private static int countBinaryTreeNodes(Node root) {
        if (root == null)
        {
            return 0;
        }

        return 1 + countBinaryTreeNodes(root.left) + countBinaryTreeNodes(root.right);
    }

    private static void myBasicSolution(Node root, Integer[] binaryTree) {
        mySolutionByPreOrder(root);
        // When tree is not complete then total index != number of nodes count
        System.out.println("Total Number of count = "+count);
        if (count != binaryTree.length)
            System.out.println("Not a complete binary tree");
    }


    static void mySolutionByPreOrder(Node root)
    {
        preOrderTraversalforCompleteness(root);
    }

    private static void preOrderTraversalforCompleteness(Node root) {

        if(root == null)
        {
            return;
        }

        count++;

        System.out.println(root.data);
        preOrderTraversalforCompleteness(root.left);

        preOrderTraversalforCompleteness(root.right);
    }
}
