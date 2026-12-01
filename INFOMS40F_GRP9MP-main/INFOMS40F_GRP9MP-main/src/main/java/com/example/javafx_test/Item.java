package com.example.javafx_test;

public class Item {
    private int itemCode;
    private String itemName;
    private String itemDesc;
    private int itemCost;
    private String itemCat;
    private boolean itemActive;

    public Item(int itemCode, String itemName, String itemDesc, int itemCost, String itemCat, boolean itemActive) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.itemDesc = itemDesc;
        this.itemCost = itemCost;
        this.itemCat = itemCat;
        this.itemActive = itemActive;
    }

    public int getItemCode() { return itemCode; }

    public String getItemName() { return itemName; }

    public String getItemDesc() { return itemDesc; }

    public int getItemCost() { return itemCost; }

    public String getItemCat() { return itemCat; }

    public boolean isItemActive() { return itemActive; }
}
