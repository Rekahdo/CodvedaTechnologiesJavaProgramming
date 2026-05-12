package com.rekahdo.binary_search_tree;

import java.util.Objects;

public class Main {

    static BinarySearchTree tree = new BinarySearchTree();

    public static void insert(){
        tree.insert(32);
        tree.insert(48);
        tree.insert(34);
        tree.insert(23);
        tree.insert(10);
        tree.insert(60);
        tree.insert(58);
        tree.insert(24);
        tree.insert(26);
        tree.insert(25);
        tree.insert(29);
        tree.insert(27);
        tree.insert(28);
        tree.insert(31);
        tree.insert(30);
        tree.insert(33);
        tree.insert(11);
        tree.insert(100);
        tree.insert(5);
        tree.insert(78);
        tree.insert(18);
        tree.insert(15);
        tree.insert(75);
        tree.insert(18);
        tree.insert(88);
        tree.insert(49);
        tree.insert(32);
    }

    public static void print(){
        System.out.println(tree.getRoot());
    }

    public static void print(int node){
        TreeNode successor = tree.search(node);
        if(successor != null)
            System.out.println(successor.getNode());
        else System.out.println(successor);
    }

    public static void print(Order order){
        if(Objects.equals(Order.ASCENDING, order))
            tree.inOrder().forEach(node -> System.out.println(node.key));
        else if(Objects.equals(Order.DESCENDING, order))
            tree.inOrder(true).forEach(node -> System.out.println(node.key));
        else if(Objects.equals(Order.PRE_ORDER, order))
            tree.preOrder().forEach(node -> System.out.println(node.key));
        else
            tree.postOrder().forEach(node -> System.out.println(node.key));
    }

    public static void successor(int find){
        TreeNode successor = tree.findSuccessor(find);
        if(successor != null)
            System.out.println(successor.getNode());
    }

    public static void predecessor(int find){
        TreeNode predecessor = tree.findPredecessor(find);
        if(predecessor != null)
            System.out.println(predecessor.getNode());
    }

    public static void delete(int delete){
        tree.delete(delete);
    }

    static void main() {
        insert();
        delete(23);
        print();
        print(26);

        // 32/48/60/100/78/88,
    }

}
