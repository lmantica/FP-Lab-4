import java.util.ArrayList;

/**
 * This is for Lab Sheet 4 Task 1
 */
public class DemoDispatch {

    public static void main(String[] args) {
        ArrayList<Asset> l = new ArrayList<>();
        l.add(new Asset("New", new Sterling(2)));
        l.add(new Property("Buckingham Palace", new Sterling(200000000), "London"));
        l.add(new CashAccount("Me", "123456", "7890"));
        l.add(new ShareHolding("Acme", new Sterling(200), 200));
        for (Asset a : l) {
            System.out.println(a.toString());
            // same as
            // System.out.println(a);
        }
        ShareHolding s = new ShareHolding("Acme", new Sterling(1), 10);
        // Asset s = new ShareHolding("Acme",new Sterling(1),10);
        // won't compile as Asset has no such toString method with argument
        System.out.println(s.toString("="));
    }

}
