import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * @author ianw, bernhard
 */
public class PortfolioTest {

    static final String ADDR = "Chichester Building, University of Sussex, BN1 9QH";
    static final String NAME = "Chichester";
    static final Sterling VAL = new Sterling(100);
    static final String CHEQUE = "Cheque";
    static final String ACCOUNT = "1111111";
    static final String SORT_CODE = "11-02-21";
    ShareHolding amazon, facebook, google, hmv, hmv2;
    CashAccount ca1;
    Property prop;
    Portfolio p, emptyP;

    @Before
    public void setUp() {
        amazon = new ShareHolding("Amazon", new Sterling(100), 100);
        facebook = new ShareHolding("Facebook", new Sterling(250), 50);
        google = new ShareHolding("Google", new Sterling(200), 20);
        hmv = new ShareHolding("HMV", new Sterling(1), 10);
        hmv2 = new ShareHolding("HMV", new Sterling(2), 5);
        p = new Portfolio();
        p.add(amazon);
        p.add(facebook);
        p.add(google);
        p.add(hmv);
        ca1 = new CashAccount(CHEQUE, ACCOUNT, SORT_CODE);
        prop = new Property(NAME, VAL, ADDR);
        p.add(ca1);
        p.add(prop);
        emptyP = new Portfolio();
    }

    @Test
    public void testShareByNameEmptyPortfolio() {
        assertNull(emptyP.getByName("Amazon"));
    }

    @Test
    public void testAddShare() {
        assertEquals(100, p.getByName("Amazon").getQuantity());
        assertEquals(50, p.getByName("Facebook").getQuantity());
        assertEquals(250, ((ShareHolding) p.getByName("Facebook")).getPrice().getValue());
        p.add(amazon);
        assertEquals(100 + 100, p.getByName("Amazon").getQuantity());
    }

    @Test
    public void testAddShareTwiceDifferent() {
        p.add(amazon);
        ShareHolding amazonNew = new ShareHolding("Amazon", new Sterling(200), 20);
        p.add(amazonNew);
        assertEquals(200 + 20, p.getByName("Amazon").getQuantity());
        /* Attention here with the behaviour of add for the same share name
         This was underspecified. The question is what is the share price. We assume
         here that it is the price of the new shares as "current price", but it could also be
         that you wanted to record the average buying price, in which case you would expect a different
         value namely (200*100 + 20*200)/120.
         */
        assertEquals(200, ((ShareHolding) p.getByName("Amazon")).getPrice().getValue());
    }

    @Test
    public void testTotalValueEmpty() {
        assertEquals(0, emptyP.getTotalValue().getValue());
    }

    @Test
    public void testTransactionInPortfolio() {
        ca1.makeTransaction(new Sterling(5));
        assertEquals(new Sterling(5), p.getByName(CHEQUE).getValue());
    }

    @Test
    public void testAddShareSecondTime() {
        p.add(hmv2);
        // note here that the last price is used for all shares for getValue
        assertEquals(new Sterling(2), ((ShareHolding) p.getByName("HMV")).getPrice());
        assertEquals(15, p.getByName("HMV").getQuantity());
    }

    @Test
    public void testTotalPortfolioValue() {
        assertEquals(10 * 1 + 100 * 100 + 250 * 50 + 200 * 20 + VAL.getValue(), p.getTotalValue().getValue());
        ca1.makeTransaction(new Sterling(500));
        assertEquals(10 * 1 + 100 * 100 + 250 * 50 + 200 * 20 + VAL.getValue() + 500, p.getTotalValue().getValue());
        p.add(hmv2);
        assertEquals(15 * 2 + 100 * 100 + 250 * 50 + 200 * 20 + VAL.getValue() + 500, p.getTotalValue().getValue());
    }

}