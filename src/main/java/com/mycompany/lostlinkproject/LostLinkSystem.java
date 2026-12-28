/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostlinkproject;


public class LostLinkSystem {
   private final ReportLinkedList reportsList;
    private final ReportBST reportsBST;
    private final UndoStack undoStack;
    private final MatchingQueue matchingQueue;
    private final CategoryTree categoryTree;
    private final MatchingService matchingService;
    private final SortingService sortingService;

    // Constructor
    public LostLinkSystem() {
        reportsList = new ReportLinkedList();
        reportsBST = new ReportBST();
        undoStack = new UndoStack();
        matchingQueue = new MatchingQueue();
        categoryTree = new CategoryTree();
        matchingService = new MatchingService();
        sortingService = new SortingService();
    }

    // Add a new report to the system
    public boolean addReport(ItemReport report) {

        if (report == null) {
            return false;
        }

        // Check whether the category exists
        if (!isCategoryValid(report.getCategory())) {
            return false;
        }

        // Check for duplicate ID
        if (reportsList.containsId(report.getReportId())
                || reportsBST.search(report.getReportId()) != null) {
            return false;
        }

        // Add to LinkedList first
        if (!reportsList.addReport(report)) {
            return false;
        }

        // Add the same report object to BST
        if (!reportsBST.insert(report)) {
            reportsList.deleteReport(report.getReportId());
            return false;
        }

        // Save the report for Undo
        undoStack.push(report);

        return true;
    }

    // Delete a report from both data structures
    public boolean deleteReport(int reportId) {

        ItemReport listReport = reportsList.searchById(reportId);
        ItemReport bstReport = reportsBST.search(reportId);

        if (listReport == null || bstReport == null
                || listReport != bstReport) {
            return false;
        }

        ItemReport deletedFromBST = reportsBST.deleteReport(reportId);
        ItemReport deletedFromList = reportsList.deleteReport(reportId);

        return deletedFromBST == listReport
                && deletedFromList == listReport;
    }

    // Undo the last active report addition
    public boolean undoLastAddition() {

        while (!undoStack.isEmpty()) {

            ItemReport lastReport = undoStack.pop();

            ItemReport currentReport =
                    reportsList.searchById(lastReport.getReportId());

            // Make sure it is the exact same report object
            if (currentReport == lastReport) {
                return deleteReport(lastReport.getReportId());
            }
        }

        return false;
    }

    // Search by ID using BST
    public ItemReport searchById(int reportId) {
        return reportsBST.search(reportId);
    }

    // Search by item name using LinkedList
    public ItemReport[] searchByName(String itemName) {
        return reportsList.searchByName(itemName);
    }

    // Search by category using LinkedList
    public ItemReport[] searchByCategory(String category) {
        return reportsList.searchByCategory(category);
    }

    // Display all reports
    public void displayAllReports() {
        reportsList.displayAll();
    }

    // Add a matching request to the Queue
    public boolean addMatchingRequest(int reportId) {

        if (reportsBST.search(reportId) == null) {
            return false;
        }

        matchingQueue.enqueue(reportId);
        return true;
    }

    // Process the next matching request
    public MatchResult[] processNextMatchingRequest() {

        Integer reportId = matchingQueue.dequeue();

        if (reportId == null) {
            System.out.println("No pending matching requests.");
            return new MatchResult[0];
        }

        ItemReport report = reportsBST.search(reportId);

        if (report == null) {
            System.out.println(
                    "The requested report no longer exists.");
            return new MatchResult[0];
        }

        MatchResult[] matches =
                matchingService.findMatches(report, reportsList);

        if (matches.length == 0) {
            System.out.println("No possible matches found.");
        }

        return matches;
    }

    // Display pending matching requests
    public void displayPendingRequests() {
        matchingQueue.displayPending();
    }

    // Find possible matches directly for a report
    public MatchResult[] findMatches(int reportId) {

        ItemReport report = reportsBST.search(reportId);

        if (report == null) {
            return new MatchResult[0];
        }

        return matchingService.findMatches(report, reportsList);
    }

    // Get the top three matching results
    public MatchResult[] getTopThreeMatches(int reportId) {

        MatchResult[] matches = findMatches(reportId);

        return sortingService.getTopThreeMatches(matches);
    }

    // Check whether a category exists
    public boolean isCategoryValid(String category) {

        if (category == null) {
            return false;
        }

        return categoryTree.findCategory(category) != null;
    }

    // Display category tree
    public void displayCategories() {
        categoryTree.displayCategories();
    }

    // Add a new category
    public boolean addCategory(String categoryName,
                               String parentName) {

        return categoryTree.addCategory(categoryName, parentName);
    }

    // Sort reports by ID
    public ItemReport[] getReportsSortedById() {

        ItemReport[] reports = reportsList.getAllReports();

        sortingService.sortById(reports);

        return reports;
    }

    // Sort reports by item name
    public ItemReport[] getReportsSortedByName() {

        ItemReport[] reports = reportsList.getAllReports();

        sortingService.sortByName(reports);

        return reports;
    }

    // BST inorder traversal
    public ItemReport[] getInorderReports() {
        return reportsBST.inorderTraversal();
    }

    // BST preorder traversal
    public ItemReport[] getPreorderReports() {
        return reportsBST.preorderTraversal();
    }

    // BST postorder traversal
    public ItemReport[] getPostorderReports() {
        return reportsBST.postorderTraversal();
    }

    // Display system statistics
    public void displayStatistics() {

        int totalReports = reportsList.size();
        int lostCount = 0;
        int foundCount = 0;

        ItemReport[] reports = reportsList.getAllReports();

        for (int i = 0; i < reports.length; i++) {

            if (reports[i].getReportType() == ReportType.LOST) {
                lostCount++;
            } else if (reports[i].getReportType() == ReportType.FOUND) {
                foundCount++;
            }
        }

        System.out.println("======= System Statistics =======");
        System.out.println("Total Reports: " + totalReports);
        System.out.println("Lost Reports: " + lostCount);
        System.out.println("Found Reports: " + foundCount);
        System.out.println("Categories: " + categoryTree.countCategories());
        System.out.println("Pending Matching Requests: " + matchingQueue.size());
        System.out.println("Total Categories: " + categoryTree.countCategories());
        System.out.println("=================================");
    }

    // Get total number of reports
    public int getTotalReports() {
        return reportsList.size();
    }

    // Check whether the system has reports
    public boolean hasReports() {
        return !reportsList.isEmpty();
    }
}
