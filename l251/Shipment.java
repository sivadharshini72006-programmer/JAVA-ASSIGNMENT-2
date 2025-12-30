package l251;
import java.util.*;

public class Shipment {
	 private String shipId;
	    private String destination;
	    private List<Item> items;
	    private String status;
	    private String carrier;

	    public Shipment(String shipId, String destination, String carrier) {
	        this.shipId = shipId;
	        this.destination = destination;
	        this.carrier = carrier;
	        this.items = new ArrayList<>();
	        this.status = "CREATED";
	    }


public void addItem(Item item, int qty) {
    if (item.pickPack(qty)) {
        items.add(item);
        System.out.println(qty + " units of " + item.getName() + " added to shipment.");
    } else {
        System.out.println("Not enough stock for: " + item.getName());
    }
}

public void updateStatus(String status) {
    this.status = status;
    System.out.println("Shipment status updated to: " + status);
}
public double calculateTotalShipping() {
    double total = 0;
    for (Item i : items) {
        total += i.shippingCost(i.getWeight(), 100, true);
    }
    return total;
}

public void showShipmentDetails() {
    System.out.println("--- Shipment " + shipId + " ---");
    System.out.println("Destination: " + destination + " | Carrier: " + carrier);
    System.out.println("Status: " + status);
    for (Item i : items) {
        System.out.println("Item: " + i.getName());
    }
    System.out.println("Total Shipping Cost: " + calculateTotalShipping());
}
}
