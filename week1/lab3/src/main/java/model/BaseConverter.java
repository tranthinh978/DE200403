package model;

public class BaseConverter {

    // Chuyển đổi từ baseFrom sang baseTo
    public String convert(String number, int baseFrom, int baseTo) {
        try {
            // Đổi về hệ 10 trước
            int decimalValue = Integer.parseInt(number, baseFrom);

            // Từ decimal đổi sang baseTo
            return switch (baseTo) {
                case 2 -> Integer.toBinaryString(decimalValue);
                case 10 -> String.valueOf(decimalValue);
                case 16 -> Integer.toHexString(decimalValue).toUpperCase();
                default -> "Unsupported base!";
            };
        } catch (NumberFormatException e) {
            return "Invalid number for base " + baseFrom;
        }
    }
}
