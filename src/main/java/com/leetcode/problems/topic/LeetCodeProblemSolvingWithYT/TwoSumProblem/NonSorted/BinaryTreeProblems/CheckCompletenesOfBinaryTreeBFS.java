package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

import java.util.LinkedList;
import java.util.Queue;

//https://www.youtube.com/watch?v=08e5EBHoXxE&list=PLpIkg8OmuX-K23LhcamOcDlTBisiNJy5E&index=5
public class CheckCompletenesOfBinaryTreeBFS {
    public static void main(String[] args) {
        Integer []binaryTree = {7,9,20,31,11,null,10};
        Node root = ConstructBinaryTreeFromArray.constructTree(binaryTree, 0);

//        Queue<Node> queue  = new ArrayDeque<>(); //It does not allow null key in queue
        Queue<Node> queue  = new LinkedList<>(); //It allows null key in a queue

        queue.add(root);

        boolean pastNullSeen = false;
        // put root node in queue
        while(!queue.isEmpty())
        {
            Node node = queue.poll();
            if (!pastNullSeen && (node == null||node.data == null)) {
                pastNullSeen = true;
            }
            if (!(node == null||node.data == null) && pastNullSeen)
                break;

            if ((node == null||node.data == null))
            {
                queue.add(null);
                queue.add(null);
            }
            else {
                queue.add(node.left);
                queue.add(node.right);
            }
        }
        System.out.println("Complete Binary Tree : yes/No: Given tree is CBT :-> "+(pastNullSeen?"NotComplete":"Complete"));
    }
}
