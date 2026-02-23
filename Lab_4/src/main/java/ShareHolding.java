/**
 * This is for Lab Sheet 5  Task 1
 *
 * This is the ShareHolding Class now as Asset
 *
 * !!!!!Attention!!!! since Asset hast a getValue() which supposedly
 * is the value of the entire asset, we need to distinguish
 * price and quantity which multiplies give the (total) value of the asset
 * ShareHolding.
 * This will require maintaining invariants from the superclass :)
 *
 * @author ianw, bernhard
 */

class ShareHolding extends Asset {

    private int quantity;  // quantity of individual share
    private Sterling price;  // price of an individual share

    public ShareHolding(String name, Sterling value, int quantity) {
        super(name, value.multiplyBy(quantity)); // asset value is price*quantity
        this.quantity = quantity;
        this.price = value;
    }

    public Sterling getPrice() {
        return price;
    }

    public void setPrice(Sterling price) {
        this.price = price;
        setValue(getPrice().multiplyBy(getQuantity())); //maintain value invariance for asset
    }

    @Override
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        setValue(getPrice().multiplyBy(getQuantity())); //maintain value invariance for asset
    }

    @Override
    public String toString() {
        return "ShareHolding asset value: " + getValue();
    }

    public String toString(String s) {
        return "ShareHolding asset: " + getQuantity() + " x " + getPrice() + " " + s + " " + getValue();
    }

}



