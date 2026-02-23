import java.util.HashMap;

/**
 * This is the new Portfolio class of Assets
 *
 * @author ianw, bernhard
 */
public class Portfolio {
    // from Lab2 basically

    private HashMap<String, Asset> assets;

    public Portfolio() {
        assets = new HashMap<>();
    }

    public Asset getByName(String k) {
        return assets.get(k);
    }

    public void add(Asset a) {
        if (assets.containsKey(a.getName()) &&
                assets.get(a.getName()) instanceof ShareHolding &&
                a instanceof ShareHolding) {
            ShareHolding se = (ShareHolding) this.getByName(a.getName());
            se.setQuantity(se.getQuantity() + a.getQuantity()); // note that Asset needs a getQuantity method for this to work
            se.setPrice(((ShareHolding) a).getPrice());
        } else {
            assets.put(a.getName(), a);
        }
    }

    public Sterling getTotalValue() {
        Sterling total = new Sterling(0);
        for (Asset a : assets.values()) {
            total = total.addToValue(a.getValue());
        }
        return total;
    }

    // this was not required but is a bonus :-) and will help to check content
    public String toString() {
        String s = "";
        for (Object o : assets.values()) {
            s = s + o.toString() + "\n";
        }
        return s;
    }
}

