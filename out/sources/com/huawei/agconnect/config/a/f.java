package com.huawei.agconnect.config.a;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes5.dex */
class f implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f42946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42947b;

    f(Context context, String str) {
        this.f42946a = context;
        this.f42947b = str;
    }

    private static String a(String str) {
        try {
            return "agc_" + c.a(a(str.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
            return "";
        }
    }

    @Override // com.huawei.agconnect.config.a.b
    public String a(String str, String str2) {
        int identifier;
        String strA = a(str);
        if (TextUtils.isEmpty(strA) || (identifier = this.f42946a.getResources().getIdentifier(strA, TypedValues.Custom.S_STRING, this.f42947b)) == 0) {
            return str2;
        }
        try {
            return this.f42946a.getResources().getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return str2;
        }
    }

    private static byte[] a(byte[] bArr) throws NoSuchAlgorithmException {
        return MessageDigest.getInstance("SHA-256").digest(bArr);
    }
}
