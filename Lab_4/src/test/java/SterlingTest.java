import org.junit.Test;

import static org.junit.Assert.*;

/**
 * @author ianw, bernhard
 */
public class SterlingTest {

    @Test
    public void testCreation() {
        Sterling s = new Sterling(7);
        int v = s.getValue();
        assertEquals(7, v);
    }

    @Test
    public void testAddition() {
        Sterling s = new Sterling(7);
        Sterling s1 = new Sterling(3);
        Sterling s2 = s.addToValue(s1);
        assertEquals(7 + 3, s2.getValue());
    }

    @Test
    public void testAdditionZero() {
        Sterling s = new Sterling(7);
        Sterling s1 = new Sterling(0);
        Sterling s2 = s.addToValue(s1);
        assertEquals(7, s2.getValue());
    }

    @Test
    public void testMultiply() {
        Sterling s = new Sterling(5);
        Sterling s1 = s.multiplyBy(4);
        assertEquals(5 * 4, s1.getValue());
    }

    @Test
    public void testMultiplyByZero() {
        Sterling s = new Sterling(5);
        Sterling s1 = s.multiplyBy(0);
        assertEquals(0, s1.getValue());
    }

    @Test
    public void testEquality() {
        Sterling s5 = new Sterling(5);
        Sterling s4 = new Sterling(4);
        Sterling t5 = new Sterling(5);
        assertEquals(s5, s5);

        assertNotEquals(null, s5);
        assertNotEquals(s5, s4);
        assertEquals(t5, s5);
    }

}
