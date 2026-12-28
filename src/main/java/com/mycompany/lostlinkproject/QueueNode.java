/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostlinkproject;

 
public class QueueNode {
      
    private final int reportID;
    private QueueNode next;

    public QueueNode(int reportID) {
        this.reportID = reportID;
        this.next = null;
    }

    public int getReportID() {
        return reportID;
    }

    public QueueNode getNext() {
        return next;
    }

    public void setNext(QueueNode next) {
        this.next = next;
    }
}
