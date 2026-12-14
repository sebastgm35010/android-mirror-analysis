package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.keystore.aes.AesGcmKS;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;

/* JADX INFO: loaded from: classes5.dex */
public class d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static d0 f43338c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f43339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f43340b;

    public static d0 f() {
        if (f43338c == null) {
            g();
        }
        return f43338c;
    }

    public static synchronized void g() {
        if (f43338c == null) {
            f43338c = new d0();
        }
    }

    public String a() {
        if (TextUtils.isEmpty(this.f43339a)) {
            this.f43339a = c();
        }
        return this.f43339a;
    }

    public final String b(String str) {
        return e() ? AesGcmKS.encrypt("analytics_keystore", str) : d.b(str, d());
    }

    public final String c() {
        String strA = g0.a(b.i(), "Privacy_MY", "PrivacyData", "");
        if (!TextUtils.isEmpty(strA)) {
            return a(strA);
        }
        String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
        c(b(strGenerateSecureRandomStr));
        return strGenerateSecureRandomStr;
    }

    public final String d() {
        if (TextUtils.isEmpty(this.f43340b)) {
            this.f43340b = new c0().a();
        }
        return this.f43340b;
    }

    public final boolean e() {
        return true;
    }

    public final String a(String str) {
        String strDecrypt = e() ? AesGcmKS.decrypt("analytics_keystore", str) : "";
        if (TextUtils.isEmpty(strDecrypt)) {
            y.c("hmsSdk", "deCrypt work key first");
            strDecrypt = d.a(str, d());
            if (TextUtils.isEmpty(strDecrypt)) {
                strDecrypt = EncryptUtil.generateSecureRandomStr(16);
                c(b(strDecrypt));
                if (e()) {
                    c0.d();
                }
            } else if (e()) {
                c(b(strDecrypt));
                c0.d();
            }
        }
        return strDecrypt;
    }

    public void b() {
        String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
        if (c(b(strGenerateSecureRandomStr))) {
            this.f43339a = strGenerateSecureRandomStr;
        }
    }

    public final boolean c(String str) {
        y.c("hmsSdk", "refresh sp aes key");
        if (TextUtils.isEmpty(str)) {
            y.c("hmsSdk", "refreshLocalKey(): encrypted key is empty");
            return false;
        }
        g0.b(b.i(), "Privacy_MY", "PrivacyData", str);
        g0.b(b.i(), "Privacy_MY", "flashKeyTime", System.currentTimeMillis());
        return true;
    }
}
