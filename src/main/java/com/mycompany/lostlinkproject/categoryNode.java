/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostlinkproject;
/*
the class reprsent one node in category tree 
we need to organize item categories hierarchically, with parent categories containing child categories
*/

public class CategoryNode {
     private final String categoryName;
    private CategoryNode firstChild;
    private CategoryNode nextSibling;  // have the same parent 

    public CategoryNode(String categoryName) {
        this.categoryName = categoryName;
        this.firstChild = null;
        this.nextSibling = null;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public CategoryNode getFirstChild() {
        return firstChild;
    }

    public CategoryNode getNextSibling() {
        return nextSibling;
    }

    public void setFirstChild(CategoryNode firstChild) {
        this.firstChild = firstChild;
    }

    public void setNextSibling(CategoryNode nextSibling) {
        this.nextSibling = nextSibling;
    }
}
