package com.huawei.hianalytics.mn.no.mn;

import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public abstract class pq {
    private static final char[] mn = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    private static byte mn(char c7) {
        return (byte) "0123456789ABCDEF".indexOf(c7);
    }

    static String mn(int i7) {
        byte[] bArr = new byte[i7];
        new SecureRandom().nextBytes(bArr);
        return mn(bArr);
    }

    static String mn(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            com.huawei.hianalytics.mn.no.qr.mn.op("HexUtil", "byteArray is empty");
            return "";
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b7 : bArr) {
            char[] cArr = mn;
            sb.append(cArr[(b7 & 240) >> 4]);
            sb.append(cArr[b7 & 15]);
        }
        return sb.toString();
    }

    static byte[] mn() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    static byte[] mn(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        int length = upperCase.length() / 2;
        char[] charArray = upperCase.toCharArray();
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 * 2;
            bArr[i7] = (byte) (mn(charArray[i8 + 1]) | (mn(charArray[i8]) << 4));
        }
        return bArr;
    }
}
