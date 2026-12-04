package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

public class Node {
   public Integer data;
    public Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }

    Node() {
        left = right = null;
    }
}