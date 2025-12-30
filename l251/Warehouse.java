package l251;
import java.util.*;

public class Warehouse {
	
	    private String whId;
	    private String location;
	    private int capacity;
	    private List<Item> inventory;

	    public Warehouse(String whId, String location, int capacity) {
	        this.whId = whId;
	        this.location = location;
	        this.capacity = capacity;
	        this.inventory = new ArrayList<>();
	    }

	    public void addItem(Item item) {
	        if (inventory.size() < capacity) {
	            inventory.add(item);
	            System.out.println("Item added to warehouse: " + item.getName());
	        } else {
	            System.out.println("Warehouse is full!");
	        }
	    }


	public void showInventory() {
        System.out.println("--- Warehouse Inventory ---");
        for (Item item : inventory) {
            System.out.println(item);
        }
    }
}
	
