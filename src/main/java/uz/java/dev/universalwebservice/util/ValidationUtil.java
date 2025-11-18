package uz.java.dev.universalwebservice.util;

import org.springframework.stereotype.Component;

@Component
public class ValidationUtil {

    private static final String PHONE_REGEX = "^[1-9][0-9]{11,14}$";

    private static final String WALLET_REGEX = "^999\\d{13}$";

    public boolean isValidPhone(String phone) {
        if (phone == null) {
            return false;
        }
        return phone.matches(PHONE_REGEX);
    }

    public boolean isValidWallet(String walletNumber) {
        if (walletNumber == null || !walletNumber.matches(WALLET_REGEX)) {
            return false;
        }
        return isValidLuhn(walletNumber);
    }

    private boolean isValidLuhn(String number) {
        if (number == null || number.isBlank()) return false;
        if (!number.matches("\\d+")) return false; // Only digits allowed

        int sum = 0;
        boolean doubleDigit = false;

        for (int i = number.length() - 1; i >= 0; i--) {
            int digit = number.charAt(i) - '0';

            if (doubleDigit) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }

            sum += digit;
            doubleDigit = !doubleDigit;
        }

        return sum % 10 == 0;
    }
}
