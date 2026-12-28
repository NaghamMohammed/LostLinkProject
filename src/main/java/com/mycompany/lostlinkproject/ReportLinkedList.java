/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostlinkproject;

// to store and manage all reports 
public class ReportLinkedList {
    // represent one node in the single linked list 
     private ReportNode head;
    private int size;

    
    public ReportLinkedList() {
        head = null;
        size = 0;
    }

    
    // adding new report to the end of the list
    public boolean addReport(ItemReport report) {

        if (report == null || containsId(report.getReportId())) {
            return false;
        }

        ReportNode newNode = new ReportNode(report);

        if (head == null) {
            head = newNode;
        } else {

            ReportNode current = head;

            while (current.getNext() != null) {
                current = current.getNext();
            }

            current.setNext(newNode);
        }

        size++;
        return true;
    }

    // check if the report id is exist in the list
    public boolean containsId(int reportId) {

        ReportNode current = head;

        while (current != null) {

            if (current.getReport().getReportId() == reportId) {
                return true;
            }

            current = current.getNext();
        }

        return false;
    }

    // Search for a report using ID
    public ItemReport searchById(int reportId) {

        ReportNode current = head;

        while (current != null) {

            if (current.getReport().getReportId() == reportId) {
                return current.getReport();
            }

            current = current.getNext();
        }

        return null;
    }

    // Delete a report by ID
    public ItemReport deleteReport(int reportId) {

        if (head == null) {
            return null;
        }

        // Case 1: Delete the first node
        if (head.getReport().getReportId() == reportId) {

            ItemReport deletedReport = head.getReport();

            head = head.getNext();
            size--;

            return deletedReport;
        }

        // Search for the node to delete : if the report isn't in the first node (in the middle or last)
        ReportNode current = head;  // current -> points to the first node 

        while (current.getNext() != null) {

            if (current.getNext().getReport().getReportId() == reportId) {

                ItemReport deletedReport = current.getNext().getReport();

                // Remove the node from the list
                current.setNext(current.getNext().getNext());  // makes current node points to the next of the node will be deleted
                size--;
                return deletedReport;
            }

            current = current.getNext();
        }
        return null;
    }

    // Search reports by item name  
    // the method return an array because -> there maybe more than one report matches the name 
    public ItemReport[] searchByName(String itemName) {

        if (itemName == null || itemName.trim().isEmpty()) {
            return new ItemReport[0];
        }

        int count = 0;
        ReportNode current = head;

        // Count matching reports
        while (current != null) {

            if (current.getReport().getItemName().toLowerCase().contains(itemName.toLowerCase())) {
                 count++;
            }
            current = current.getNext();
        }

        // Create array with the required size
        ItemReport[] results = new ItemReport[count];

        current = head;
        int index = 0;

        // Store matching reports
        while (current != null) {

            if (current.getReport().getItemName().toLowerCase().contains(itemName.toLowerCase())) {
                results[index] = current.getReport();
                index++;
            }
            current = current.getNext();
        }
        return results;
    }

    // Search reports by category and the method return array -> beacuse may there is more than one category
    public ItemReport[] searchByCategory(String category) {

        if (category == null || category.trim().isEmpty()) {
            return new ItemReport[0];
        }

        int count = 0;
        ReportNode current = head;

        // Count matching reports
        while (current != null) {

            if (current.getReport().getCategory().equalsIgnoreCase(category)) {
                count++;
            }

            current = current.getNext();
        }

        // Create array with the required size
        ItemReport[] results = new ItemReport[count];

        current = head;
        int index = 0;

        // Store matching reports
        while (current != null) {

            if (current.getReport().getCategory().equalsIgnoreCase(category)) {
                results[index] = current.getReport();
                index++;
            }

            current = current.getNext();
        }

        return results;
    }

    // return all reports in the linked list as an array
    // when we make sorting method on the reports, we can retrieve them into array and then sorting them
    public ItemReport[] getAllReports() {

        ItemReport[] reports = new ItemReport[size];

        ReportNode current = head;
        int index = 0;

        while (current != null) {

            reports[index] = current.getReport();

            index++;
            current = current.getNext();
        }

        return reports;
    }

    // Display all reports
    public void displayAll() {

        if (isEmpty()) {
            System.out.println("No reports available.");
            return;
        }

        ReportNode current = head;

        while (current != null) {

            System.out.println("-------------------------");
            System.out.println(current.getReport());

            current = current.getNext();
        }

        System.out.println("-------------------------");
    }

    // Return the number of reports
    public int size() {
        return size;
    }

    // Check whether the list is empty
    public boolean isEmpty() {
        return head == null;
    }
}
