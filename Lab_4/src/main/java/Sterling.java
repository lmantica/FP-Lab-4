import java.util.Objects;

/**
 * This is for Lab Sheet 4
 *
 * This is the Sterling class again from last time
 * No Euro and Money classes are provided in this package,
 * as these things don't work well with subclasses
 * we have another version of those in the next Lab.
 *
 * @author ianw, bernhard
 */
public class Sterling {

    private int value;

    public Sterling(int i) {
        this.value = i;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public Sterling addToValue(Sterling s1) {
        return new Sterling(this.value + s1.getValue());
    }

    // The following we need to compute the total value of a portfolio!
    // even if not explicitly mentioned in spec.
    public Sterling multiplyBy(int v) {
        return new Sterling(getValue() * v);
    }

    // equals and hashCode could be auto generated, they are here ;-)
    // we use of course the value field
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Sterling sterling = (Sterling) o;
        return value == sterling.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return "£" + value;
    }

}
