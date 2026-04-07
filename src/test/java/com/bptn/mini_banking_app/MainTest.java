package com.bptn.mini_banking_app;

import com.bptn.mini_banking_app.model.AccountModel;
import com.bptn.mini_banking_app.service.BankService;
import com.bptn.mini_banking_app.ui.AdminMenuUI;
import com.bptn.mini_banking_app.ui.CustomerMenuUI;
import org.junit.jupiter.api.*;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private final InputStream systemIn = System.in;
    private BankService bank;

    @BeforeEach
    void setUp() {
        bank = new BankService();
    }

    @AfterEach
    void tearDown() {
        System.setIn(systemIn);
    }

    @Test
    void testFullCustomerAndAdminFlow() {
        // Simulate full flow:
        // Customer Sign Up: King, PIN 1111
        // Customer Login: King
        // Deposit 500
        // Withdraw 200
        // Logout
        // Admin Login: 1234
        // View all accounts
        // Create account: Wendy, 2222
        // View all accounts
        // Logout

        String input = String.join("\n",
                // CUSTOMER SIGN UP
                "King", "1111",
                // CUSTOMER LOGIN
                "6100000000", "1111", // use first generated account number placeholder
                "2", "500",           // deposit
                "3", "200",           // withdraw
                "6",                  // logout
                // ADMIN LOGIN
                "1234",
                "2",                  // view all accounts
                "1", "Wendy", "2222",   // create account
                "2",                  // view all accounts
                "5"                   // logout
        );

        // Set the input stream
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);

        // --- CUSTOMER SIGN UP ---
        AccountModel king = bank.createAccount("King", "1111");
        assertNotNull(king);

        // --- CUSTOMER MENU ---
        CustomerMenuUI.show(bank, king);
        // King deposits 500, withdraws 200
        assertEquals(300, king.getBalance());

        // --- ADMIN MENU ---
        AdminMenuUI.show(bank);

        // Validate that Wendy's account was created
        AccountModel wendy = bank.findByName("Wendy").get(0);
        assertNotNull(wendy);
        assertEquals("2222", wendy.getPin());

        // Validate all accounts exist
        assertEquals(2, bank.getAllAccounts().size());
    }
}
