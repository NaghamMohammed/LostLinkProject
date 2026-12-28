/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostlinkproject;

/**
 *
 * @author Family
 */
public class MatchingService {
    // Find possible matches for a report
    public MatchResult[] findMatches(ItemReport target,
                                     ReportLinkedList reportsList) {

        if (target == null || reportsList == null || reportsList.isEmpty()) {
            return new MatchResult[0];
        }

        ItemReport[] allReports = reportsList.getAllReports();

        MatchResult[] tempMatches = new MatchResult[reportsList.size()];

        int count = 0;

        for (int i = 0; i < allReports.length; i++) {

            ItemReport candidate = allReports[i];

            // Skip the same report
            if (candidate.getReportId() == target.getReportId()) {
                continue;
            }

            ItemReport lostReport;
            ItemReport foundReport;

            // Match LOST with FOUND only
            if (target.getReportType() == ReportType.LOST && candidate.getReportType() == ReportType.FOUND) {

                lostReport = target;
                foundReport = candidate;

            } else if (target.getReportType() == ReportType.FOUND && candidate.getReportType() == ReportType.LOST) {

                lostReport = candidate;
                foundReport = target;

            } else {
                continue;
            }

            int score = calculateMatchingScore(
                    lostReport, foundReport);

            // Store only reports with a positive matching score
            if (score > 0) {
                tempMatches[count++] = new MatchResult(lostReport, foundReport, score);
            }
        }

        // Return an array containing only actual matches
        MatchResult[] results = new MatchResult[count];

        for (int i = 0; i < count; i++) {
            results[i] = tempMatches[i];
        }

        return results;
    }

    // Calculate the matching score out of 100
    public int calculateMatchingScore(ItemReport lostReport,ItemReport foundReport) {

        if (lostReport == null || foundReport == null) {
            return 0;
        }

        if (lostReport.getReportType() != ReportType.LOST || foundReport.getReportType() != ReportType.FOUND) {
            return 0;
        }

        if (lostReport.getReportId() == foundReport.getReportId()) {
            return 0;
        }

        int score = 0;

        score += calculateNameScore(lostReport.getItemName(), foundReport.getItemName());

        score += calculateCategoryScore(lostReport.getCategory(),foundReport.getCategory());

        score += calculateLocationScore(lostReport.getLocation(),foundReport.getLocation());

        score += calculateDescriptionScore(lostReport.getDescription(),foundReport.getDescription());

        return score;
    }

    // Item Name: 40 points
    private int calculateNameScore(String lostName, String foundName) {

        if (lostName == null || foundName == null) {
            return 0;
        }

        String first = lostName.trim().toLowerCase();
        String second = foundName.trim().toLowerCase();

        if (first.isEmpty() || second.isEmpty()) {
            return 0;
        }

        if (first.equals(second)) {
            return 40;
        }

        if (first.contains(second) || second.contains(first)) {
            return 20;
        }

        return 0;
    }

    // Category: 25 points
    private int calculateCategoryScore(String lostCategory,
                                       String foundCategory) {

        if (lostCategory == null || foundCategory == null) {
            return 0;
        }

        if (lostCategory.trim().equalsIgnoreCase(
                foundCategory.trim())) {
            return 25;
        }

        return 0;
    }

    // Location: 25 points
    private int calculateLocationScore(String lostLocation,
                                       String foundLocation) {

        if (lostLocation == null || foundLocation == null) {
            return 0;
        }

        String first = lostLocation.trim().toLowerCase();
        String second = foundLocation.trim().toLowerCase();

        if (first.isEmpty() || second.isEmpty()) {
            return 0;
        }

        if (first.equals(second)) {
            return 25;
        }

        if (first.contains(second) || second.contains(first)) {
            return 12;
        }

        return 0;
    }

    // Description keywords: 10 points
    private int calculateDescriptionScore(String lostDescription,
                                           String foundDescription) {

        if (lostDescription == null || foundDescription == null) {
            return 0;
        }

        String[] lostWords = lostDescription.toLowerCase()
                .split("[\\s,.;:!?()\\-]+");

        String[] foundWords = foundDescription.toLowerCase()
                .split("[\\s,.;:!?()\\-]+");

        int uniqueCount = 0;
        int matchedCount = 0;

        for (int i = 0; i < lostWords.length; i++) {

            String word = lostWords[i];

            if (word.isEmpty()) {
                continue;
            }

            // Skip repeated words
            boolean alreadyCounted = false;

            for (int j = 0; j < i; j++) {
                if (word.equals(lostWords[j])) {
                    alreadyCounted = true;
                    break;
                }
            }

            if (alreadyCounted) {
                continue;
            }

            uniqueCount++;

            // Check whether the word exists in found description
            for (int j = 0; j < foundWords.length; j++) {
                if (word.equals(foundWords[j])) {
                    matchedCount++;
                    break;
                }
            }
        }

        if (uniqueCount == 0) {
            return 0;
        }

        return (matchedCount * 10) / uniqueCount;
    }
    
}
