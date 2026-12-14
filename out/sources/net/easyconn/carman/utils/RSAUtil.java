package net.easyconn.carman.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes8.dex */
public class RSAUtil {
    public static final String TAG = "RSAUtil";
    private static final byte[] hex = "0123456789ABCDEF".getBytes();

    public static String Bytes2HexString(@NonNull byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length * 2];
        for (int i7 = 0; i7 < bArr.length; i7++) {
            int i8 = i7 * 2;
            byte[] bArr3 = hex;
            bArr2[i8] = bArr3[(bArr[i7] >> 4) & 15];
            bArr2[i8 + 1] = bArr3[bArr[i7] & 15];
        }
        return new String(bArr2);
    }

    public static boolean decryptByPrivateKey(@NonNull Context context, @Nullable byte[] bArr, int i7) {
        if (bArr != null && bArr.length != 0) {
            try {
                String privateKey = getPrivateKey(context);
                if (TextUtils.isEmpty(privateKey)) {
                    return false;
                }
                PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(privateKey, 2)));
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(2, privateKeyGeneratePrivate);
                byte[] bArrDoFinal = cipher.doFinal(bArr, 0, i7);
                L.d(TAG, "decrypt:" + Bytes2HexString(bArrDoFinal));
                return true;
            } catch (Throwable th) {
                L.e(TAG, th);
            }
        }
        return false;
    }

    public static byte[] decryptByPrivateKey1(@NonNull Context context, @Nullable byte[] bArr, int i7) {
        if (bArr != null && bArr.length != 0) {
            try {
                String privateKey = getPrivateKey(context);
                if (TextUtils.isEmpty(privateKey)) {
                    return null;
                }
                PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(privateKey, 2)));
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(2, privateKeyGeneratePrivate);
                return cipher.doFinal(bArr, 0, i7);
            } catch (Throwable th) {
                L.e(TAG, th);
            }
        }
        return null;
    }

    public static String decryptHuid(@NonNull Context context, @Nullable String str) {
        if (str != null && str.length() != 0) {
            try {
                KeyFactory keyFactory = KeyFactory.getInstance("RSA");
                String publicKey = getPublicKey(context);
                if (TextUtils.isEmpty(publicKey)) {
                    return "";
                }
                PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(Base64.decode(publicKey, 2)));
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(2, publicKeyGeneratePublic);
                return new String(cipher.doFinal(Base64.decode(str, 2)), StandardCharsets.UTF_8);
            } catch (Throwable th) {
                L.e(TAG, th);
            }
        }
        return "";
    }

    public static String encryptHUID(@NonNull Context context, @Nullable String str) {
        if (str != null && str.length() != 0) {
            try {
                PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(getPrivateKey(context), 2)));
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(1, privateKeyGeneratePrivate);
                String strEncodeToString = Base64.encodeToString(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)), 2);
                L.d(TAG, strEncodeToString);
                return strEncodeToString;
            } catch (Throwable th) {
                L.e(TAG, th);
            }
        }
        return "";
    }

    @Nullable
    private static String getPrivateKey(@NonNull Context context) {
        try {
            String rSAPrivateKey = SpUtil.getRSAPrivateKey(context);
            if (!TextUtils.isEmpty(rSAPrivateKey)) {
                return rSAPrivateKey;
            }
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(1024);
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            String strEncodeToString = Base64.encodeToString(keyPairGenerateKeyPair.getPrivate().getEncoded(), 2);
            SpUtil.putRSAPrivateKey(context, strEncodeToString);
            SpUtil.putRSAPublicKey(context, Base64.encodeToString(keyPairGenerateKeyPair.getPublic().getEncoded(), 2));
            return strEncodeToString;
        } catch (Throwable th) {
            L.e(TAG, th);
            return "";
        }
    }

    @Nullable
    public static String getPublicKey(@NonNull Context context) {
        try {
            String rSAPublicKey = SpUtil.getRSAPublicKey(context);
            if (!TextUtils.isEmpty(rSAPublicKey)) {
                return rSAPublicKey;
            }
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(1024);
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            SpUtil.putRSAPrivateKey(context, Base64.encodeToString(keyPairGenerateKeyPair.getPrivate().getEncoded(), 2));
            String strEncodeToString = Base64.encodeToString(keyPairGenerateKeyPair.getPublic().getEncoded(), 2);
            SpUtil.putRSAPublicKey(context, strEncodeToString);
            return strEncodeToString;
        } catch (Throwable th) {
            L.e(TAG, th);
            return "";
        }
    }
}
