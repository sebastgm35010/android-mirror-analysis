package com.huawei.secure.android.common.encrypt.hash;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public abstract class PBKDF2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44733a = "PBKDF2";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f44734b = "PBKDF2WithHmacSHA1";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f44735c = "PBKDF2WithHmacSHA256";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f44736d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f44737e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f44738f = 16;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f44739g = 32;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f44740h = 10000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f44741i = 1000;

    private static byte[] a(char[] cArr, byte[] bArr, int i7, int i8, boolean z6) {
        try {
            return (z6 ? SecretKeyFactory.getInstance(f44735c) : SecretKeyFactory.getInstance(f44734b)).generateSecret(new PBEKeySpec(cArr, bArr, i7, i8)).getEncoded();
        } catch (NoSuchAlgorithmException e7) {
            e = e7;
            b.b(f44733a, "pbkdf exception : " + e.getMessage());
            return new byte[0];
        } catch (InvalidKeySpecException e8) {
            e = e8;
            b.b(f44733a, "pbkdf exception : " + e.getMessage());
            return new byte[0];
        }
    }

    public static byte[] pbkdf2(char[] cArr, byte[] bArr, int i7, int i8) {
        return a(cArr, bArr, i7, i8, false);
    }

    @Deprecated
    public static String pbkdf2Encrypt(String str) {
        return pbkdf2Encrypt(str, 10000);
    }

    public static String pbkdf2EncryptNew(String str) {
        return pbkdf2EncryptNew(str, 10000);
    }

    public static byte[] pbkdf2SHA256(char[] cArr, byte[] bArr, int i7, int i8) {
        byte[] bArr2 = new byte[0];
        if (Build.VERSION.SDK_INT >= 26) {
            return a(cArr, bArr, i7, i8, true);
        }
        b.b(f44733a, "system version not high than 26");
        return bArr2;
    }

    @Deprecated
    public static boolean validatePassword(String str, String str2) {
        return validatePassword(str, str2, 10000);
    }

    public static boolean validatePasswordNew(String str, String str2) {
        return validatePasswordNew(str, str2, 10000);
    }

    @Deprecated
    public static String pbkdf2Encrypt(String str, int i7) {
        return pbkdf2Encrypt(str, EncryptUtil.generateSecureRandom(8), i7, 32);
    }

    public static String pbkdf2EncryptNew(String str, int i7) {
        return pbkdf2EncryptNew(str, EncryptUtil.generateSecureRandom(16), i7, 32);
    }

    @Deprecated
    public static boolean validatePassword(String str, String str2, int i7) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str2.length() < 16) {
            return false;
        }
        return a(pbkdf2(str.toCharArray(), HexUtil.hexStr2ByteArray(str2.substring(0, 16)), i7, 256), HexUtil.hexStr2ByteArray(str2.substring(16)));
    }

    public static boolean validatePasswordNew(String str, String str2, int i7) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str2.length() < 32) {
            return false;
        }
        String strSubstring = str2.substring(0, 32);
        return a(Build.VERSION.SDK_INT < 26 ? pbkdf2(str.toCharArray(), HexUtil.hexStr2ByteArray(strSubstring), i7, 256) : pbkdf2SHA256(str.toCharArray(), HexUtil.hexStr2ByteArray(strSubstring), i7, 256), HexUtil.hexStr2ByteArray(str2.substring(32)));
    }

    @Deprecated
    public static String pbkdf2Encrypt(String str, byte[] bArr, int i7, int i8) {
        if (TextUtils.isEmpty(str)) {
            b.b(f44733a, "pwd is null.");
            return "";
        }
        if (i7 < 1000) {
            b.b(f44733a, "iterations times is not enough.");
            return "";
        }
        if (bArr == null || bArr.length < 8) {
            b.b(f44733a, "salt parameter is null or length is not enough");
            return "";
        }
        if (i8 < 32) {
            b.b(f44733a, "cipherLen length is not enough");
            return "";
        }
        return HexUtil.byteArray2HexStr(bArr) + HexUtil.byteArray2HexStr(pbkdf2(str.toCharArray(), bArr, i7, i8 * 8));
    }

    public static String pbkdf2EncryptNew(String str, byte[] bArr, int i7, int i8) {
        byte[] bArrPbkdf2SHA256;
        if (TextUtils.isEmpty(str)) {
            b.b(f44733a, "pwd is null.");
            return "";
        }
        if (i7 < 1000) {
            b.b(f44733a, "iterations times is not enough.");
            return "";
        }
        if (bArr == null || bArr.length < 16) {
            b.b(f44733a, "salt parameter is null or length is not enough");
            return "";
        }
        if (i8 < 32) {
            b.b(f44733a, "cipherLen length is not enough");
            return "";
        }
        if (Build.VERSION.SDK_INT < 26) {
            b.c(f44733a, "sha 1");
            bArrPbkdf2SHA256 = pbkdf2(str.toCharArray(), bArr, i7, i8 * 8);
        } else {
            b.c(f44733a, "sha 256");
            bArrPbkdf2SHA256 = pbkdf2SHA256(str.toCharArray(), bArr, i7, i8 * 8);
        }
        return HexUtil.byteArray2HexStr(bArr) + HexUtil.byteArray2HexStr(bArrPbkdf2SHA256);
    }

    private static boolean a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return false;
        }
        int length = bArr.length ^ bArr2.length;
        for (int i7 = 0; i7 < bArr.length && i7 < bArr2.length; i7++) {
            length |= bArr[i7] ^ bArr2[i7];
        }
        return length == 0;
    }
}
