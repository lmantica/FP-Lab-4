import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * @author ianw, bernhard
 */
public class CashAccountTest {

    static final String CHEQUE = "Cheque";
    static final String ACCOUNT = "1111111";
    static final String SORT_CODE = "11-02-21";
    private CashAccount ca1;

    @Before
    public void setUp() {
        ca1 = new CashAccount(CHEQUE, ACCOUNT, SORT_CODE);
    }

    @Test
    public void testAccountGetters() {
        assertEquals(new Sterling(0), ca1.getValue());
        assertEquals(CHEQUE, ca1.getName());
        assertEquals(ACCOUNT, ca1.getAccountNumber());
        assertEquals(SORT_CODE, ca1.getSortCode());
    }

    @Test
    public void testAccountDepositAndWithdraw() {
        ca1.makeTransaction(new Sterling(20));
        assertEquals(new Sterling(20), ca1.getValue());
        ca1.makeTransaction(new Sterling(-5));
        assertEquals(new Sterling(20 - 5), ca1.getValue());
    }

    @Test
    public void testToString() {
        assertEquals("CashAccount asset value: " + ca1.getValue(), ca1.toString());
        ca1.setValue(new Sterling(5000));
        assertEquals("CashAccount asset value: " + ca1.getValue(), ca1.toString());
    }

}
