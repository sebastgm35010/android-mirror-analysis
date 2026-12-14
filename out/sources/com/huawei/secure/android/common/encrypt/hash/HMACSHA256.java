package com.huawei.secure.android.common.encrypt.hash;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public abstract class HMACSHA256 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44729a = "HMACSHA256";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f44730b = "HmacSHA256";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f44731c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f44732d = 32;

    public static String hmacSHA256Encrypt(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) ? "" : hmacSHA256Encrypt(str, HexUtil.hexStr2ByteArray(str2));
    }

    public static String hmacSHA256Encrypt(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (bArr.length < 32) {
                b.b(f44729a, "hmac key length is not right");
                return "";
            }
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, f44730b);
                Mac mac = Mac.getInstance(secretKeySpec.getAlgorithm());
                mac.init(secretKeySpec);
                return HexUtil.byteArray2HexStr(mac.doFinal(str.getBytes("UTF-8")));
            } catch (UnsupportedEncodingException | InvalidKeyException | NoSuchAlgorithmException e7) {
                b.b(f44729a, "hmacsha256 encrypt exception" + e7.getMessage());
            }
        }
        return "";
    }
}
