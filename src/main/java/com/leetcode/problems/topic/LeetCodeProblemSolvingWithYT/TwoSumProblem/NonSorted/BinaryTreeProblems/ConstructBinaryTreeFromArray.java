package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

public class ConstructBinaryTreeFromArray {

    public static Node constructTree(Integer[] arr, int i) {

        if (i >= arr.length) {
            return null;
        }
        Node root = new Node();
        if(null != arr[i]) {
            root.data = arr[i];
            root.left = constructTree(arr, 2 * i + 1);
            root.right = constructTree(arr, 2 * i + 2);
        }
        return arr[i] == null ? null : root;
    }

    // Inorder traversal
    static void inorder(Node root) {
        if (root == null) return;

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        Integer[] arr = {1, 2, 3, 4, 5, 6, 7};

        Node root = constructTree(arr, 0);

        inorder(root);
    }
}
