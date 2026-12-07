package com.orangehrm.automation.utils;

import java.util.concurrent.ThreadLocalRandom;

public final class DataUtils {

    private DataUtils() {
    }

    /** Random lowercase letters, used to make new employee names unique on the shared demo site. */
    public static String randomAlpha(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append((char) ('a' + ThreadLocalRandom.current().nextInt(26)));
        }
        return sb.toString();
    }
}
