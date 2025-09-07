package com.example.test_api_project.AgodaPrep.BST;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    public TreeNode(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}

class BinaryTree{
    TreeNode root;

    BinaryTree(){
        root=null;
    }

    public void add(int value){
        root =addValue(root,value);
    }

    public TreeNode addValue(TreeNode root, int value){
        if(root==null){
            return new TreeNode(value);
        }
        if(value<root.val){
            root.left =addValue(root.left,value);
        } else if (value>root.val) {
            root.right =addValue(root.right,value);
        }
        return root;
    }

    public void preOrderTraversal(TreeNode node) {
        if (node != null) {
            System.out.print(node.val + " ");
            preOrderTraversal(node.left);
            preOrderTraversal(node.right);
        }
    }

    // In-order traversal (Left -> Root -> Right)
    public void inOrderTraversal(TreeNode node) {
        if (node != null) {
            inOrderTraversal(node.left);
            System.out.print(node.val + " ");
            inOrderTraversal(node.right);
        }
    }

    // Post-order traversal (Left -> Right -> Root)
    public void postOrderTraversal(TreeNode node) {
        if (node != null) {
            postOrderTraversal(node.left);
            postOrderTraversal(node.right);
            System.out.print(node.val + " ");
        }
    }
}

public class BST_Main{
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        tree.add(50);
        tree.add(30);
        tree.add(70);
        tree.add(20);
        tree.add(40);
        tree.add(60);
        tree.add(80);

        System.out.println("Pre-order Traversal:");
        tree.preOrderTraversal(tree.root);

        System.out.println("\nIn-order Traversal:");
        tree.inOrderTraversal(tree.root);
    }

}

