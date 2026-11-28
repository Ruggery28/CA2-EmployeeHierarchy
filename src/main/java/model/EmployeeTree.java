/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 *
 * @author Ruggery
 */


/* Binary tree of employees filled in level order (breadth first): every node
 gets at most two children, left first, then right, and when a node is full we
 move on to the next node in level order. This is NOT a binary search tree: it
 is ordered by insertion, not by name.*/
public class EmployeeTree {

    private TreeNode root;

    public boolean isEmpty() {
        return root == null;
    }

    public void insert(Employee employee) {
        TreeNode newNode = new TreeNode(employee);

        if (root == null) {
            root = newNode;
            return;
        }

        // The queue holds the nodes still to be checked, in level order.
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.remove();

            if (current.getLeft() == null) {
                current.setLeft(newNode);
                return;
            }
            queue.add(current.getLeft());

            if (current.getRight() == null) {
                current.setRight(newNode);
                return;
            }
            queue.add(current.getRight());
        }
    }

    // Level-order traversal: result.get(0) is the root level, result.get(1) the next, and so on.
    public List<List<Employee>> levels() {
        List<List<Employee>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int nodesInThisLevel = queue.size();
            List<Employee> level = new ArrayList<>();

            for (int i = 0; i < nodesInThisLevel; i++) {
                TreeNode node = queue.remove();
                level.add(node.getEmployee());
                if (node.getLeft() != null) {
                    queue.add(node.getLeft());
                }
                if (node.getRight() != null) {
                    queue.add(node.getRight());
                }
            }
            result.add(level);
        }
        return result;
    }

    // Height counted in levels: a tree with only a root has height 1 (0 edges).
    public int height() {
        return height(root);
    }

    public int countNodes() {
        return countNodes(root);
    }

    // Recursive: the height of a node is 1 + the taller of its two subtrees.
    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(height(node.getLeft()), height(node.getRight()));
    }

    // Recursive: nodes = this node + nodes on the left + nodes on the right.
    private int countNodes(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + countNodes(node.getLeft()) + countNodes(node.getRight());
    }
}
