package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * https://www.youtube.com/watch?v=eoyO8hOkPNs&list=PLpIkg8OmuX-K23LhcamOcDlTBisiNJy5E&index=11
 * LeetCode 113
 */
public class PathSum2 {
    private static List<List<Integer>> results = new ArrayList<>();

    public static void main(String[] args) {
        // Given target: 22 need find out who will suffice this target
        // Find a path which sums up target:
        //
        Integer array[] = {5,4 ,8,11, null,  13, 4, 7, 2, null, null, null, null, 5, 1};

        Node root =  ConstructBinaryTreeFromArray.constructTree(array, 0);
//        pathSum(root, result, 0);
        pathSumExplain(root, 22);
        System.out.println("Results are :: "+results);
    }

    private static void pathSum(Node root, List<Integer> result, int sum, int target) {
        if (root == null)
            return ;

        sum = sum+ root.data;
        result.add(root.data);

        if (root.left == null && root.right == null ) {
            if (sum == target) {
                results.add(result.stream().collect(Collectors.toUnmodifiableList()));
            }
                result.removeLast();
            return;
        }

        pathSum(root.left, result, sum, target);
        pathSum(root.right, result, sum, target);
        result.removeLast();
    }


    private  static  void pathSumExplain(Node root, int target)
    {
        int sum  = 0;
        List<Integer> tempResult = new ArrayList<>();
        pathSum(root, tempResult, sum, target);
    }
}
