/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostlinkproject;

// represent one node
public class BSTNode {
     private ItemReport report; 
    private BSTNode left;   // each child is a node
    private BSTNode right;

    // Constructor
    public BSTNode(ItemReport report) {
        this.report = report;
        this.left = null;
        this.right = null;
    }

    
    public ItemReport getReport() {
        return report;
    }

    public BSTNode getLeft() {
        return left;
    }

    public BSTNode getRight() {
        return right;
    }

    
    public void setReport(ItemReport report) {
        this.report = report;
    }

    public void setLeft(BSTNode left) {
        this.left = left;
    }

    public void setRight(BSTNode right) {
        this.right = right;
    }
}
