/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostlinkproject;

// ReportBST -> manages the entire tree
// this class stores lostlink reports and organize them by reportID
public class ReportBST {
  
    private BSTNode root;
    private int size;

    // Constructor
    public ReportBST() {
        root = null;
        size = 0;
    }

    // Insert a new report
    public boolean insert(ItemReport report) {

        if (report == null) {
            return false;
        }

        boolean[] inserted = {false};

        root = insertRecursive(root, report, inserted);

        if (inserted[0]) {
            size++;
        }

        return inserted[0];
    }

    // Recursive insertion
    private BSTNode insertRecursive(BSTNode node,ItemReport report,boolean[] inserted){
        // boolean array inserted -> to check if the node has been added or not

        if (node == null) {
            inserted[0] = true;
            return new BSTNode(report);
        }

        int newId = report.getReportId();
        int currentId = node.getReport().getReportId();

        if (newId < currentId) {

            node.setLeft(insertRecursive(node.getLeft(), report, inserted));

        } else if (newId > currentId) {

            node.setRight(insertRecursive(node.getRight(), report, inserted));
        }

        // Duplicate IDs are not inserted
        return node;
    }

    // Search for a report by ID and start searching from the root 
    public ItemReport search(int reportId) {
        return searchRecursive(root, reportId);
    }

    // Recursive search
    private ItemReport searchRecursive(BSTNode node, int reportId) {

        if (node == null) {
            return null;
        }

        int currentId = node.getReport().getReportId();

        if (reportId == currentId) {
            return node.getReport();
        }

        if (reportId < currentId) {
            return searchRecursive(node.getLeft(), reportId);
        }

        return searchRecursive(node.getRight(), reportId);
    }

    // Delete a report by ID
    public ItemReport deleteReport(int reportId) {

        ItemReport deletedReport = search(reportId);

        if (deletedReport == null) {
            return null;
        }

        root = deleteRecursive(root, reportId);
        size--;

        return deletedReport;
    }

    // Recursive deletion
    private BSTNode deleteRecursive(BSTNode node, int reportId) {

        if (node == null) {
            return null;
        }

        int currentId = node.getReport().getReportId();

        if (reportId < currentId) {

            node.setLeft(deleteRecursive(node.getLeft(), reportId));

        } else if (reportId > currentId) {

            node.setRight(deleteRecursive(node.getRight(), reportId));

        } else {

            // Case 1: Node has no children (Leaf) replace it with null
            if (node.getLeft() == null && node.getRight() == null) {
                return null;
            }

            // Case 2: Node has only a right child 
            if (node.getLeft() == null) {
                return node.getRight();
            }

            // Case 2: Node has only a left child
            if (node.getRight() == null) {
                return node.getLeft();
            }

            // Case 3: Node has two children
            // Find the inorder successor -> the smallest node in the right subtree 
            BSTNode successor = findMin(node.getRight());

            // Replace the current report with the successor report
            node.setReport(successor.getReport());

            // Delete the inorder successor from the right subtree
            node.setRight(deleteRecursive(node.getRight(),successor.getReport().getReportId()));
        }

        return node;
    }

    // Find the smallest node in a subtree it receives
    private BSTNode findMin(BSTNode node) {

        while (node != null && node.getLeft() != null) {
            node = node.getLeft();
        }

        return node;
    }

    // Inorder Traversal :  Left -> Root -> Right
    public ItemReport[] inorderTraversal() {

        ItemReport[] reports = new ItemReport[size];

        int[] index = {0};

        inorderRecursive(root, reports, index);

        return reports;
    }

    private void inorderRecursive(BSTNode node,ItemReport[] reports,int[] index) {

        if (node == null) {
            return;
        }

        inorderRecursive(node.getLeft(), reports, index);

        reports[index[0]] = node.getReport();
        index[0]++;

        inorderRecursive(node.getRight(), reports, index);
    }

    // Preorder Traversal: Root -> Left -> Right
    public ItemReport[] preorderTraversal() {

        ItemReport[] reports = new ItemReport[size];

        int[] index = {0};

        preorderRecursive(root, reports, index);

        return reports;
    }

    private void preorderRecursive(BSTNode node, ItemReport[] reports, int[] index) {

        if (node == null) {
            return;
        }

        reports[index[0]] = node.getReport();
        index[0]++;

        preorderRecursive(node.getLeft(), reports, index);
        preorderRecursive(node.getRight(), reports, index);
    }

    // Postorder Traversal: Left -> Right -> Root
    public ItemReport[] postorderTraversal() {

        ItemReport[] reports = new ItemReport[size];

        int[] index = {0};

        postorderRecursive(root, reports, index);

        return reports;
    }

    private void postorderRecursive(BSTNode node, ItemReport[] reports, int[] index) {

        if (node == null) {   // base case
            return;
        }

        postorderRecursive(node.getLeft(), reports, index);
        postorderRecursive(node.getRight(), reports, index);

        reports[index[0]] = node.getReport();
        index[0]++;
    }

   
    public boolean isEmpty() {
        return root == null;
    }

  
    public int size() {
        return size;
    }
}  

