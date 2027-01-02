package bank.management.system;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankServiceTest {

    @Test
    void validAmountAcceptsPositiveWholeNumbers() {
        assertTrue(BankService.isValidAmount("1"));
        assertTrue(BankService.isValidAmount("500"));
        assertTrue(BankService.isValidAmount(" 1000 "));
    }

    @Test
    void validAmountRejectsZeroNegativeAndNonNumericInput() {
        assertFalse(BankService.isValidAmount("0"));
        assertFalse(BankService.isValidAmount("-100"));
        assertFalse(BankService.isValidAmount("10.50"));
        assertFalse(BankService.isValidAmount("abc"));
        assertFalse(BankService.isValidAmount(""));
        assertFalse(BankService.isValidAmount(null));
    }

    @Test
    void balanceAfterAddsDepositsAndSubtractsDebits() {
        assertEquals(1500, BankService.balanceAfter(1000, "Deposited", 500));
        assertEquals(700, BankService.balanceAfter(1000, "Debited", 300));
        assertEquals(0, BankService.balanceAfter(0, "Deposited", 0));
    }

    @Test
    void balanceAfterIgnoresUnknownTransactionTypes() {
        assertEquals(1000, BankService.balanceAfter(1000, "Interest", 500));
        assertEquals(1000, BankService.balanceAfter(1000, null, 500));
    }

    @Test
    void sufficientBalanceAllowsAmountUpToFullBalance() {
        assertTrue(BankService.hasSufficientBalance(1000, 1));
        assertTrue(BankService.hasSufficientBalance(1000, 1000));
    }

    @Test
    void sufficientBalanceRejectsOverdrawAndNonPositiveAmounts() {
        assertFalse(BankService.hasSufficientBalance(1000, 1001));
        assertFalse(BankService.hasSufficientBalance(0, 1));
        assertFalse(BankService.hasSufficientBalance(1000, 0));
        assertFalse(BankService.hasSufficientBalance(1000, -100));
    }
}
