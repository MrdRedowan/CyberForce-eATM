package cyberforce.eatm;

/**
 * Contains the small business rules used by the ATM application.
 * These methods are independent of Swing and MySQL, so JUnit can test them.
 */
public final class ATMValidator {

    private static final int MAX_WITHDRAWAL = 10000;
    private static final int[] FAST_CASH_AMOUNTS = {100, 500, 1000, 2000, 5000, 10000};

    private ATMValidator() {
        // Utility class; do not create objects.
    }

    /** Returns true when the entered amount is a positive whole number. */
    public static boolean isValidAmount(String amount) {
        if (amount == null || amount.trim().isEmpty()) {
            return false;
        }
        try {
            return Integer.parseInt(amount.trim()) > 0;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    /** Returns true when the withdrawal is positive, within the limit, and affordable. */
    public static boolean canWithdraw(int balance, int amount) {
        return amount > 0 && amount <= MAX_WITHDRAWAL && balance >= amount;
    }

    /** Returns true when amount is one of the buttons offered by FastCash. */
    public static boolean isFastCashAmount(int amount) {
        for (int preset : FAST_CASH_AMOUNTS) {
            if (preset == amount) {
                return true;
            }
        }
        return false;
    }

    /** Calculates the balance from transaction types and amounts. */
    public static int calculateBalance(String[] types, int[] amounts) {
        if (types == null || amounts == null || types.length != amounts.length) {
            throw new IllegalArgumentException("Transaction types and amounts must have the same length.");
        }

        int balance = 0;
        for (int i = 0; i < types.length; i++) {
            if (types[i] == null || amounts[i] < 0) {
                throw new IllegalArgumentException("Transaction type and amount must be valid.");
            }
            if ("Deposit".equalsIgnoreCase(types[i])) {
                balance += amounts[i];
            } else {
                // Matches the existing application: non-deposit transactions reduce balance.
                balance -= amounts[i];
            }
        }
        return balance;
    }

    /** Checks that a new PIN and its confirmation are matching four-digit numbers. */
    public static boolean isValidPinChange(String newPin, String confirmPin) {
        return newPin != null
                && confirmPin != null
                && newPin.matches("\\d{4}")
                && newPin.equals(confirmPin);
    }

    /** Compares entered login credentials with credentials retrieved from the database. */
    public static boolean isValidLogin(String enteredCard, String enteredPin,
                                       String savedCard, String savedPin) {
        return enteredCard != null && enteredPin != null
                && savedCard != null && savedPin != null
                && !enteredCard.isEmpty() && !enteredPin.isEmpty()
                && enteredCard.equals(savedCard) && enteredPin.equals(savedPin);
    }
}
