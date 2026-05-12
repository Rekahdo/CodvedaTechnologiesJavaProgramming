package com.rekahdo.binary_search_tree;

import lombok.Getter;

import java.util.ArrayList;
import java.util.Objects;

public class BinarySearchTree {

    @Getter
    private TreeNode root;

    private ArrayList<TreeNode> traversal;

    public void insert(int insert){
        root = insertHelper(root, new TreeNode(insert));
    }

    private TreeNode insertHelper(TreeNode root, TreeNode insert){
        if(root == null) {
            insert.path = "%d".formatted(insert.key);
            return insert;
        };

        // MOVE LEFT
        if(insert.key < root.key) {
            root.left = insertHelper(root.left, insert);
            root.left.setParent(root);
        }

        // MOVE RIGHT
        if(insert.key > root.key) {
            root.right = insertHelper(root.right, insert);
            root.right.setParent(root);
        }

        return root;
    }

    public TreeNode search(int search){
        if(root == null) return null;
        return searchHelper(root, search);
    }

    private TreeNode searchHelper(TreeNode root, int search){
        // If root is null, return root with null value
        // If root key equals search, return the root, node is found
        if(root == null || root.key == search)
            return root;

        // Move left if key is less than root node
        if(search < root.key)
            return searchHelper(root.left, search);

        // else move right
        return searchHelper(root.right, search);
    }

    public boolean exist(int exist){
        return search(exist) != null;
    }

    public TreeNode findSuccessor(int find){
        if(root == null) return null;
        TreeNode search = search(find);

        // does right subtree exist
        return search.right == null ? findSuccessorAncestorHelper(search, search.parent) :
                findSuccessorHelper(search);

        // Note, the successor will always never have a left child
    }

    private TreeNode findSuccessorHelper(TreeNode root){
        // Successor: Move Right Once, then Move Left all the way

        // Get the right subtree
        TreeNode right = root.right;

        // If no right subtree, return null
        if(right == null) return null;

        // Keep looping down all left child of the current left subtree
        TreeNode child = right;
        while (child.left != null)
            child = child.left;

        // return the child with no left child
        return child;
    }

    private TreeNode findSuccessorAncestorHelper(TreeNode child, TreeNode parent){
        // Successor Ancestor: Move Up to the nearest ancestor that has the node on it's left subtree

        // If node has no parent
        if(parent == null) return null;

        if(parent.left == null || parent.left.key != child.key)
            return findSuccessorAncestorHelper(parent, parent.parent);

        return parent;
    }

    public TreeNode findPredecessor(int find){
        if(root == null) return null;
        TreeNode search = search(find);

        // does right subtree exist
        return search.left == null ? findPredecessorAncestorHelper(search, search.parent) :
                findPredecessorHelper(search);

        // Note, the predecessor will always never have a right child
    }

    private TreeNode findPredecessorHelper(TreeNode root){
        // Predecessor: Move Left Once, then Move Right all the way

        // Get the left subtree
        TreeNode left = root.left;

        // If no left subtree, return null
        if(left == null) return null;

        // Keep looping down all right child of the current left subtree
        TreeNode child = left;
        while (child.right != null)
            child = child.right;

        // return the child with no right child
        return child;
    }

    private TreeNode findPredecessorAncestorHelper(TreeNode child, TreeNode parent){
        // Predecessor Ancestor: Move Up to the nearest ancestor that has the node on it's right subtree

        // If node has no parent
        if(parent == null) return null;

        if(parent.right == null || parent.right.key != child.key)
            return findPredecessorAncestorHelper(parent, parent.parent);

        return parent;
    }

    private TreeNode update(TreeNode node){
        if(node == null) return null;

        // Update nodes path
        if(node.parent != null)
            node.setParent(node.parent);

        update(node.left);
        update(node.right);
        return node;
    }

    public void delete(int delete){
        if(root == null) {
            System.out.println("TREE IS EMPTY");
            return;
        }

        TreeNode node = search(delete);
        if(node != null) {
            root = deleteHelper(root, delete);
            root = update(root);
            System.out.printf("Node '%d' DELETED\n", delete);
        }
        else System.out.printf("Node '%d' NOT FOUND\n", delete);
    }

    private TreeNode deleteHelper(TreeNode root, int delete){
        if(root == null)
            return null;

        if(delete < root.key) {
            root.left = deleteHelper(root.left, delete);
            if(root.left != null) root.left.setParent(root);
        }

        else if(delete > root.key) {
            root.right = deleteHelper(root.right, delete);
            if(root.right != null) root.right.setParent(root);
        }

        else { // delete == root.key
            // If no left child, return right child, can be null or not
            if(root.left == null) {
                // Changing the right subtree parent to the deleting node 'root' parent
                if(root.right != null) root.right.setParent(root.parent);;
                return root.right;
            }

            // If no right child, return left child, can be null or not
            else if(root.right == null) {
                // Changing the left subtree parent to the deleting node 'root' parent
                root.left.setParent(root.parent);
                return root.left;
            }

            // else, has both children, get successor
            root.key = findSuccessor(root.key).key;

            // re-assign the entire right subtree with the successor replace as null
            // Recursive will find the node successor, when successor == the current
            // node 'root', it means we are current on the successor, therefore, the
            // else statement of this recursion will be called and the 'if' conditions
            // within this 'else' block will be checked.
            // Note, the successor will always never have a left child, so the 'if' statement
            // "if(root.left == null)" will always be for this operation, and the right
            // child of the successor will be returned to the recursion awaiting the
            // responce of the current method call.
            root.right = deleteHelper(root.right, root.key);

            // Changing the right subtree parent to the current node 'root' as it's parent
            if(root.right != null) root.right.setParent(root);
        }

        return root;
    }

    public ArrayList<TreeNode> inOrder(){
        if(root == null) return null;
        return inOrder(false);
    }

    public ArrayList<TreeNode> inOrder(boolean descending){
        System.out.printf("In_order - %s\n".toUpperCase(),
                descending ? "descending" : "ascending");

        return traversal(descending ? Order.DESCENDING : Order.ASCENDING);
    }

    public ArrayList<TreeNode> preOrder(){
        System.out.println("Pre_order".toUpperCase());
        return traversal(Order.PRE_ORDER);
    }

    public ArrayList<TreeNode> postOrder(){
        System.out.println("Post_order".toUpperCase());
        return traversal(Order.POST_ORDER);
    }

    private ArrayList<TreeNode> traversal(Order order){
        traversal = new ArrayList<>();
        traversalHelper(root, order);
        return traversal;
    }

    private void traversalHelper(TreeNode node, Order order){
        if(node == null)
            return;

        if(Objects.equals(Order.ASCENDING, order)){
            traversalHelper(node.left, order);
            traversal.add(node);
            traversalHelper(node.right, order);
        }
        else if(Objects.equals(Order.DESCENDING, order)){
            traversalHelper(node.right, order);
            traversal.add(node);
            traversalHelper(node.left, order);
        }
        else if(Objects.equals(Order.PRE_ORDER, order)){
            traversal.add(node);
            traversalHelper(node.left, order);
            traversalHelper(node.right, order);
        }
        else { // POST_ORDER
            traversalHelper(node.left, order);
            traversalHelper(node.right, order);
            traversal.add(node);
        }
    }

}

