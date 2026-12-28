/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostlinkproject;


public class CategoryTree {
    private CategoryNode root;

    public CategoryTree() {
        root = null;
        initializeCategories();
    }

    // Initialize predefined categories
    private void initializeCategories() {
        // why there is null value -> Because these categories are root categories.
        addCategory("Electronics", null);
        addCategory("Accessories", null);
        addCategory("Bags", null);
        addCategory("Clothing", null);
        addCategory("Books", null);
        addCategory("Documents", null);
        addCategory("Other", null);

        addCategory("Mobile Phones", "Electronics");
        addCategory("Laptops", "Electronics");
        addCategory("Tablets", "Electronics");
        addCategory("Headphones", "Electronics");

        addCategory("Watches", "Accessories");
        addCategory("Keys", "Accessories");
        addCategory("Wallets", "Accessories");
    }

    // Add a category under a parent category
    public boolean addCategory(String categoryName, String parentName) {
        if (categoryName == null || categoryName.trim().isEmpty()) {
            return false;
        }

        if (findCategory(categoryName) != null) {   // if the category name is exist don't add it again
            return false;
        }

        CategoryNode newNode = new CategoryNode(categoryName);
        // if there is no parent make the newnode -> parent (root)
        if (parentName == null) {
            if (root == null) {
                root = newNode;
            } else {
                CategoryNode current = root;

                while (current.getNextSibling() != null) {
                    current = current.getNextSibling();
                }

                current.setNextSibling(newNode);
            }
            return true;
        }
        
        // if the parent exist and don't have children
        CategoryNode parent = findCategory(parentName);
        if (parent == null) {
            return false;
        }

        if (parent.getFirstChild() == null) {
            parent.setFirstChild(newNode);
        } else {
            CategoryNode current = parent.getFirstChild();

            // if the parent already have chilren 
            while (current.getNextSibling() != null) {
                current = current.getNextSibling();
            }

            current.setNextSibling(newNode);
        }

        return true;
    }

    // Search for a category 
    public CategoryNode findCategory(String categoryName) {
        if (categoryName == null || categoryName.trim().isEmpty()) {
            return null;
        }

        return findCategoryRecursive(root, categoryName);
    }

    private CategoryNode findCategoryRecursive(CategoryNode node, String categoryName) {

        if (node == null) {
            return null;
        }

        if (node.getCategoryName().equalsIgnoreCase(categoryName)) {
            return node;
        }

        CategoryNode result = findCategoryRecursive(node.getFirstChild(), categoryName);

        if (result != null) {
            return result;
        }

        return findCategoryRecursive(node.getNextSibling(), categoryName);
    }

    // Display all categories
    public void displayCategories() {
        if (root == null) {
            System.out.println("No categories available.");
            return;
        }

        System.out.println("Category Tree:");
        displayRecursive(root, 0);
    }

    private void displayRecursive(CategoryNode node, int level) {
        if (node == null) {
            return;
        }

        for (int i = 0; i < level; i++) {
            System.out.print("    ");
        }

        System.out.println("- " + node.getCategoryName());

        displayRecursive(node.getFirstChild(), level + 1);
        displayRecursive(node.getNextSibling(), level);
    }

    // Count all categories 
    public int countCategories() {
        return countRecursive(root);
    }

    private int countRecursive(CategoryNode node) {
        if (node == null) {
            return 0;
        }

        return 1 + countRecursive(node.getFirstChild()) + countRecursive(node.getNextSibling());
    }

    public boolean isEmpty() {
        return root == null;
    }
}
