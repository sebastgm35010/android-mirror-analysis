package com.google.api.client.repackaged.org.apache.commons.codec.binary;

import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes5.dex */
public class StringUtils {
    public static byte[] getBytesIso8859_1(String str) {
        return getBytesUnchecked(str, C.ISO88591_NAME);
    }

    public static byte[] getBytesUnchecked(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException e7) {
            throw newIllegalStateException(str2, e7);
        }
    }

    public static byte[] getBytesUsAscii(String str) {
        return getBytesUnchecked(str, C.ASCII_NAME);
    }

    public static byte[] getBytesUtf16(String str) {
        return getBytesUnchecked(str, C.UTF16_NAME);
    }

    public static byte[] getBytesUtf16Be(String str) {
        return getBytesUnchecked(str, "UTF-16BE");
    }

    public static byte[] getBytesUtf16Le(String str) {
        return getBytesUnchecked(str, C.UTF16LE_NAME);
    }

    public static byte[] getBytesUtf8(String str) {
        return getBytesUnchecked(str, "UTF-8");
    }

    private static IllegalStateException newIllegalStateException(String str, UnsupportedEncodingException unsupportedEncodingException) {
        return new IllegalStateException(str + ": " + unsupportedEncodingException);
    }

    public static String newString(byte[] bArr, String str) {
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException e7) {
            throw newIllegalStateException(str, e7);
        }
    }

    public static String newStringIso8859_1(byte[] bArr) {
        return newString(bArr, C.ISO88591_NAME);
    }

    public static String newStringUsAscii(byte[] bArr) {
        return newString(bArr, C.ASCII_NAME);
    }

    public static String newStringUtf16(byte[] bArr) {
        return newString(bArr, C.UTF16_NAME);
    }

    public static String newStringUtf16Be(byte[] bArr) {
        return newString(bArr, "UTF-16BE");
    }

    public static String newStringUtf16Le(byte[] bArr) {
        return newString(bArr, C.UTF16LE_NAME);
    }

    public static String newStringUtf8(byte[] bArr) {
        return newString(bArr, "UTF-8");
    }
}
