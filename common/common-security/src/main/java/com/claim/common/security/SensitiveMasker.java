package com.claim.common.security;

public final class SensitiveMasker {

    private SensitiveMasker() {
    }

    public static String plate(String plate) {
        if (plate == null || plate.length() < 3) {
            return "***";
        }
        return plate.substring(0, 2) + "***" + plate.substring(plate.length() - 1);
    }

    public static String phone(String phone) {
        if (phone == null || phone.length() < 7) {
            return "****";
        }
        return phone.substring(0, 3) + "****" + phone.substring(phone.length() - 4);
    }

    public static String idCard(String idCard) {
        if (idCard == null || idCard.length() < 8) {
            return "********";
        }
        return idCard.substring(0, 3) + "***********" + idCard.substring(idCard.length() - 4);
    }
}
