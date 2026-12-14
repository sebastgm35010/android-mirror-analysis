package net.easyconn.carman.utils;

import java.util.Random;

/* JADX INFO: loaded from: classes8.dex */
public class WifiApUtils {
    private static final int[] NETWORK_SUFFIX = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
    private static final char[] PASSWORD = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0'};
    public static final String PREFIX = "Easyconn_AP-";

    static String generateNetworkName() {
        int length = NETWORK_SUFFIX.length;
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i7 = 0; i7 < 4; i7++) {
            sb.append(NETWORK_SUFFIX[random.nextInt(length)]);
        }
        return PREFIX + ((Object) sb);
    }

    static String generatePassphrase() {
        int length = PASSWORD.length;
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i7 = 0; i7 < 12; i7++) {
            sb.append(PASSWORD[random.nextInt(length)]);
        }
        return sb.toString();
    }
}
