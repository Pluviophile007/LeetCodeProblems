package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.lang.Math.max;

public class FindLeavesOfBinaryTree {
    public static void main(String[] args) {
        Integer array[] = {1,2,3,4,5};
        Node root =  ConstructBinaryTreeFromArray.constructTree(array, 0);
        Map<Integer, List<Integer>> store = new HashMap<>();
        heightOfTree(root, store);
        System.out.println(store);
    }


    static int heightOfTree(Node root, Map<Integer, List<Integer>> store)
    {
        if (root == null)
            return 0;

        int leftHeight = heightOfTree(root.left, store);

        int rightHeight = heightOfTree(root.right, store);

        int height = 1+ max(leftHeight, rightHeight);
        if(store.containsKey(height))
        {
         store.get(height).add(root.data);
        }
        else {
            List<Integer> list = new ArrayList<>();
            list.add(root.data);
            store.put(height,list );
        }
            return height;
    }
}
