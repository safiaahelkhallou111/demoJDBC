package org.example.demo;

import org.example.TestData;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoginSecuriseTest {

    @BeforeAll
    static void reset() throws Exception {
        TestData.reset();
    }

    @Test
    void loginNormal_ok() throws Exception {
        assertTrue(LoginSecurise.login("admin", "Adm!n2026"));
    }

    @Test
    void mauvaisPwd_refuse() throws Exception {
        assertFalse(LoginSecurise.login("admin", "ghalat"));
    }

    @Test
    void tautologie_refusee() throws Exception {
        assertFalse(LoginSecurise.login("admin", "' OR '1'='1"));
    }

    @Test
    void commentaire_refuse() throws Exception {
        assertFalse(LoginSecurise.login("admin'-- ", "nimporte"));
    }
}
