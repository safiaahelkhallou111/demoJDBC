package org.example.demo;

import org.example.TestData;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoginVulnerableTest {

    @BeforeAll
    static void reset() throws Exception {
        TestData.reset();
    }

    @Test
    void loginNormal_ok() throws Exception {
        assertTrue(LoginVulnerable.login("admin", "Adm!n2026"));
    }

    @Test
    void mauvaisPwd_refuse() throws Exception {
        assertFalse(LoginVulnerable.login("admin", "ghalat"));
    }

    @Test
    void attaque_tautologie_reussit() throws Exception {
        assertTrue(LoginVulnerable.login("admin", "' OR '1'='1"));
    }

    @Test
    void attaque_commentaire_reussit() throws Exception {
        assertTrue(LoginVulnerable.login("admin'-- ", "nimporte"));
    }
}
