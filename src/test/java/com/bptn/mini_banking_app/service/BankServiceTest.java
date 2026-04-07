package com.bptn.mini_banking_app.service;

import org.junit.jupiter.api.*;
import com.bptn.mini_banking_app.model.AccountModel;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class BankServiceTest {

    private BankService bank;
    private AccountModel transferFrom;
    private AccountModel transferTo;

    @BeforeEach
    void setUp() {
        bank = new BankService();
        transferFrom = bank.createAccount("King", "1111");
        transferTo = bank.createAccount("Queen", "2222");
        transferFrom.personalDeposit(500);
        transferTo.personalDeposit(1000);
    }

    @Test
    void testCreateAccountUnique() {
        AccountModel acc3 = bank.createAccount("Wendy", "3333");
        assertNotNull(acc3);
        assertTrue(acc3.getAccountNumber().startsWith("610"));
        assertNotEquals(transferFrom.getAccountNumber(), acc3.getAccountNumber());
    }

    @Test
    void testFindById() {
        AccountModel found = bank.findById(transferFrom.getAccountNumber());
        assertEquals(transferFrom.getOwner(), found.getOwner());
    }

    @Test
    void testFindByName() {
        List<AccountModel> result = bank.findByName("King");
        assertEquals(1, result.size());
        assertEquals("King", result.get(0).getOwner());

        result = bank.findByName("NonExistent");
        assertTrue(result.isEmpty());
    }

    @Test
    void testGetAllAccounts() {
        Collection<AccountModel> all = bank.getAllAccounts();
        assertTrue(all.contains(transferFrom));
        assertTrue(all.contains(transferTo));
    }

    @Test
    void testTransferSuccess() {
        boolean success = bank.transfer(transferFrom, transferTo, 200);
        assertTrue(success);
        assertEquals(300, transferFrom.getBalance());
    }

    @Test
    void testTransferInsufficientFunds() {
        boolean success = bank.transfer(transferFrom, transferTo, 1000);
        assertFalse(success);
        assertEquals(500, transferFrom.getBalance());
        assertEquals(1000, transferTo.getBalance());
    }

    @Test
    void testValidateAccountNumber() {
        String valid = transferFrom.getAccountNumber();
        assertTrue(bank.validateAccountNumber(valid, "CIBC"));

        // Invalid length
        assertFalse(bank.validateAccountNumber("123", "CIBC"));
        // Non-digit
        assertFalse(bank.validateAccountNumber("610ABCDEF0", "CIBC"));
        // Wrong prefix
        assertFalse(bank.validateAccountNumber("5121234567", "CIBC"));
    }
}
