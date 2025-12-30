package l251;
	import java.util.Date;

	public class WarehouseAppMain {

	    public static void main(String[] args) {

	        Warehouse wh = new Warehouse("W1", "COIMBATORE", 10);
	        LogisticsService ls = new LogisticsService();

	        Item tv = new FragileItem("SKU100", "LED TV", 30000, 5, 15);
	        Item apple = new PerishableItem("SKU300", "SAMSUNG", 200, 50, 1, new Date());

	        ls.processInbound(wh, tv);
	        ls.processInbound(wh, apple);

	        wh.showInventory();

	        Shipment s1 = ls.createShipment("SHP1", "BANGALORE", "DHL");
	        s1.addItem(tv, 2);
	        s1.addItem(apple, 10);

	        s1.showShipmentDetails();

	        ls.dispatchShipment(s1);
	        ls.deliverShipment(s1);

	        s1.showShipmentDetails();
	        wh.showInventory();
	    }
	}



