package cyberforce.eatm;

import org.junit.Test;
import static org.junit.Assert.*;

/** Automated unit tests for ATMValidator using JUnit 4. */
public class ATMValidatorTest {

    // Deposit tests
    @Test public void depositAcceptsPositiveAmount() {
        assertTrue(ATMValidator.isValidAmount("500"));
    }

    @Test public void depositRejectsZero() {
        assertFalse(ATMValidator.isValidAmount("0"));
    }

    @Test public void depositRejectsNegativeAmount() {
        assertFalse(ATMValidator.isValidAmount("-100"));
    }

    @Test public void depositRejectsTextAndEmptyInput() {
        assertFalse(ATMValidator.isValidAmount("abc"));
        assertFalse(ATMValidator.isValidAmount(""));
    }

    // Withdrawal tests
    @Test public void withdrawalAllowsAmountWithinBalance() {
        assertTrue(ATMValidator.canWithdraw(5000, 2000));
    }

    @Test public void withdrawalAllowsExactBalance() {
        assertTrue(ATMValidator.canWithdraw(2000, 2000));
    }

    @Test public void withdrawalRejectsInsufficientBalance() {
        assertFalse(ATMValidator.canWithdraw(1000, 1500));
    }

    @Test public void withdrawalRejectsNegativeAndOverLimitAmounts() {
        assertFalse(ATMValidator.canWithdraw(20000, -100));
        assertFalse(ATMValidator.canWithdraw(20000, 10001));
    }

    // FastCash tests
    @Test public void fastCashAcceptsAllPresetAmounts() {
        assertTrue(ATMValidator.isFastCashAmount(100));
        assertTrue(ATMValidator.isFastCashAmount(500));
        assertTrue(ATMValidator.isFastCashAmount(1000));
        assertTrue(ATMValidator.isFastCashAmount(2000));
        assertTrue(ATMValidator.isFastCashAmount(5000));
        assertTrue(ATMValidator.isFastCashAmount(10000));
    }

    @Test public void fastCashRejectsAmountNotOnPresetList() {
        assertFalse(ATMValidator.isFastCashAmount(300));
    }

    @Test public void fastCashChecksAvailableBalance() {
        assertTrue(ATMValidator.canWithdraw(1000, 500));
        assertFalse(ATMValidator.canWithdraw(400, 500));
    }

    // Balance enquiry tests
    @Test public void balanceAddsDeposits() {
        assertEquals(1500, ATMValidator.calculateBalance(
                new String[]{"Deposit", "Deposit"}, new int[]{500, 1000}));
    }

    @Test public void balanceSubtractsWithdrawals() {
        assertEquals(700, ATMValidator.calculateBalance(
                new String[]{"Deposit", "Withdrawl"}, new int[]{1000, 300}));
    }

    @Test public void balanceCalculatesMultipleTransactions() {
        assertEquals(1200, ATMValidator.calculateBalance(
                new String[]{"Deposit", "Withdrawl", "Deposit", "Withdrawl"},
                new int[]{2000, 500, 300, 600}));
    }

    @Test public void balanceIsZeroWithoutTransactions() {
        assertEquals(0, ATMValidator.calculateBalance(new String[]{}, new int[]{}));
    }

    // PIN change tests
    @Test public void pinChangeAcceptsMatchingFourDigitPins() {
        assertTrue(ATMValidator.isValidPinChange("1234", "1234"));
    }

    @Test public void pinChangeRejectsDifferentPins() {
        assertFalse(ATMValidator.isValidPinChange("1234", "4321"));
    }

    @Test public void pinChangeRejectsWrongFormatAndEmptyPin() {
        assertFalse(ATMValidator.isValidPinChange("123", "123"));
        assertFalse(ATMValidator.isValidPinChange("12a4", "12a4"));
        assertFalse(ATMValidator.isValidPinChange("", ""));
    }

    // Login credential comparison tests
    @Test public void loginAcceptsMatchingCredentials() {
        assertTrue(ATMValidator.isValidLogin("1234567890123456", "1234",
                "1234567890123456", "1234"));
    }

    @Test public void loginRejectsIncorrectPin() {
        assertFalse(ATMValidator.isValidLogin("1234567890123456", "9999",
                "1234567890123456", "1234"));
    }

    @Test public void loginRejectsIncorrectCardNumber() {
        assertFalse(ATMValidator.isValidLogin("1111111111111111", "1234",
                "1234567890123456", "1234"));
    }

    @Test public void loginRejectsEmptyCredentials() {
        assertFalse(ATMValidator.isValidLogin("", "", "1234567890123456", "1234"));
    }
}
