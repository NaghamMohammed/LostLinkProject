/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostlinkproject;


public class UndoStack {
   private StackNode top;
    private int size;

    
    public UndoStack() {
        top = null;
        size = 0;
    }

    // Push a report onto the stack
    public void push(ItemReport report) {

        if (report == null) {
            return;
        }

        StackNode newNode = new StackNode(report);

        newNode.setNext(top);

        top = newNode;

        size++;
    }

    // Remove and return the top report
    public ItemReport pop() {

        if (isEmpty()) {
            return null;
        }

        ItemReport report = top.getReport();

        top = top.getNext();

        size--;

        return report;
    }

    // Return the top report without removing it
    public ItemReport peek() {

        if (isEmpty()) {
            return null;
        }

        return top.getReport();
    }

    
    public boolean isEmpty() {
        return top == null;
    }

   
    public int size() {
        return size;
    }

    // Remove all elements from the stack
    public void clear() {
        top = null;
        size = 0;
    }
}
