import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * @author ianw, bernhard
 */
public class ShareHoldingTest {

    ShareHolding amazon;

    @Before
    public void setUp() {
        amazon = new ShareHolding("Amazon", new Sterling(1), 10);
    }

    @Test
    public void testGetters() {
        assertEquals("Amazon", amazon.getName());
        assertEquals(1, amazon.getPrice().getValue());
        assertEquals(10, amazon.getQuantity());
        assertEquals(10, amazon.getValue().getValue());
    }

    @Test
    public void testSetPrize() {
        amazon.setValue(new Sterling(50));
        assertEquals(50, amazon.getValue().getValue());
        amazon.setValue(new Sterling(70));
        assertEquals(70, amazon.getValue().getValue());
    }

    @Test
    public void testSetQuantity() {
        amazon.setQuantity(11);
        assertEquals(11, amazon.getQuantity());
        amazon.setQuantity(24);
        assertEquals(24, amazon.getQuantity());
    }

    @Test
    public void testToString() {
        assertEquals("ShareHolding asset value: " + amazon.getValue(), amazon.toString());
        amazon.setQuantity(100);
        assertEquals("ShareHolding asset value: " + amazon.getValue(), amazon.toString());
    }

    @Test
    public void testToStringOverloaded() {
        assertEquals("ShareHolding asset: " + amazon.getQuantity() + " x " + amazon.getPrice() + " = " + amazon.getValue(), amazon.toString("="));
        amazon.setQuantity(100);
        assertEquals("ShareHolding asset: " + amazon.getQuantity() + " x " + amazon.getPrice() + " = " + amazon.getValue(), amazon.toString("="));
    }

}
