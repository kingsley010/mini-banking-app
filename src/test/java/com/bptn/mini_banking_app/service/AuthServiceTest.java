package com.bptn.mini_banking_app.service;

import com.bptn.mini_banking_app.model.AccountModel;
import org.junit.jupiter.api.*;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {

    private AuthService auth;
    private final InputStream systemIn = System.in;

    @BeforeEach
    void setUp() {
        auth = new AuthService();
    }

    @AfterEach
    void tearDown() {
        System.setIn(systemIn);
    }

    @Test
    void testAdminLoginSuccess() {
        String input = "1234\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        assertTrue(auth.adminLogin());
    }

    @Test
    void testAdminLoginFail() {
        String input = "1111\n2222\n3333\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        assertFalse(auth.adminLogin());
    }

    @Test
    void testCustomerLoginSuccess() {
        // Prepare accounts
        AccountModel acc1 = new AccountModel("6100000001", "King", "1111");
        AccountModel acc2 = new AccountModel("6100000002", "Queen", "2222");

        Collection<AccountModel> accounts = List.of(acc1, acc2);

        // Simulate input: account number + pin
        String input = "6100000001\n1111\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        AccountModel loggedIn = auth.customerLogin(accounts, "6100000001", "1111");
        assertNotNull(loggedIn);
        assertEquals("Alice", loggedIn.getOwner());
    }

    @Test
    void testCustomerLoginFail() {
        AccountModel acc1 = new AccountModel("6100000001", "King", "1111");
        Collection<AccountModel> accounts = List.of(acc1);

        // Simulate invalid input attempts
        String input = "6100000001\n0000\n6100000002\n2222\n6100000003\n3333\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        AccountModel loggedIn = auth.customerLogin(accounts, "6100000001", "0000");
        assertNull(loggedIn);
    }
}
