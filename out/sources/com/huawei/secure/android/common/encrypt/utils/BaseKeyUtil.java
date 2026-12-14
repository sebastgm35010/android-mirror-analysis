package com.huawei.secure.android.common.encrypt.utils;

import android.annotation.SuppressLint;
import com.huawei.secure.android.common.encrypt.hash.PBKDF2;

/* JADX INFO: loaded from: classes5.dex */
public class BaseKeyUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44783a = "BaseKeyUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f44784b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f44785c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f44786d = 10000;

    private static int a(int i7, int i8, int i9) {
        if (i8 < i7) {
            i7 = i8;
        }
        return i9 < i7 ? i9 : i7;
    }

    public static String exportHexRootKey(String str, String str2, String str3, byte[] bArr, int i7, boolean z6) {
        return HexUtil.byteArray2HexStr(exportRootKey(str, str2, str3, bArr, i7, z6));
    }

    @SuppressLint({"NewApi"})
    public static byte[] exportRootKey(String str, String str2, String str3, byte[] bArr, boolean z6) {
        return exportRootKey(str, str2, str3, bArr, 16, z6);
    }

    private static boolean a(int i7) {
        return i7 >= 16;
    }

    @SuppressLint({"NewApi"})
    public static byte[] exportRootKey(String str, String str2, String str3, byte[] bArr, int i7, boolean z6) {
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str);
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str2);
        byte[] bArrHexStr2ByteArray3 = HexUtil.hexStr2ByteArray(str3);
        int iA = a(bArrHexStr2ByteArray.length, bArrHexStr2ByteArray2.length, bArrHexStr2ByteArray3.length);
        if (!a(iA, bArr)) {
            throw new IllegalArgumentException("key length must be more than 128bit.");
        }
        char[] cArr = new char[iA];
        for (int i8 = 0; i8 < iA; i8++) {
            cArr[i8] = (char) ((bArrHexStr2ByteArray[i8] ^ bArrHexStr2ByteArray2[i8]) ^ bArrHexStr2ByteArray3[i8]);
        }
        if (z6) {
            b.c(f44783a, "exportRootKey: sha256");
            return PBKDF2.pbkdf2SHA256(cArr, bArr, 10000, i7 * 8);
        }
        b.c(f44783a, "exportRootKey: sha1");
        return PBKDF2.pbkdf2(cArr, bArr, 10000, i7 * 8);
    }

    private static boolean a(int i7, byte[] bArr) {
        return a(i7) & a(bArr);
    }

    private static boolean a(byte[] bArr) {
        return bArr.length >= 16;
    }

    public static byte[] exportRootKey(String str, String str2, String str3, String str4, int i7, boolean z6) {
        return exportRootKey(str, str2, str3, HexUtil.hexStr2ByteArray(str4), i7, z6);
    }
}
