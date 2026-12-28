/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostlinkproject;

/**
 *
 * @author Family
 */
public class SortingService {
    // Sort reports by ID in ascending order
    public void sortById(ItemReport[] reports) {

        if (reports == null || reports.length < 2) {
            return;
        }

        for (int i = 0; i < reports.length - 1; i++) {

            for (int j = 0; j < reports.length - 1 - i; j++) {

                if (reports[j].getReportId()
                        > reports[j + 1].getReportId()) {

                    ItemReport temp = reports[j];
                    reports[j] = reports[j + 1];
                    reports[j + 1] = temp;
                }
            }
        }
    }

    // Sort reports by item name in alphabetical order
    public void sortByName(ItemReport[] reports) {

        if (reports == null || reports.length < 2) {
            return;
        }

        for (int i = 0; i < reports.length - 1; i++) {

            for (int j = 0; j < reports.length - 1 - i; j++) {

                String first = reports[j].getItemName();
                String second = reports[j + 1].getItemName();

                if (first.compareToIgnoreCase(second) > 0) {

                    ItemReport temp = reports[j];
                    reports[j] = reports[j + 1];
                    reports[j + 1] = temp;
                }
            }
        }
    }

    // Return the top three matching results
    // sorted by score in descending order
    public MatchResult[] getTopThreeMatches(MatchResult[] matches) {

        if (matches == null || matches.length == 0) {
            return new MatchResult[0];
        }

        // Create a copy to preserve the original array
        MatchResult[] sorted = new MatchResult[matches.length];

        for (int i = 0; i < matches.length; i++) {
            sorted[i] = matches[i];
        }

        // Bubble Sort in descending order
        for (int i = 0; i < sorted.length - 1; i++) {

            for (int j = 0; j < sorted.length - 1 - i; j++) {

                if (sorted[j].getMatchingScore()
                        < sorted[j + 1].getMatchingScore()) {

                    MatchResult temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }

        // Determine the number of results to return
        int resultCount = Math.min(3, sorted.length);

        MatchResult[] topThree = new MatchResult[resultCount];

        for (int i = 0; i < resultCount; i++) {
            topThree[i] = sorted[i];
        }

        return topThree;
    }
}
