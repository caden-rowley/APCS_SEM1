package pkg;
import java.util.*;

public class ShoppingCartItem {
    private String itemName;
    private double itemCost;
    private int itemQuantity;
    
    public ShoppingCartItem(){
        this.itemName = "Nothing";
    }
    
    public ShoppingCartItem(String itemName, double itemCost){
        this.itemName = itemName;
        this.itemCost = itemCost;
    }
    
    public ShoppingCartItem(String itemName, double itemCost, int itemQuantity){
        this.itemName = itemName;
        this.itemCost = itemCost;
        this.itemQuantity = itemQuantity;
    }
    
    public void cartToString(){
        System.out.println("You have " + itemQuantity + " of " + itemName + " for " + itemCost + " each.");
    }
    
    public String getItemName(){
        return itemName;
    }
    public int getQuantity(){
        return itemQuantity;
    }
    public double getTotalCost(){
        return itemQuantity * itemCost;
    }
    public double getTotalWithTax(){
        return itemQuantity * itemCost + itemQuantity * itemCost * 0.12;
    }
    public double getItemCost(){
        return this.itemCost;
    }
    public double quantityToCostCalculator(int Quantity){
        return Quantity * this.itemCost;
    }
    public boolean compareItemCost(ShoppingCartItem secondItem){
        return this.itemCost < secondItem.itemCost;
    }
    public ShoppingCartItem copyCart(){
        return new ShoppingCartItem(this.itemName, this.itemCost, this.itemQuantity);
        
            
    }
}
