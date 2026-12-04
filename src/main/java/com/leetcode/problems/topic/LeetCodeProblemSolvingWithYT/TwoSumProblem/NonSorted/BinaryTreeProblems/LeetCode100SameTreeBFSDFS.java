package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

import java.util.LinkedList;
import java.util.Queue;

/**
 * https://www.youtube.com/watch?v=YtoibyDlzk0
 * LeetCode 100
 */
public class LeetCode100SameTreeBFSDFS {
    public static void main(String[] args) {

        Integer[] tree  = {1,2,3,4,5,6};
        Node root =  ConstructBinaryTreeFromArray.constructTree(tree, 0);
        System.out.println(isSameTree_1(root, root));
        System.out.println(isSameTree_1(null, null));
        Integer[] tree1  = {1,2,1};
        Integer[] tree2  = {1,1,2};
        Node root1 =  ConstructBinaryTreeFromArray.constructTree(tree1, 0);
        Node root2 =  ConstructBinaryTreeFromArray.constructTree(tree2, 0);
        System.out.println(isSameTree(root1, root2));

        Node root3 =  ConstructBinaryTreeFromArray.constructTree(tree1, 0);
        Node root4 =  ConstructBinaryTreeFromArray.constructTree(tree2, 0);
        System.out.println(viaBFS(root3, root4));
    }

    static boolean viaBFS(Node root1, Node root2)
    {
        if (root1 == null && root2==null )
        {
            return true;
        }

        if (root1 == null || root2 == null)
            return false;


        Queue<Node> queue1 = new LinkedList<>();
        queue1.add(root1);
        Queue<Node> queue2 = new LinkedList<>();
        queue2.add(root2);

        while( !queue1.isEmpty() && !queue2.isEmpty())
        {
            Node value1 = queue1.poll();
            Node value2 = queue2.poll();

          if (value1.data != value2.data)
              return false;


        if(root1.left != null && root2.left != null)
        {
            queue1.add(root1.left);
            queue2.add(root2.left);
        }
        else if (root1.left == null || root2.left == null){
            return  false;
        }

            if(root1.right != null && root2.right != null)
            {
                queue1.add(root1.right);
                queue2.add(root2.right);
            }
            else if (root1.right == null || root2.right == null){
                return  false;
            }
        }

        return true;
    }

    /**
     * Recursion
     * @param p
     * @param q
     * @return
     */
    public static boolean isSameTree(Node p, Node q) {
    if(p == null && q == null)
    {
        return true;
    }

    if ((p == null ) || ( q == null))
    {
        return false;
    }

    if (p.data != q.data)
    return false;

    return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    /**
     * Definition for a binary tree node.
     * public class TreeNode {
     * int val;
     * TreeNode left;
     * TreeNode right;
     * TreeNode() {}
     * TreeNode(int val) { this.val = val; }
     * TreeNode(int val, TreeNode left, TreeNode right) {
     * this.val = val;
     * this.left = left;
     * this.right = right;
     * }
     * }
     */
    public static boolean isSameTree_1(Node p, Node q) {
        sb = new StringBuilder();
        print(p);
        String str1 = new String(sb);
        sb = new StringBuilder();
        print(q);
        String str2 = new String(sb);
        return str1.equals(str2);
    }

    static StringBuilder sb = new StringBuilder();

    public static void print(Node p) {
        if (p == null) {
            sb.append("_");
            return;
        }
        sb.append(p.data);
        print(p.left);
        print(p.right);
    }
}