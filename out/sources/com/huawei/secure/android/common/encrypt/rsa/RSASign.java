package com.huawei.secure.android.common.encrypt.rsa;

import android.text.TextUtils;
import android.util.Base64;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RSASign {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44778a = "SHA256WithRSA";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f44779b = "SHA256WithRSA/PSS";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f44780c = "RSASign";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f44781d = "UTF-8";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f44782e = "";

    private static String a(String str, String str2, boolean z6) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            b.b(f44780c, "sign content or key is null");
            return "";
        }
        PrivateKey privateKey = EncryptUtil.getPrivateKey(str2);
        return z6 ? newSign(str, privateKey) : sign(str, privateKey);
    }

    public static boolean isBuildVersionHigherThan23() {
        return true;
    }

    public static String newSign(String str, String str2) {
        if (isBuildVersionHigherThan23()) {
            return a(str, str2, true);
        }
        b.b(f44780c, "sdk version is too low");
        return "";
    }

    public static boolean newVerifySign(String str, String str2, String str3) {
        if (isBuildVersionHigherThan23()) {
            return a(str, str2, str3, true);
        }
        b.b(f44780c, "sdk version is too low");
        return false;
    }

    @Deprecated
    public static String sign(String str, String str2) {
        return a(str, str2, false);
    }

    @Deprecated
    public static boolean verifySign(String str, String str2, String str3) {
        return a(str, str2, str3, false);
    }

    @Deprecated
    public static String sign(String str, PrivateKey privateKey) {
        return a(str, privateKey, false);
    }

    @Deprecated
    public static boolean verifySign(String str, String str2, PublicKey publicKey) {
        return a(str, str2, publicKey, false);
    }

    public static byte[] sign(byte[] bArr, PrivateKey privateKey, boolean z6) {
        Signature signature;
        byte[] bArr2 = new byte[0];
        if (bArr != null && privateKey != null && RSAEncrypt.isPrivateKeyLengthRight((RSAPrivateKey) privateKey)) {
            try {
                if (z6) {
                    signature = Signature.getInstance(f44779b);
                    signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                } else {
                    signature = Signature.getInstance(f44778a);
                }
                signature.initSign(privateKey);
                signature.update(bArr);
                return signature.sign();
            } catch (InvalidAlgorithmParameterException e7) {
                b.b(f44780c, "sign InvalidAlgorithmParameterException: " + e7.getMessage());
                return bArr2;
            } catch (InvalidKeyException e8) {
                b.b(f44780c, "sign InvalidKeyException: " + e8.getMessage());
                return bArr2;
            } catch (NoSuchAlgorithmException e9) {
                b.b(f44780c, "sign NoSuchAlgorithmException: " + e9.getMessage());
                return bArr2;
            } catch (SignatureException e10) {
                b.b(f44780c, "sign SignatureException: " + e10.getMessage());
                return bArr2;
            } catch (Exception e11) {
                b.b(f44780c, "sign Exception: " + e11.getMessage());
                return bArr2;
            }
        }
        b.b(f44780c, "content or privateKey is null , or length is too short");
        return bArr2;
    }

    public static boolean verifySign(byte[] bArr, byte[] bArr2, PublicKey publicKey, boolean z6) {
        Signature signature;
        if (bArr != null && publicKey != null && bArr2 != null && RSAEncrypt.isPublicKeyLengthRight((RSAPublicKey) publicKey)) {
            try {
                if (z6) {
                    signature = Signature.getInstance(f44779b);
                    signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                } else {
                    signature = Signature.getInstance(f44778a);
                }
                signature.initVerify(publicKey);
                signature.update(bArr);
                return signature.verify(bArr2);
            } catch (GeneralSecurityException e7) {
                b.b(f44780c, "check sign exception: " + e7.getMessage());
                return false;
            } catch (Exception e8) {
                b.b(f44780c, "exception : " + e8.getMessage());
                return false;
            }
        }
        b.b(f44780c, "content or publicKey is null , or length is too short");
        return false;
    }

    public static String newSign(String str, PrivateKey privateKey) {
        if (!isBuildVersionHigherThan23()) {
            b.b(f44780c, "sdk version is too low");
            return "";
        }
        return a(str, privateKey, true);
    }

    public static boolean newVerifySign(String str, String str2, PublicKey publicKey) {
        if (!isBuildVersionHigherThan23()) {
            b.b(f44780c, "sdk version is too low");
            return false;
        }
        return a(str, str2, publicKey, true);
    }

    private static String a(String str, PrivateKey privateKey, boolean z6) {
        try {
            return Base64.encodeToString(sign(str.getBytes("UTF-8"), privateKey, z6), 0);
        } catch (UnsupportedEncodingException e7) {
            b.b(f44780c, "sign UnsupportedEncodingException: " + e7.getMessage());
            return "";
        }
    }

    private static boolean a(String str, String str2, String str3, boolean z6) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2)) {
            RSAPublicKey publicKey = EncryptUtil.getPublicKey(str3);
            if (z6) {
                return newVerifySign(str, str2, publicKey);
            }
            return verifySign(str, str2, publicKey);
        }
        b.b(f44780c, "content or public key or sign value is null");
        return false;
    }

    private static boolean a(String str, String str2, PublicKey publicKey, boolean z6) {
        try {
            return verifySign(str.getBytes("UTF-8"), Base64.decode(str2, 0), publicKey, z6);
        } catch (UnsupportedEncodingException e7) {
            b.b(f44780c, "verifySign UnsupportedEncodingException: " + e7.getMessage());
            return false;
        } catch (Exception e8) {
            b.b(f44780c, "base64 decode Exception : " + e8.getMessage());
            return false;
        }
    }
}
