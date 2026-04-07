package com.bptn.mini_banking_app.service;

import com.bptn.mini_banking_app.model.AccountModel;
import org.junit.jupiter.api.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class BankServiceTest {

    private BankService bank;
    private AccountModel acc1;
    private AccountModel acc2;

    @BeforeEach
    void setUp() {
        bank = new BankService();
        acc1 = bank.createAccount("Alice", "1111");
        acc2 = bank.createAccount("Bob", "2222");
        acc1.personalDeposit(500);
        acc2.personalDeposit(1000);
    }

    @Test
    void testCreateAccountUnique() {
        AccountModel acc3 = bank.createAccount("Charlie", "3333");
        assertNotNull(acc3);
        assertTrue(acc3.getAccountNumber().startsWith("610"));
        assertNotEquals(acc1.getAccountNumber(), acc3.getAccountNumber());
    }

    @Test
    void testFindById() {
        AccountModel found = bank.findById(acc1.getAccountNumber());
        assertEquals(acc1.getOwner(), found.getOwner());
    }

    @Test
    void testFindByName() {
        List<AccountModel> result = bank.findByName("Alice");
        assertEquals(1, result.size());
        assertEquals("Alice", result.get(0).getOwner());

        result = bank.findByName("NonExistent");
        assertTrue(result.isEmpty());
    }

    @Test
    void testGetAllAccounts() {
        Collection<AccountModel> all = bank.getAllAccounts();
        assertTrue(all.contains(acc1));
        assertTrue(all.contains(acc2));
    }

    @Test
    void testTransferSuccess() {
        boolean success = bank.transfer(acc1, acc2, 200);
        assertTrue(success);
        assertEquals(300, acc1.getBalance());
//        assertEquals(1200, acc2.getBalance());
    }

    @Test
    void testTransferInsufficientFunds() {
        boolean success = bank.transfer(acc1, acc2, 1000);
        assertFalse(success);
        assertEquals(500, acc1.getBalance());
        assertEquals(1000, acc2.getBalance());
    }

    @Test
    void testValidateAccountNumber() {
        String valid = acc1.getAccountNumber();
        assertTrue(bank.validateAccountNumber(valid, "CIBC"));

        // Invalid length
        assertFalse(bank.validateAccountNumber("123", "CIBC"));
        // Non-digit
        assertFalse(bank.validateAccountNumber("610ABCDEF0", "CIBC"));
        // Wrong prefix
        assertFalse(bank.validateAccountNumber("5121234567", "CIBC"));
    }
}
