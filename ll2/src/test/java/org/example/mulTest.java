package org.example;

import static org.junit.Assert.*;

public class mulTest {

    mul m = new mul();

    @org.junit.Test
    public void multy1() {
        assertEquals(21, m.multy1(7,3));
    }

    @org.junit.Test
    public void multy2() {
        assertEquals(21, m.multy2(7,3));
    }

    @org.junit.Test
    public void multy3() {
        assertEquals(21, m.multy3(7,3));
    }

    @org.junit.Test
    public void square() {
        assertEquals(100, m.square(10));

    }

    @org.junit.Test
    public void multy4() {
        assertEquals(21, m.multy4(7,3));
    }
}