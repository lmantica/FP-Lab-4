import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * @author ianw, bernhard
 */
public class PropertyTest {

    public static final String ADDR = "Chichester Building, University of Sussex, BN1 9QH";
    public static final String NAME = "Chichester";
    public static final Sterling VAL = new Sterling(100);
    public static final Sterling NEW_VAL = new Sterling(1000);
    private Property prop;

    @Before
    public void setUp() {
        prop = new Property(NAME, VAL, ADDR);
    }

    @Test
    public void testPropertyName() {
        assertEquals("Chichester", prop.getName());
    }

    @Test
    public void testPropertyAddress() {
        assertEquals(ADDR, prop.getAddress());
        prop.setAddress("Narnia");
        assertEquals("Narnia", prop.getAddress());
    }

    @Test
    public void testPropertyValue() {
        assertEquals(new Sterling(100), prop.getValue());
        prop.setValue(new Sterling(30000));
        assertEquals(new Sterling(30000), prop.getValue());
    }
    @Test
    public void testToString() {
        assertEquals("Property asset value: " + VAL, prop.toString());
        prop.setValue(NEW_VAL);
        assertEquals("Property asset value: " + NEW_VAL, prop.toString());
    }

}
