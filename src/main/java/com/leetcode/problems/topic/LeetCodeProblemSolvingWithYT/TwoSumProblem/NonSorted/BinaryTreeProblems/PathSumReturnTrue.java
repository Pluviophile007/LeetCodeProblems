package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * https://www.youtube.com/watch?v=eoyO8hOkPNs&list=PLpIkg8OmuX-K23LhcamOcDlTBisiNJy5E&index=11
 * LeetCode 112
 */
public class PathSumReturnTrue {
    private static List<List<Integer>> results = new ArrayList<>();

    public static void main(String[] args) {
        // Given target: 22 need find out who will suffice this target
        // Find a path which sums up target:
        //
        Integer array[] = {5,4 ,8,11, null,  13, 4, 7, 2, null, null, null, null, 5, 1};

        Node root =  ConstructBinaryTreeFromArray.constructTree(array, 0);
//        pathSum(root, result, 0);
        boolean result = pathSumExplain(root, 22);
        System.out.println("Results are :: "+result);
    }

    private static boolean pathSum(Node root, List<Integer> result, int sum, int target) {
        if (root == null)
            return false;

        sum = sum+ root.data;
        result.add(root.data);

        if (root.left == null && root.right == null ) {
            if (sum == target) {
//                results.add(result.stream().collect(Collectors.toUnmodifiableList()));
                return true;
            }
            return false;
        }

        boolean left = pathSum(root.left, result, sum, target);
        boolean right = pathSum(root.right, result, sum, target);
        return left || right;
    }


    private  static  boolean pathSumExplain(Node root, int target)
    {
        int sum  = 0;
        List<Integer> tempResult = new ArrayList<>();
        return pathSum(root, tempResult, sum, target);
    }
}
