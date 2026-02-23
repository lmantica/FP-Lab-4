/**
 * This is for Lab Sheet 4 (2024) Task 1
 *
 * This is the new bank (or cash) account as asset
 *
 * @author ianw, bernhard
 */
public class CashAccount extends Asset {

    private String accountNumber;
    private String sortCode;

    public CashAccount(String name, String accountNumber, String sortCode) {
        super(name, new Sterling(0));
        this.accountNumber = accountNumber;
        this.sortCode = sortCode;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getSortCode() {
        return sortCode;
    }

    public void makeTransaction(Sterling change) {
        setValue(change.addToValue(getValue()));
        // Note we could also have written
        //         super.setValue(change.addToValue(getValue()));
        // but this is not needed here as there is no overriding of setValue().
        // Note also that getValue() methods exists in Sterling and Asset,
        // that's not a problem as different classes have different
        // name spaces.
    }

    @Override
    public String toString() {
        return "CashAccount asset value: " + getValue();
    }

}
