package l251;

public class Item {
    private String sku;
    private String name;
    private double unitPrice;
    private int qtyOnHand;
    private double weight;

    public Item(String sku, String name, double unitPrice, int qtyOnHand, double weight) {
        this.sku = sku;
        this.name = name;
        this.unitPrice = unitPrice;
        this.qtyOnHand = qtyOnHand;
        this.weight = weight;
    }

    public String getSku() { return sku; }
    public String getName() { return name; }
    public double getUnitPrice() { return unitPrice; }
    public int getQtyOnHand() { return qtyOnHand; }
    public double getWeight() { return weight; }

    public void receive(int qty) {
        qtyOnHand += qty;
    }

    public boolean pickPack(int qty) {
        if (qty <= qtyOnHand) {
            qtyOnHand -= qty;
            return true;
        }
        return false;
    }

    public double shippingCost(double weight) {
        return weight * 10;
    }

    public double shippingCost(double weight, double distance, boolean priority) {
        double base = weight * distance * 0.5;
        return priority ? base * 1.5 : base;
    }

    @Override
    public String toString() {
        return name + " [SKU: " + sku + ", Qty: " + qtyOnHand + "]";
    }
}

