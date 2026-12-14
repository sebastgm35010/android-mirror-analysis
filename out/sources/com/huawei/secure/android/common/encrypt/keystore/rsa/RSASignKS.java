package com.huawei.secure.android.common.encrypt.keystore.rsa;

import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RSASignKS {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44766a = "RSASignKS";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f44767b = "AndroidKeyStore";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f44768c = "SHA256withRSA/PSS";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f44769d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f44770e = 2048;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f44771f = 3072;

    private static byte[] a(String str, byte[] bArr, boolean z6) {
        byte[] bArr2 = new byte[0];
        if (TextUtils.isEmpty(str) || bArr == null) {
            b.b(f44766a, "alias or content is null");
            return bArr2;
        }
        if (!isBuildVersionHigherThan22()) {
            b.b(f44766a, "sdk version is too low");
            return bArr2;
        }
        KeyStore.Entry entryB = b(str, z6);
        if (!(entryB instanceof KeyStore.PrivateKeyEntry)) {
            b.b(f44766a, "Not an instance of a PrivateKeyEntry");
            return bArr2;
        }
        try {
            Signature signature = Signature.getInstance(f44768c);
            signature.initSign(((KeyStore.PrivateKeyEntry) entryB).getPrivateKey());
            signature.update(bArr);
            return signature.sign();
        } catch (InvalidKeyException e7) {
            b.b(f44766a, "InvalidKeyException: " + e7.getMessage());
            return bArr2;
        } catch (NoSuchAlgorithmException e8) {
            b.b(f44766a, "NoSuchAlgorithmException: " + e8.getMessage());
            return bArr2;
        } catch (SignatureException e9) {
            b.b(f44766a, "SignatureException: " + e9.getMessage());
            return bArr2;
        } catch (Exception e10) {
            b.b(f44766a, "Exception: " + e10.getMessage());
            return bArr2;
        }
    }

    private static KeyStore.Entry b(String str, boolean z6) {
        if (!a(str)) {
            a(str, z6);
        }
        try {
            KeyStore keyStore = KeyStore.getInstance(f44767b);
            keyStore.load(null);
            return keyStore.getEntry(str, null);
        } catch (IOException e7) {
            b.b(f44766a, "IOException: " + e7.getMessage());
            return null;
        } catch (KeyStoreException e8) {
            b.b(f44766a, "KeyStoreException: " + e8.getMessage());
            return null;
        } catch (NoSuchAlgorithmException e9) {
            b.b(f44766a, "NoSuchAlgorithmException: " + e9.getMessage());
            return null;
        } catch (UnrecoverableEntryException e10) {
            b.b(f44766a, "UnrecoverableEntryException: " + e10.getMessage());
            return null;
        } catch (CertificateException e11) {
            b.b(f44766a, "CertificateException: " + e11.getMessage());
            return null;
        }
    }

    public static boolean isBuildVersionHigherThan22() {
        return true;
    }

    @Deprecated
    public static String sign(String str, String str2) {
        try {
            return Base64.encodeToString(sign(str, str2.getBytes("UTF-8")), 0);
        } catch (UnsupportedEncodingException e7) {
            Log.e(f44766a, "sign UnsupportedEncodingException : " + e7.getMessage());
            return "";
        }
    }

    public static String signNew(String str, String str2) {
        try {
            return Base64.encodeToString(signNew(str, str2.getBytes("UTF-8")), 0);
        } catch (UnsupportedEncodingException e7) {
            Log.e(f44766a, "sign UnsupportedEncodingException : " + e7.getMessage());
            return "";
        }
    }

    @Deprecated
    public static boolean verifySign(String str, String str2, String str3) {
        try {
            return verifySign(str, str2.getBytes("UTF-8"), Base64.decode(str3, 0));
        } catch (UnsupportedEncodingException e7) {
            Log.e(f44766a, "verifySign UnsupportedEncodingException: " + e7.getMessage());
            return false;
        } catch (Exception e8) {
            b.b(f44766a, "base64 decode Exception" + e8.getMessage());
            return false;
        }
    }

    public static boolean verifySignNew(String str, String str2, String str3) {
        try {
            return verifySignNew(str, str2.getBytes("UTF-8"), Base64.decode(str3, 0));
        } catch (UnsupportedEncodingException e7) {
            Log.e(f44766a, "verifySign UnsupportedEncodingException: " + e7.getMessage());
            return false;
        } catch (Exception e8) {
            b.b(f44766a, "base64 decode Exception" + e8.getMessage());
            return false;
        }
    }

    @Deprecated
    public static byte[] sign(String str, byte[] bArr) {
        return a(str, bArr, false);
    }

    public static byte[] signNew(String str, byte[] bArr) {
        return a(str, bArr, true);
    }

    @Deprecated
    public static boolean verifySign(String str, byte[] bArr, byte[] bArr2) {
        return a(str, bArr, bArr2, false);
    }

    public static boolean verifySignNew(String str, byte[] bArr, byte[] bArr2) {
        return a(str, bArr, bArr2, true);
    }

    private static boolean a(String str, byte[] bArr, byte[] bArr2, boolean z6) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr2 != null) {
            if (!isBuildVersionHigherThan22()) {
                b.b(f44766a, "sdk version is too low");
                return false;
            }
            KeyStore.Entry entryB = b(str, z6);
            if (!(entryB instanceof KeyStore.PrivateKeyEntry)) {
                b.b(f44766a, "Not an instance of a PrivateKeyEntry");
                return false;
            }
            try {
                Signature signature = Signature.getInstance(f44768c);
                signature.initVerify(((KeyStore.PrivateKeyEntry) entryB).getCertificate());
                signature.update(bArr);
                return signature.verify(bArr2);
            } catch (InvalidKeyException e7) {
                b.b(f44766a, "InvalidKeyException: " + e7.getMessage());
                return false;
            } catch (NoSuchAlgorithmException e8) {
                b.b(f44766a, "NoSuchAlgorithmException: " + e8.getMessage());
                return false;
            } catch (SignatureException e9) {
                b.b(f44766a, "SignatureException: " + e9.getMessage());
                return false;
            } catch (Exception e10) {
                b.b(f44766a, "Exception: " + e10.getMessage());
                return false;
            }
        }
        b.b(f44766a, "alias or content or sign value is null");
        return false;
    }

    private static synchronized KeyPair a(String str, boolean z6) {
        KeyPair keyPairGenerateKeyPair = null;
        if (a(str)) {
            b.b(f44766a, "Key pair exits");
            return null;
        }
        try {
            try {
                try {
                    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", f44767b);
                    if (!z6) {
                        keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, 12).setDigests("SHA-256", "SHA-512").setSignaturePaddings("PSS").setKeySize(2048).build());
                    } else {
                        keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, 12).setDigests("SHA-256", "SHA-512").setSignaturePaddings("PSS").setKeySize(f44771f).build());
                    }
                    keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                } catch (NoSuchProviderException e7) {
                    b.b(f44766a, "NoSuchProviderException: " + e7.getMessage());
                }
            } catch (InvalidAlgorithmParameterException e8) {
                b.b(f44766a, "InvalidAlgorithmParameterException: " + e8.getMessage());
            }
        } catch (NoSuchAlgorithmException e9) {
            b.b(f44766a, "NoSuchAlgorithmException: " + e9.getMessage());
        }
        return keyPairGenerateKeyPair;
    }

    private static boolean a(String str) {
        try {
            KeyStore keyStore = KeyStore.getInstance(f44767b);
            keyStore.load(null);
            return keyStore.getKey(str, null) != null;
        } catch (IOException e7) {
            b.b(f44766a, "IOException: " + e7.getMessage());
            return false;
        } catch (KeyStoreException e8) {
            b.b(f44766a, "KeyStoreException: " + e8.getMessage());
            return false;
        } catch (NoSuchAlgorithmException e9) {
            b.b(f44766a, "NoSuchAlgorithmException: " + e9.getMessage());
            return false;
        } catch (UnrecoverableKeyException e10) {
            b.b(f44766a, "UnrecoverableKeyException: " + e10.getMessage());
            return false;
        } catch (CertificateException e11) {
            b.b(f44766a, "CertificateException: " + e11.getMessage());
            return false;
        }
    }
}
