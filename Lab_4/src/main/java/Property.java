/**
 * This is for Lab Sheet 5 (2023) Task 1
 *
 * This is the new Property class of assets
 *
 * @author ianw, bernhard
 */
public class Property extends Asset {

    private String address;

    public Property(String name, Sterling value, String address) {
        super(name, value);
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // the following is the same as setValue, so not really needed
    // but since it was mentioned in the UML diagram....

    @Override
    public String toString() {
        return "Property asset value: " + getValue();
    }

}
