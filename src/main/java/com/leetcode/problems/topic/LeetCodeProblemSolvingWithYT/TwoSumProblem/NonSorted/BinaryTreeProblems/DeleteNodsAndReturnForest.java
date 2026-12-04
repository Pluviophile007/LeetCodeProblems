package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.List;

/**
 * Leetcode 1110
 * Video: https://www.youtube.com/watch?v=z-pX53sYwWI&list=PLpIkg8OmuX-K23LhcamOcDlTBisiNJy5E&index=7
 */
public class DeleteNodsAndReturnForest {
    public static void main(String[] args) {

        Set<Integer> to_delete =  new HashSet<>();
        to_delete.add(5);
        to_delete.add(3);
        to_delete.add(6);
        List<Integer> result  = new ArrayList<>();
        Integer array[] = {1, 2, 3 , 4,  null,  6, 7, null, null, null,  null, 10, 11, null, null};
        Node root =  ConstructBinaryTreeFromArray.constructTree(array, 0);
        deleteHelper(root, to_delete, result);

        if (!to_delete.contains(root))
        {
            result.add(root.data);
        }
        System.out.println(result);
    }

    static  Node  deleteHelper(Node root, Set<Integer> set, List<Integer> result)
    {
        if (root == null)
            return null;

        root.left = deleteHelper(root.left, set, result);
        root.right = deleteHelper(root.right, set, result);

        if(set.contains(root.data))
        {
            if(root.left != null)
            result.add(root.left.data);

            if(root.right != null)
            result.add(root.right.data);
            return null;
        }

        return root;
    }


}
