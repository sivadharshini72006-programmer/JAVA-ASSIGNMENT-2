package l251;
public class FragileItem extends Item {

	 public FragileItem(String sku, String name, double unitPrice, int qtyOnHand, double weight) {
	        super(sku, name, unitPrice, qtyOnHand, weight);
	    }

	    @Override
	    public boolean pickPack(int qty) {
	        System.out.println("Handle with care: Fragile Item!");
	        return super.pickPack(qty);
	    }

	    @Override
	    public double shippingCost(double weight, double distance, boolean priority) {
	        return super.shippingCost(weight, distance, priority) + 20;
	    }

}
