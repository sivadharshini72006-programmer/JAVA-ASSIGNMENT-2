package l251;
import java.util.Date;



public class PerishableItem extends Item {
	    private Date expiryDate;

	    public PerishableItem(String sku, String name, double unitPrice,
	                           int qtyOnHand, double weight, Date expiryDate) {
	        super(sku, name, unitPrice, qtyOnHand, weight);
	        this.expiryDate = expiryDate;
	    }

	    @Override
	    public boolean pickPack(int qty) {
	        System.out.println("Check expiry date before packing perishable!");
	        return super.pickPack(qty);
	    }

	    @Override
	    public double shippingCost(double weight, double distance, boolean priority) {
	        return super.shippingCost(weight, distance, priority) + 15;
	    }
	

}
