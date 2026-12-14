package com.carbit.http.util;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import net.easyconn.carman.utils.MD5Utils;

/* JADX INFO: loaded from: classes3.dex */
public class CarbitSignature {
    private static final String pass = "C9A97FAED19F55BA430F586122E86E10";
    private static final String passCommon = "7CYQ62C97LB84EE7932JH6A6JY1823S1";

    public static String aesDecrypt(String str, String str2) throws Exception {
        Key key = getKey(str);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(2, key, getIv(str));
        return new String(cipher.doFinal(Base64.decode(str2, 2)));
    }

    public static String aesEncrypt(String str) {
        try {
            return aesEncrypt(pass, str);
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public static String aesEncryptCommon(String str) {
        try {
            return aesEncrypt(passCommon, str);
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    private static IvParameterSpec getIv(String str) {
        byte[] bytes = MD5Utils.Md5(str).substring(16, 32).getBytes(StandardCharsets.UTF_8);
        return new IvParameterSpec(bytes, 0, bytes.length);
    }

    private static Key getKey(String str) throws NoSuchAlgorithmException {
        return new SecretKeySpec(MessageDigest.getInstance("MD5").digest(str.getBytes(StandardCharsets.UTF_8)), "AES");
    }

    public static String aesEncrypt(String str, String str2) throws Exception {
        Key key = getKey(str);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(1, key, getIv(str));
        return Base64.encodeToString(cipher.doFinal(str2.getBytes()), 2);
    }
}
