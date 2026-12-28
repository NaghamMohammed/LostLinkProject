/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostlinkproject;

//the class keeps report numbers and organizes the requests ->the first request arrive the first one will be procced (FIFO)
public class MatchingQueue {
    private QueueNode front;
    private QueueNode rear;
    private int size;
    
    public MatchingQueue(){
        front = null;
        rear = null;
        size =0;
    }
    
    public void enqueue(int reportID){
        QueueNode newNode = new QueueNode(reportID);
        if(isEmpty()){
            front = newNode;
            rear = newNode;           
        }else{
            rear.setNext(newNode);
            rear = newNode;
        }
        size ++;
    }
    
    public int dequeue(){
        if(isEmpty()){
            return -1;
        }
        
        int removedID = front.getReportID();
        front = front.getNext();
        
        // if the queue have one element
        if(front == null){
            rear = null;
        }
       size--;
       return removedID;
    }
    
    public int peek(){
        if(isEmpty()){
            return -1;
        }
        return front.getReportID();
    }
    
    public boolean isEmpty(){
        return front == null;
    }
    
    public int size(){
        return size;
    }
    
    
    // Display all pending requests
    public void displayPending() {
        if (isEmpty()) {
            System.out.println("No pending matching requests.");
            return;
        }

        QueueNode current = front;

        System.out.println("Pending Matching Requests:");

        while (current != null) {
            System.out.println("Report ID: " + current.getReportID());
            current = current.getNext();
        }
    }
}



 