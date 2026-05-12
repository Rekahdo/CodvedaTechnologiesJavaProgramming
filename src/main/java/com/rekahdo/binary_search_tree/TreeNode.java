package com.rekahdo.binary_search_tree;

import lombok.ToString;

@ToString
public class TreeNode {

    int key;
    String path;
    TreeNode left;
    TreeNode right;

    @ToString.Exclude
    TreeNode parent;

    public TreeNode(int key) {
        this.key = key;
    }

    public void setParent(TreeNode parent) {
        if(parent != null) {
            this.parent = parent;
            path = "%s/%d".formatted(parent.path, key);
        }
    }

    public String getNode(){
        return """
                TreeNode{
                    key: %d,
                    path: %s,
                    left: %s,
                    right: %s,
                    parent: %s
                }
                """
                .formatted(key, path,
                        left == null ? null : String.valueOf(left.key),
                        right == null ? null : String.valueOf(right.key),
                        parent == null ? null : String.valueOf(parent.key)
                        );
    }
}
