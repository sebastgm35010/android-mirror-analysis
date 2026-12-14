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
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
public class AesGcmKS {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44753a = "AesGcmKS";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f44754b = "AndroidKeyStore";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f44755c = "AES/GCM/NoPadding";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f44756d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f44757e = 12;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f44758f = 256;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Map<String, SecretKey> f44759g = new HashMap();

    private static boolean a() {
        return true;
    }

    private static SecretKey b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (f44759g.get(str) == null) {
            a(str);
        }
        return f44759g.get(str);
    }

    public static String decrypt(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            b.b(f44753a, "alias or encrypt content is null");
            return "";
        }
        try {
            return new String(decrypt(str, HexUtil.hexStr2ByteArray(str2)), "UTF-8");
        } catch (UnsupportedEncodingException e7) {
            b.b(f44753a, "decrypt: UnsupportedEncodingException : " + e7.getMessage());
            return "";
        }
    }

    public static String encrypt(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            b.b(f44753a, "alias or encrypt content is null");
            return "";
        }
        try {
            return HexUtil.byteArray2HexStr(encrypt(str, str2.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException e7) {
            b.b(f44753a, "encrypt: UnsupportedEncodingException : " + e7.getMessage());
            return "";
        }
    }

    private static synchronized SecretKey a(String str) {
        SecretKey secretKeyGenerateKey;
        try {
            String str2 = f44753a;
            b.c(str2, "load key");
            secretKeyGenerateKey = null;
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        KeyStore keyStore = KeyStore.getInstance(f44754b);
                                        keyStore.load(null);
                                        Key key = keyStore.getKey(str, null);
                                        if (key instanceof SecretKey) {
                                            secretKeyGenerateKey = (SecretKey) key;
                                        } else {
                                            b.c(str2, "generate key");
                                            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", f44754b);
                                            keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
                                            secretKeyGenerateKey = keyGenerator.generateKey();
                                        }
                                    } catch (KeyStoreException e7) {
                                        b.b(f44753a, "KeyStoreException : " + e7.getMessage());
                                    }
                                } catch (IOException e8) {
                                    b.b(f44753a, "IOException : " + e8.getMessage());
                                }
                            } catch (CertificateException e9) {
                                b.b(f44753a, "CertificateException : " + e9.getMessage());
                            }
                        } catch (InvalidAlgorithmParameterException e10) {
                            b.b(f44753a, "InvalidAlgorithmParameterException : " + e10.getMessage());
                        }
                    } catch (Exception e11) {
                        b.b(f44753a, "Exception: " + e11.getMessage());
                    }
                } catch (NoSuchAlgorithmException e12) {
                    b.b(f44753a, "NoSuchAlgorithmException : " + e12.getMessage());
                }
            } catch (NoSuchProviderException e13) {
                b.b(f44753a, "NoSuchProviderException : " + e13.getMessage());
            } catch (UnrecoverableKeyException e14) {
                b.b(f44753a, "UnrecoverableKeyException : " + e14.getMessage());
            }
            f44759g.put(str, secretKeyGenerateKey);
        } catch (Throwable th) {
            throw th;
        }
        return secretKeyGenerateKey;
    }

    public static byte[] decrypt(String str, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!a()) {
                b.b(f44753a, "sdk version is too low");
                return bArr2;
            }
            if (bArr.length <= 12) {
                b.b(f44753a, "Decrypt source data is invalid.");
                return bArr2;
            }
            return decrypt(b(str), bArr);
        }
        b.b(f44753a, "alias or encrypt content is null");
        return bArr2;
    }

    public static byte[] encrypt(String str, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!a()) {
                b.b(f44753a, "sdk version is too low");
                return bArr2;
            }
            return encrypt(b(str), bArr);
        }
        b.b(f44753a, "alias or encrypt content is null");
        return bArr2;
    }

    public static byte[] encrypt(SecretKey secretKey, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (bArr == null) {
            b.b(f44753a, "content is null");
            return bArr2;
        }
        if (secretKey == null) {
            b.b(f44753a, "secret key is null");
            return bArr2;
        }
        if (!a()) {
            b.b(f44753a, "sdk version is too low");
            return bArr2;
        }
        try {
            Cipher cipher = Cipher.getInstance(f44755c);
            cipher.init(1, secretKey);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            byte[] iv = cipher.getIV();
            if (iv != null && iv.length == 12) {
                byte[] bArrCopyOf = Arrays.copyOf(iv, iv.length + bArrDoFinal.length);
                System.arraycopy(bArrDoFinal, 0, bArrCopyOf, iv.length, bArrDoFinal.length);
                return bArrCopyOf;
            }
            b.b(f44753a, "IV is invalid.");
            return bArr2;
        } catch (InvalidKeyException e7) {
            b.b(f44753a, "InvalidKeyException : " + e7.getMessage());
            return bArr2;
        } catch (NoSuchAlgorithmException e8) {
            b.b(f44753a, "NoSuchAlgorithmException : " + e8.getMessage());
            return bArr2;
        } catch (BadPaddingException e9) {
            b.b(f44753a, "BadPaddingException : " + e9.getMessage());
            return bArr2;
        } catch (IllegalBlockSizeException e10) {
            b.b(f44753a, "IllegalBlockSizeException : " + e10.getMessage());
            return bArr2;
        } catch (NoSuchPaddingException e11) {
            b.b(f44753a, "NoSuchPaddingException : " + e11.getMessage());
            return bArr2;
        } catch (Exception e12) {
            b.b(f44753a, "Exception: " + e12.getMessage());
            return bArr2;
        }
    }

    public static byte[] decrypt(SecretKey secretKey, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (secretKey == null) {
            b.b(f44753a, "Decrypt secret key is null");
            return bArr2;
        }
        if (bArr == null) {
            b.b(f44753a, "content is null");
            return bArr2;
        }
        if (!a()) {
            b.b(f44753a, "sdk version is too low");
            return bArr2;
        }
        if (bArr.length <= 12) {
            b.b(f44753a, "Decrypt source data is invalid.");
            return bArr2;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
        try {
            Cipher cipher = Cipher.getInstance(f44755c);
            cipher.init(2, secretKey, new GCMParameterSpec(128, bArrCopyOf));
            return cipher.doFinal(bArr, 12, bArr.length - 12);
        } catch (InvalidAlgorithmParameterException e7) {
            b.b(f44753a, "InvalidAlgorithmParameterException : " + e7.getMessage());
            return bArr2;
        } catch (InvalidKeyException e8) {
            b.b(f44753a, "InvalidKeyException : " + e8.getMessage());
            return bArr2;
        } catch (NoSuchAlgorithmException e9) {
            b.b(f44753a, "NoSuchAlgorithmException : " + e9.getMessage());
            return bArr2;
        } catch (BadPaddingException e10) {
            b.b(f44753a, "BadPaddingException : " + e10.getMessage());
            return bArr2;
        } catch (IllegalBlockSizeException e11) {
            b.b(f44753a, "IllegalBlockSizeException : " + e11.getMessage());
            return bArr2;
        } catch (NoSuchPaddingException e12) {
            b.b(f44753a, "NoSuchPaddingException : " + e12.getMessage());
            return bArr2;
        } catch (Exception e13) {
            b.b(f44753a, "Exception: " + e13.getMessage());
            return bArr2;
        }
    }
}
