package com.huawei.secure.android.common.encrypt.utils;

import android.os.Build;
import android.util.Base64;
import android.util.Log;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.prng.SP800SecureRandomBuilder;

/* JADX INFO: loaded from: classes5.dex */
public class EncryptUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44787a = "EncryptUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f44788b = "RSA";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f44789c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f44790d = true;

    private static SecureRandom a() {
        b.a(f44787a, "generateSecureRandomNew ");
        SecureRandom instanceStrong = null;
        try {
            instanceStrong = Build.VERSION.SDK_INT >= 26 ? SecureRandom.getInstanceStrong() : SecureRandom.getInstance("SHA1PRNG");
            AESEngine aESEngine = new AESEngine();
            byte[] bArr = new byte[32];
            instanceStrong.nextBytes(bArr);
            return new SP800SecureRandomBuilder(instanceStrong, true).setEntropyBitsRequired(384).buildCTR(aESEngine, 256, bArr, false);
        } catch (NoSuchAlgorithmException unused) {
            b.b(f44787a, "NoSuchAlgorithmException");
            return instanceStrong;
        } catch (Throwable th) {
            if (f44790d) {
                b.b(f44787a, "exception : " + th.getMessage() + " , you should implementation bcprov-jdk15on library");
                f44790d = false;
            }
            return instanceStrong;
        }
    }

    public static SecureRandom genSecureRandom() {
        if (f44789c) {
            return a();
        }
        try {
            return Build.VERSION.SDK_INT >= 26 ? SecureRandom.getInstanceStrong() : SecureRandom.getInstance("SHA1PRNG");
        } catch (NoSuchAlgorithmException unused) {
            b.b(f44787a, "genSecureRandom: NoSuchAlgorithmException");
            return null;
        }
    }

    public static byte[] generateSecureRandom(int i7) {
        if (f44789c) {
            return a(i7);
        }
        byte[] bArr = new byte[i7];
        try {
            (Build.VERSION.SDK_INT >= 26 ? SecureRandom.getInstanceStrong() : SecureRandom.getInstance("SHA1PRNG")).nextBytes(bArr);
            return bArr;
        } catch (NoSuchAlgorithmException unused) {
            Log.e(f44787a, "getSecureRandomBytes: NoSuchAlgorithmException");
            return new byte[0];
        }
    }

    public static String generateSecureRandomStr(int i7) {
        return HexUtil.byteArray2HexStr(generateSecureRandom(i7));
    }

    public static PrivateKey getPrivateKey(String str) {
        try {
            try {
                return KeyFactory.getInstance(f44788b).generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str, 0)));
            } catch (GeneralSecurityException e7) {
                b.b(f44787a, "load Key Exception:" + e7.getMessage());
                return null;
            }
        } catch (IllegalArgumentException unused) {
            b.b(f44787a, "base64 decode IllegalArgumentException");
            return null;
        } catch (Exception e8) {
            b.b(f44787a, "base64 decode Exception" + e8.getMessage());
            return null;
        }
    }

    public static RSAPublicKey getPublicKey(String str) {
        try {
            try {
                return (RSAPublicKey) KeyFactory.getInstance(f44788b).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
            } catch (GeneralSecurityException e7) {
                b.b(f44787a, "load Key Exception:" + e7.getMessage());
                return null;
            }
        } catch (IllegalArgumentException unused) {
            b.b(f44787a, "base64 decode IllegalArgumentException");
            return null;
        } catch (Exception e8) {
            b.b(f44787a, "base64 decode Exception" + e8.getMessage());
            return null;
        }
    }

    public static boolean isBouncycastleFlag() {
        return f44789c;
    }

    public static void setBouncycastleFlag(boolean z6) {
        b.c(f44787a, "setBouncycastleFlag: " + z6);
        f44789c = z6;
    }

    private static byte[] a(int i7) {
        SecureRandom secureRandomA = a();
        if (secureRandomA == null) {
            return new byte[0];
        }
        byte[] bArr = new byte[i7];
        secureRandomA.nextBytes(bArr);
        return bArr;
    }
}
