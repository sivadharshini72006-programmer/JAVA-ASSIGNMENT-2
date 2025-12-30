package l251;

public class LogisticsService {

	    public void processInbound(Warehouse wh, Item item) {
	        wh.addItem(item);
	    }

	    public Shipment createShipment(String id, String dest, String carrier) {
	        return new Shipment(id, dest, carrier);
	    }

	    public void dispatchShipment(Shipment shipment) {
	        shipment.updateStatus("IN_TRANSIT");
	    }

	    public void deliverShipment(Shipment shipment) {
	        shipment.updateStatus("DELIVERED");
	    }
	}



