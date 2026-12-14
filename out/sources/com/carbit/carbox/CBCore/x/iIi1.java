package com.carbit.carbox.CBCore.x;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class iIi1 {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final char[] f867O8oO888 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static String m702O8oO888(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        int i7 = 0;
        for (byte b7 : bArr) {
            int i8 = i7 + 1;
            char[] cArr2 = f867O8oO888;
            cArr[i7] = cArr2[(b7 >>> 4) & 15];
            i7 += 2;
            cArr[i8] = cArr2[b7 & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static String m701O8oO888(String str) {
        if (str == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes(StandardCharsets.UTF_8));
            return m702O8oO888(messageDigest.digest());
        } catch (Exception unused) {
            return null;
        }
    }
}
