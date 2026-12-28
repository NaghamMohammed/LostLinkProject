/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostlinkproject;

  // reprsent one node in the stack
public class StackNode {
    // why report is final -> Because we don't need to change the report that node stores after it has been created.
    private final ItemReport report;
    private StackNode next;

    
    public StackNode(ItemReport report) {
        this.report = report;
        this.next = null;
    }

   
    public ItemReport getReport() {
        return report;
    }

   
    public StackNode getNext() {
        return next;
    }

    
    public void setNext(StackNode next) {
        this.next = next;
    }
}
