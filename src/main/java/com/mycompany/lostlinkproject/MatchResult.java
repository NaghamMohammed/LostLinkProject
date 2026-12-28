/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostlinkproject;


public class MatchResult {
    private final ItemReport lostReport;
    private final ItemReport foundReport;
    private final int matchingScore;

    public MatchResult(ItemReport lostReport,
                       ItemReport foundReport,
                       int matchingScore) {

        this.lostReport = lostReport;
        this.foundReport = foundReport;
        this.matchingScore = matchingScore;
    }

    public ItemReport getLostReport() {
        return lostReport;
    }

    public ItemReport getFoundReport() {
        return foundReport;
    }

    public int getMatchingScore() {
        return matchingScore;
    }

    @Override
    public String toString() {
        return "Matching Result" +
               "\n------------------------" +
               "\nLost Report ID: " + lostReport.getReportId() +
               "\nLost Item: " + lostReport.getItemName() +
               "\nFound Report ID: " + foundReport.getReportId() +
               "\nFound Item: " + foundReport.getItemName() +
               "\nMatching Score: " + matchingScore + "/100";
    }
    
}
