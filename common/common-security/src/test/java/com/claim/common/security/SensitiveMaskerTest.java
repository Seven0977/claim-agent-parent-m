package com.claim.common.security;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SensitiveMaskerTest {

    @Test
    void masksPlatePhoneAndId() {
        assertTrue(SensitiveMasker.plate("粤B12345").contains("***"));
        assertEquals("138****8000", SensitiveMasker.phone("13800138000"));
        assertTrue(SensitiveMasker.idCard("110101199001011234").startsWith("110"));
    }
}
