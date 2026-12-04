package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems.Utility;

import com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems.Node;

public class BinaryTreeUtils {

    public static int countAllNodes(Node root)
    {
        int count = 0;
//        System.out.println(count = countBinaryTreeNodes(root));
        count = countBinaryTreeNodes(root);
        return count;
    }

    static int countBinaryTreeNodes(Node root)
    {
        if (root == null)
        return 0;

        return 1+ countBinaryTreeNodes(root.left) + countBinaryTreeNodes(root.right);
    }

    public static void inOrder(Object ...obj)
    {
        if (obj.length == 0)
        {
            return;
        }
        if (obj[0] instanceof Node root)
        {

        }
    }
}
