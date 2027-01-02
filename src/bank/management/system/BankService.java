package bank.management.system;

public final class BankService {

    private BankService() {
    }

    public static boolean isValidAmount(String number) {
        if (number == null) {
            return false;
        }
        try {
            return Integer.parseInt(number.trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static int balanceAfter(int balance, String type, int amount) {
        if ("Deposited".equals(type)) {
            return balance + amount;
        }
        if ("Debited".equals(type)) {
            return balance - amount;
        }
        return balance;
    }

    public static boolean hasSufficientBalance(int balance, int amount) {
        return amount > 0 && amount <= balance;
    }
}
