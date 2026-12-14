package com.huawei.agconnect.config.a;

import android.content.Context;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
class g extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f42948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f42949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SecretKey f42950c;

    g(Context context, String str) {
        super(context, str);
        this.f42948a = new HashMap();
        this.f42949b = new Object();
        try {
            String strA = a("/AD91D45E3E72DB6989DDCB13287E75061FABCB933D886E6C6ABEF0939B577138");
            String strA2 = a("/B314B3BF013DF5AC4134E880AF3D2B7C9FFBE8F0305EAC1C898145E2BCF1F21C");
            String strA3 = a("/C767BD8FDF53E53D059BE95B09E2A71056F5F180AECC62836B287ACA5793421B");
            String strA4 = a("/DCB3E6D4C2CF80F30D89CDBC412C964DA8381BB84668769391FBCC3E329AD0FD");
            if (strA == null || strA2 == null || strA3 == null || strA4 == null) {
                return;
            }
            this.f42950c = e.a(c.a(strA), c.a(strA2), c.a(strA3), c.a(strA4));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException unused) {
            Log.e("SecurityResourcesReader", "Exception when reading the 'K&I' for 'Config'.");
            this.f42950c = null;
        }
    }

    private String a(String str) {
        return super.a(str, (String) null);
    }

    @Override // com.huawei.agconnect.config.a.f, com.huawei.agconnect.config.a.b
    public String a(String str, String str2) {
        if (this.f42950c == null) {
            Log.e("SecurityResourcesReader", "KEY is null return def directly");
            return str2;
        }
        synchronized (this.f42949b) {
            try {
                String str3 = this.f42948a.get(str);
                if (str3 != null) {
                    return str3;
                }
                String strA = a(str);
                if (strA == null) {
                    return str2;
                }
                try {
                    String str4 = new String(a(this.f42950c, c.a(strA)), "UTF-8");
                    this.f42948a.put(str, str4);
                    return str4;
                } catch (UnsupportedEncodingException | GeneralSecurityException unused) {
                    Log.e("SecurityResourcesReader", "Exception when reading the 'V' for 'Config'.");
                    return str2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static byte[] a(SecretKey secretKey, byte[] bArr) throws GeneralSecurityException {
        if (secretKey == null || bArr == null) {
            throw new NullPointerException("key or cipherText must not be null.");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 1, 17);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKey, new IvParameterSpec(bArrCopyOfRange));
        return cipher.doFinal(bArr, bArrCopyOfRange.length + 1, (bArr.length - bArrCopyOfRange.length) - 1);
    }
}
