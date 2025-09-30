package com.example.Unit_Testing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UnitTestingApplicationTest {

    @Test
    void sub() {

        UnitTestingApplication obj= new UnitTestingApplication();
        assertEquals(5,obj.sub(10,5));

    }
}