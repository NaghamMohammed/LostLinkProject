/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostlinkproject;


public class ItemReport {
    // attributes 
      private final int reportID;
    private final String itemName;
    private final String category;
    private final String location;
    private final String date;
    private final String description;
    private final ReportType reportType;

    public ItemReport(int reportID, String itemName, String category, String location, String date, String description, ReportType reportType) {
        this.reportID = reportID;
        this.itemName = itemName;
        this.category = category;
        this.location = location;
        this.date = date;
        this.description = description;
        this.reportType = reportType;
    }
    
    public int getReportId() {
    return reportID;
   }

    public String getItemName() {
        return itemName;
    }

    public String getCategory() {
        return category;
    }    

    public String getLocation() {
        return location;
    }

    public String getDate() {
        return date;
    }

 
    public String getDescription() {
        return description;
    }
    
    public ReportType getReportType() {
        return reportType;
    }

 
    @Override
    public String toString() {
        return "itemReport{" + "reportID=" + reportID + ", itemName=" + itemName + ", category=" + category + ", location=" + location + ", date=" + date + ", description=" + description + ", reportType=" + reportType + '}';
    }
    
    
}
