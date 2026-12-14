package com.huawei.secure.android.common.encrypt.keystore.aes;

import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
public class AesCbcKS {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44746a = "AesCbcKS";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f44747b = "AndroidKeyStore";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f44748c = "AES/CBC/PKCS7Padding";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f44749d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f44750e = 16;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f44751f = 256;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Map<String, SecretKey> f44752g = new HashMap();

    private static boolean a() {
        return true;
    }

    private static SecretKey b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (f44752g.get(str) == null) {
            a(str);
        }
        return f44752g.get(str);
    }

    public static String decrypt(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            b.b(f44746a, "alias or encrypt content is null");
            return "";
        }
        try {
            return new String(decrypt(str, HexUtil.hexStr2ByteArray(str2)), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            b.b(f44746a, "encrypt: UnsupportedEncodingException");
            return "";
        }
    }

    public static String encrypt(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            b.b(f44746a, "encrypt: content is null");
            return "";
        }
        try {
            return HexUtil.byteArray2HexStr(encrypt(str, str2.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException unused) {
            b.b(f44746a, "encrypt: UnsupportedEncodingException");
            return "";
        }
    }

    private static synchronized SecretKey a(String str) {
        SecretKey secretKeyGenerateKey;
        try {
            String str2 = f44746a;
            b.c(str2, "load key");
            secretKeyGenerateKey = null;
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        KeyStore keyStore = KeyStore.getInstance(f44747b);
                                        keyStore.load(null);
                                        Key key = keyStore.getKey(str, null);
                                        if (key == null || !(key instanceof SecretKey)) {
                                            b.c(str2, "generate key");
                                            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", f44747b);
                                            keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setKeySize(256).build());
                                            secretKeyGenerateKey = keyGenerator.generateKey();
                                        } else {
                                            secretKeyGenerateKey = (SecretKey) key;
                                        }
                                    } catch (IOException e7) {
                                        b.b(f44746a, "IOException: " + e7.getMessage());
                                    }
                                } catch (UnrecoverableKeyException e8) {
                                    b.b(f44746a, "UnrecoverableKeyException: " + e8.getMessage());
                                }
                            } catch (KeyStoreException e9) {
                                b.b(f44746a, "KeyStoreException: " + e9.getMessage());
                            }
                        } catch (InvalidAlgorithmParameterException e10) {
                            b.b(f44746a, "InvalidAlgorithmParameterException: " + e10.getMessage());
                        }
                    } catch (Exception e11) {
                        b.b(f44746a, "Exception: " + e11.getMessage());
                    }
                } catch (CertificateException e12) {
                    b.b(f44746a, "CertificateException: " + e12.getMessage());
                }
            } catch (NoSuchAlgorithmException e13) {
                b.b(f44746a, "NoSuchAlgorithmException: " + e13.getMessage());
            } catch (NoSuchProviderException e14) {
                b.b(f44746a, "NoSuchProviderException: " + e14.getMessage());
            }
            f44752g.put(str, secretKeyGenerateKey);
        } catch (Throwable th) {
            throw th;
        }
        return secretKeyGenerateKey;
    }

    public static byte[] encrypt(String str, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!a()) {
                b.b(f44746a, "sdk version is too low");
                return bArr2;
            }
            try {
                Cipher cipher = Cipher.getInstance(f44748c);
                SecretKey secretKeyB = b(str);
                if (secretKeyB == null) {
                    b.b(f44746a, "encrypt secret key is null");
                    return bArr2;
                }
                cipher.init(1, secretKeyB);
                byte[] bArrDoFinal = cipher.doFinal(bArr);
                byte[] iv = cipher.getIV();
                if (iv != null && iv.length == 16) {
                    byte[] bArrCopyOf = Arrays.copyOf(iv, iv.length + bArrDoFinal.length);
                    System.arraycopy(bArrDoFinal, 0, bArrCopyOf, iv.length, bArrDoFinal.length);
                    return bArrCopyOf;
                }
                b.b(f44746a, "IV is invalid.");
                return bArr2;
            } catch (InvalidKeyException e7) {
                b.b(f44746a, "InvalidKeyException: " + e7.getMessage());
                return bArr2;
            } catch (NoSuchAlgorithmException e8) {
                b.b(f44746a, "NoSuchAlgorithmException: " + e8.getMessage());
                return bArr2;
            } catch (BadPaddingException e9) {
                b.b(f44746a, "BadPaddingException: " + e9.getMessage());
                return bArr2;
            } catch (IllegalBlockSizeException e10) {
                b.b(f44746a, "IllegalBlockSizeException: " + e10.getMessage());
                return bArr2;
            } catch (NoSuchPaddingException e11) {
                b.b(f44746a, "NoSuchPaddingException: " + e11.getMessage());
                return bArr2;
            } catch (Exception e12) {
                b.b(f44746a, "Exception: " + e12.getMessage());
                return bArr2;
            }
        }
        b.b(f44746a, "alias or encrypt content is null");
        return bArr2;
    }

    public static byte[] decrypt(String str, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!a()) {
                b.b(f44746a, "sdk version is too low");
                return bArr2;
            }
            if (bArr.length <= 16) {
                b.b(f44746a, "Decrypt source data is invalid.");
                return bArr2;
            }
            SecretKey secretKeyB = b(str);
            if (secretKeyB == null) {
                b.b(f44746a, "decrypt secret key is null");
                return bArr2;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 16);
            try {
                Cipher cipher = Cipher.getInstance(f44748c);
                cipher.init(2, secretKeyB, new IvParameterSpec(bArrCopyOf));
                return cipher.doFinal(bArr, 16, bArr.length - 16);
            } catch (InvalidAlgorithmParameterException e7) {
                b.b(f44746a, "InvalidAlgorithmParameterException: " + e7.getMessage());
                return bArr2;
            } catch (InvalidKeyException e8) {
                b.b(f44746a, "InvalidKeyException: " + e8.getMessage());
                return bArr2;
            } catch (NoSuchAlgorithmException e9) {
                b.b(f44746a, "NoSuchAlgorithmException: " + e9.getMessage());
                return bArr2;
            } catch (BadPaddingException e10) {
                b.b(f44746a, "BadPaddingException: " + e10.getMessage());
                return bArr2;
            } catch (IllegalBlockSizeException e11) {
                b.b(f44746a, "IllegalBlockSizeException: " + e11.getMessage());
                return bArr2;
            } catch (NoSuchPaddingException e12) {
                b.b(f44746a, "NoSuchPaddingException: " + e12.getMessage());
                return bArr2;
            } catch (Exception e13) {
                b.b(f44746a, "Exception: " + e13.getMessage());
                return bArr2;
            }
        }
        b.b(f44746a, "alias or encrypt content is null");
        return bArr2;
    }
}
