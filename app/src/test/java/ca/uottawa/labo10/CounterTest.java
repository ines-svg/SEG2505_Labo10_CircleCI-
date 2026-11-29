package ca.uottawa.labo10;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CounterTest {
    @Test public void zeroUsesPlural() { assertEquals("0 clics", Counter.message(0)); }
    @Test public void oneUsesSingular() { assertEquals("1 clic", Counter.message(1)); }
    @Test public void severalClicksUsePlural() { assertEquals("2 clics", Counter.message(2)); }
    @Test(expected = IllegalArgumentException.class)
    public void rejectsNegativeCount() { Counter.message(-1); }
}
