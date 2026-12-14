package com.huawei.hms.hatool;

import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;

/* JADX INFO: loaded from: classes5.dex */
public class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static x f43500b = new x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f43501a = new a();

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f43502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f43503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f43504c = 0;

        public a() {
        }

        public void a(long j7) {
            x.this.f43501a.f43504c = j7;
        }

        public void b(String str) {
            x.this.f43501a.f43502a = str;
        }

        public void a(String str) {
            x.this.f43501a.f43503b = str;
        }
    }

    public static x d() {
        return f43500b;
    }

    public long b() {
        return this.f43501a.f43504c;
    }

    public String c() {
        return this.f43501a.f43502a;
    }

    public String a() {
        return this.f43501a.f43503b;
    }

    public void a(String str, String str2) {
        long jB = b();
        String strB = r0.b(str, str2);
        if (strB == null || strB.isEmpty()) {
            y.e("WorkKeyHandler", "get rsa pubkey config error");
            return;
        }
        if (jB == 0) {
            jB = System.currentTimeMillis();
        } else if (System.currentTimeMillis() - jB <= 43200000) {
            return;
        }
        String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
        String strA = e.a(strB, strGenerateSecureRandomStr);
        this.f43501a.a(jB);
        this.f43501a.b(strGenerateSecureRandomStr);
        this.f43501a.a(strA);
    }
}
