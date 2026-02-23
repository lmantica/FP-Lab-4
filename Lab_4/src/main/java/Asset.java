/**
 * This is for Lab Sheet 4 (2024) Task 1
 *
 * This is the common superclass for all assets in the portfolio
 *
 * @author ianw, bernhard
 */
public class Asset {

    private String name;
    private Sterling value;

    public Asset(String name, Sterling value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Sterling getValue() {
        return value;
    }

    public void setValue(Sterling value) {
        this.value = value;
    }

    // This we need for the add method in Portfolio
    // this is not defined in an interesting way here
    // because all subclasses will override this.
    // Later we will see that we can make this method "abstract".

    public int getQuantity() {
        return 1;
    }

}
