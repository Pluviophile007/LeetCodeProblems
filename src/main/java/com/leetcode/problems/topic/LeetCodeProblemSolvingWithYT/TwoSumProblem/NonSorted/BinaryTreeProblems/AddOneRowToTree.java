package com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems;

import com.leetcode.problems.topic.LeetCodeProblemSolvingWithYT.TwoSumProblem.NonSorted.BinaryTreeProblems.Utility.BinaryTreeUtils;


/**
 * LeetCode 623
 * https://www.youtube.com/watch?v=Za2OFfRLp70&list=PLpIkg8OmuX-K23LhcamOcDlTBisiNJy5E&index=13
 * GitHub: https://www.youtube.com/redirect?event=video_description&redir_token=QUlxb01IYVVWTzc3dDhMZG1NNnlDNG52by1QSnxBQnJ0NjlrS2JBOExIbWtLYUp3VnZVdEFSN3dVVXpQMTl4WXRGMzhYTHM4ZzlNcWYyTjRIZTBzVjNtR2tPQjc1Y293dXdjVzF4b1VxSFh3clpxQzdRekNXMDQ5NUtnMDlYc1FP&q=https%3A%2F%2Fgithub.com%2FMAZHARMIK%2FInterview_DS_Algo%2Fblob%2Fmaster%2FTree%2FAdd%2520One%2520Row%2520to%2520Tree.cpp&v=Za2OFfRLp70
 */
public class AddOneRowToTree {
    public static void main(String[] args) {


        int val = 1;
        int depth = 3;
        Integer array[] = {4, 2, null, 3, 1 , null, null };
        Node root =  ConstructBinaryTreeFromArray.constructTree(array, 0);
        addOneRow(root,  val,  depth);
        System.out.println("Total Number of Nodes = "+ BinaryTreeUtils.countAllNodes(root));
        inOrder(root);
    }

    private static Node addOneRow(Node root, int val, int depth)
    {
      if(depth == 1)
      {
          Node node = new Node();
          node.data = val;
          node.left = root;
          return node;
          }
      int curr = 1;
      return addRow(root, val, depth, curr);
    }

    private static Node addRow(Node root, int val, int depth, int curr) {
        if(root == null)
        return null;

        if (curr == depth-1)
        {
            Node leftTemp = root.left;
            Node rightTemp = root.right;

            Node leftNode = new Node(val);
            Node rightNode = new Node(val);

            root.left = leftNode;
            root.right = rightNode;

            root.left.left = leftTemp;
            root.right.right = rightTemp;

            return root;
        }

        root.left = addRow(root.left, val, depth, curr+1);
        root.right = addRow(root.right, val, depth, curr+1);
        return root;
    }

    private static void inOrder(Node root) {
        if (root == null)
            return;
        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }
}
