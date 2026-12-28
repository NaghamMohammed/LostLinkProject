/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lostlinkproject;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class LostLinkProject {
    private static final Scanner scanner = new Scanner(System.in);
    private static final LostLinkSystem system = new LostLinkSystem();


    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("       Welcome to LostLink");
        System.out.println("  Smart Lost & Found Matching");
        System.out.println("==================================");

        boolean running = true;

        while (running) {

            displayMenu();

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addNewReport(ReportType.LOST);
                    break;

                case 2:
                    addNewReport(ReportType.FOUND);
                    break;

                case 3:
                    searchReports();
                    break;

                case 4:
                    system.displayAllReports();
                    break;

                case 5:
                    deleteReport();
                    break;

                case 6:
                    findMatches();
                    break;

                case 7:
                    displayTopThree();
                    break;

                case 8:
                    addMatchingRequest();
                    break;

                case 9:
                    processNextRequest();
                    break;

                case 10:
                    system.displayPendingRequests();
                    break;

                case 11:
                    undoLastAddition();
                    break;

                case 12:
                    manageCategories();
                    break;

                case 13:
                    sortReports();
                    break;

                case 14:
                    system.displayStatistics();
                    break;

                case 15:
                    running = false;
                    System.out.println("Thank you for using LostLink!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-15.");
            }
        }

        scanner.close();
    }

    // Display the main menu
    private static void displayMenu() {

        System.out.println("\n========== LostLink Menu ==========");
        System.out.println("1.  Report Lost Item");
        System.out.println("2.  Report Found Item");
        System.out.println("3.  Search Reports");
        System.out.println("4.  Display All Reports");
        System.out.println("5.  Delete Report");
        System.out.println("6.  Find Potential Matches");
        System.out.println("7.  Display Top Three Matches");
        System.out.println("8.  Add Matching Request");
        System.out.println("9.  Process Next Matching Request");
        System.out.println("10. Display Pending Requests");
        System.out.println("11. Undo Last Addition");
        System.out.println("12. Manage Categories");
        System.out.println("13. Sort Reports");
        System.out.println("14. Display Statistics");
        System.out.println("15. Exit");
        System.out.println("===================================");

    }

    // Read an integer safely
    private static int readInt(String message) {

        while (true) {

            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Read a non-empty string
    private static String readNonEmptyString(String message) {

        while (true) {

            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty. Try again.");
        }
    }

    // Add a new LOST or FOUND report
    private static void addNewReport(ReportType type) {

        System.out.println("\n===== Add " + type + " Report =====");

        int reportId;

        while (true) {

            reportId = readInt("Enter Report ID: ");

            if (reportId <= 0) {
                System.out.println("Report ID must be positive.");
                continue;
            }

            if (system.searchById(reportId) != null) {
                System.out.println("This Report ID already exists.");
                continue;
            }

            break;
        }

        String itemName =
                readNonEmptyString("Enter Item Name: ");

        system.displayCategories();

        String category;

        while (true) {

            category = readNonEmptyString("Enter Item Category: ");

            // The category must already exist in the tree
            if (categoryExists(category)) {
                break;
            }

            System.out.println(
                    "Invalid category. Please choose an existing category.");
        }

        String location =
                readNonEmptyString("Enter Location: ");

        LocalDate date = readValidDate();

        String description =
                readNonEmptyString("Enter Description: ");

        ItemReport report = new ItemReport(
                reportId,
                itemName,
                category,
                location,
                date,
                description,
                type
        );

        if (system.addReport(report)) {
            System.out.println("Report added successfully!");
        } else {
            System.out.println("Failed to add report.");
        }
    }

    // Check whether a category exists
    private static boolean categoryExists(String category) {

        // Search is performed through the category tree.
        // A temporary check is made through the category menu.
        return categoryIsValid(category);
    }

  public static boolean categoryIsValid(String category) {

        // The system validates the category during insertion.
        // Search by attempting to add is not appropriate here.
        // This method is replaced by the public system check below.
        return system.isCategoryValid(category);
    }

    // Read a valid date in YYYY-MM-DD format
    private static LocalDate readValidDate() {

        while (true) {

            System.out.print("Enter Date (YYYY-MM-DD): ");
            String input = scanner.nextLine().trim();

            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println(
                        "Invalid date. Example: 2026-12-28");
            }
        }
    }

    // Search reports
    private static void searchReports() {

        System.out.println("\n===== Search Reports =====");
        System.out.println("1. Search by Report ID");
        System.out.println("2. Search by Item Name");
        System.out.println("3. Search by Category");

        int choice = readInt("Choose search method: ");

        switch (choice) {

            case 1: {

                int id = readInt("Enter Report ID: ");

                ItemReport report = system.searchById(id);

                if (report == null) {
                    System.out.println("Report not found.");
                } else {
                    System.out.println(report);
                }

                break;
            }

            case 2: {

                String name =
                        readNonEmptyString("Enter Item Name: ");

                ItemReport[] results = system.searchByName(name);

                displayReports(results);
                break;
            }

            case 3: {

                String category =
                        readNonEmptyString("Enter Category: ");

                ItemReport[] results =
                        system.searchByCategory(category);

                displayReports(results);
                break;
            }

            default:
                System.out.println("Invalid search option.");
        }
    }

    // Display an array of reports
    private static void displayReports(ItemReport[] reports) {

        if (reports == null || reports.length == 0) {
            System.out.println("No reports found.");
            return;
        }

        for (int i = 0; i < reports.length; i++) {
            System.out.println("-------------------------");
            System.out.println(reports[i]);
        }

        System.out.println("-------------------------");
    }

    // Delete a report
    private static void deleteReport() {

        int id = readInt("Enter Report ID to delete: ");

        if (system.deleteReport(id)) {
            System.out.println("Report deleted successfully.");
        } else {
            System.out.println("Report not found or could not be deleted.");
        }
    }

    // Find potential matches
    private static void findMatches() {

        int id = readInt("Enter Report ID: ");

        ItemReport report = system.searchById(id);

        if (report == null) {
            System.out.println("Report not found.");
            return;
        }

        MatchResult[] matches = system.findMatches(id);

        displayMatches(matches);
    }

    // Display matching results
    private static void displayMatches(MatchResult[] matches) {

        if (matches == null || matches.length == 0) {
            System.out.println("No potential matches found.");
            return;
        }

        for (int i = 0; i < matches.length; i++) {
            System.out.println("-------------------------");
            System.out.println(matches[i]);
        }

        System.out.println("-------------------------");
    }

    // Display the top three matching results
    private static void displayTopThree() {

        int id = readInt("Enter Report ID: ");

        if (system.searchById(id) == null) {
            System.out.println("Report not found.");
            return;
        }

        MatchResult[] topThree =
                system.getTopThreeMatches(id);

        if (topThree.length == 0) {
            System.out.println("No matching results available.");
            return;
        }

        System.out.println("\n===== Top Three Matches =====");

        for (int i = 0; i < topThree.length; i++) {
            System.out.println("-------------------------");
            System.out.println("Rank: " + (i + 1));
            System.out.println(topThree[i]);
        }

        System.out.println("-------------------------");
    }

    // Add a matching request
    private static void addMatchingRequest() {

        int id = readInt("Enter Report ID for matching request: ");

        if (system.addMatchingRequest(id)) {
            System.out.println("Matching request added to Queue.");
        } else {
            System.out.println("Report not found.");
        }
    }

    // Process the next matching request
    private static void processNextRequest() {

        System.out.println("\nProcessing next matching request...");

        MatchResult[] results =
                system.processNextMatchingRequest();

        displayMatches(results);
    }

    // Undo the last addition
    private static void undoLastAddition() {

        if (system.undoLastAddition()) {
            System.out.println("Last report addition has been undone.");
        } else {
            System.out.println("No active addition available to undo.");
        }
    }

    // Category management
    private static void manageCategories() {

        System.out.println("\n===== Category Management =====");
        System.out.println("1. Display Categories");
        System.out.println("2. Add Category");

        int choice = readInt("Choose an option: ");

        switch (choice) {

            case 1:
                system.displayCategories();
                break;

            case 2: {

                String categoryName = readNonEmptyString("Enter new category name: ");

                System.out.println(
                        "Enter parent category name, or ROOT for a main category.");

                String parentName =
                        readNonEmptyString("Parent Category: ");

                if (parentName.equalsIgnoreCase("ROOT")) {
                    parentName = null;
                }

                if (system.addCategory(categoryName, parentName)) {
                    System.out.println("Category added successfully.");
                } else {
                    System.out.println(
                            "Could not add category. Check the name and parent.");
                }

                break;
            }

            default:
                System.out.println("Invalid category option.");
        }
    }

    // Sort reports
    private static void sortReports() {

        System.out.println("\n===== Sort Reports =====");
        System.out.println("1. Sort by Report ID");
        System.out.println("2. Sort by Item Name");

        int choice = readInt("Choose sorting method: ");

        ItemReport[] sortedReports;

        switch (choice) {

            case 1:
                sortedReports = system.getReportsSortedById();
                System.out.println("\nReports Sorted by ID:");
                displayReports(sortedReports);
                break;

            case 2:
                sortedReports = system.getReportsSortedByName();
                System.out.println("\nReports Sorted by Item Name:");
                displayReports(sortedReports);
                break;

            default:
                System.out.println("Invalid sorting option.");
        }
        
    }
}
