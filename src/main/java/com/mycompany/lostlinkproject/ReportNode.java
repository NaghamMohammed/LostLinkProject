/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostlinkproject;


public class ReportNode {
    // represents a node in the single linked list
    private final ItemReport report;
    private ReportNode next;  

    
    public ReportNode(ItemReport report) {
        this.report = report;
        this.next = null;
    }

    
    public ItemReport getReport() {
        return report;
    }

    
    public ReportNode getNext() {
        return next;
    }

  
    public void setNext(ReportNode next) {  // links the node to the next node 
        this.next = next;
    }
}
