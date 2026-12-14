package net.easyconn.carman.utils;

import android.util.Base64;
import android.util.Log;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes8.dex */
public class CarbitSignature {
    private static final String pass = "4C7579CEC342E581C801075ADF359723";
    private static final String pass2 = "C9A97FAED19F55BA430F586122E86E10";

    public static String aesDecrypt(String str) throws Exception {
        return aesDecrypt(pass, str);
    }

    public static String aesEncrypt(String str) {
        try {
            return aesEncrypt(pass, str);
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    private static IvParameterSpec getIv(String str) {
        String strMd5 = MD5Utils.Md5(str);
        byte[] bytes = strMd5.length() >= 32 ? strMd5.substring(16, 32).getBytes(StandardCharsets.UTF_8) : new byte[0];
        Log.d("CarbitSignature ", " md5 == " + strMd5);
        return new IvParameterSpec(bytes, 0, bytes.length);
    }

    private static Key getKey(String str) throws NoSuchAlgorithmException {
        return new SecretKeySpec(MessageDigest.getInstance("MD5").digest(str.getBytes(StandardCharsets.UTF_8)), "AES");
    }

    public static void main(String[] strArr) {
        System.out.println(aesEncrypt("aaaa"));
    }

    private static String aesDecrypt(String str, String str2) throws Exception {
        Key key = getKey(str);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(2, key, getIv(str));
        return new String(cipher.doFinal(Base64.decode(str2, 2)));
    }

    public static String aesEncrypt(String str, String str2) throws Exception {
        Key key = getKey(str);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(1, key, getIv(str));
        return Base64.encodeToString(cipher.doFinal(str2.getBytes()), 2);
    }
}
