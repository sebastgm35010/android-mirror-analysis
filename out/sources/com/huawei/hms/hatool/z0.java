package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.secure.android.common.encrypt.hash.SHA;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static z0 f43516b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f43517a;

    public static class a extends a1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f43518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f43519b;

        public a(String str, String str2) {
            this.f43518a = str;
            this.f43519b = str2;
        }

        @Override // com.huawei.hms.hatool.a1
        public String a() {
            return com.huawei.hms.hatool.a.d(this.f43518a, this.f43519b);
        }

        @Override // com.huawei.hms.hatool.a1
        public String b() {
            return com.huawei.hms.hatool.a.g(this.f43518a, this.f43519b);
        }

        @Override // com.huawei.hms.hatool.a1
        public String c() {
            return com.huawei.hms.hatool.a.j(this.f43518a, this.f43519b);
        }

        @Override // com.huawei.hms.hatool.a1
        public int d() {
            return (com.huawei.hms.hatool.a.k(this.f43518a, this.f43519b) ? 4 : 0) | (com.huawei.hms.hatool.a.e(this.f43518a, this.f43519b) ? 2 : 0) | (com.huawei.hms.hatool.a.h(this.f43518a, this.f43519b) ? 1 : 0);
        }

        @Override // com.huawei.hms.hatool.a1
        public String a(String str) {
            return SHA.sha256Encrypt(str);
        }
    }

    public static z0 a() {
        z0 z0Var;
        synchronized (z0.class) {
            try {
                if (f43516b == null) {
                    f43516b = new z0();
                }
                z0Var = f43516b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z0Var;
    }

    public String b(String str, String str2) {
        return g.b(this.f43517a, str, str2);
    }

    public x0 c(String str, String str2) {
        return new a(str, str2).a(this.f43517a);
    }

    public String d(String str, String str2) {
        return c1.b(str, str2);
    }

    public Pair<String, String> e(String str, String str2) {
        if (!com.huawei.hms.hatool.a.f(str, str2)) {
            return new Pair<>("", "");
        }
        String strP = i.c().b().p();
        String strQ = i.c().b().q();
        if (!TextUtils.isEmpty(strP) && !TextUtils.isEmpty(strQ)) {
            return new Pair<>(strP, strQ);
        }
        Pair<String, String> pairE = b1.e(this.f43517a);
        i.c().b().k((String) pairE.first);
        i.c().b().l((String) pairE.second);
        return pairE;
    }

    public String f(String str, String str2) {
        return c1.a(str, str2);
    }

    public String a(String str, String str2) {
        return g.a(this.f43517a, str, str2);
    }

    public String a(boolean z6) {
        if (!z6) {
            return "";
        }
        String strE = b.e();
        if (TextUtils.isEmpty(strE)) {
            strE = g0.a(this.f43517a, "global_v2", "uuid", "");
            if (TextUtils.isEmpty(strE)) {
                strE = UUID.randomUUID().toString().replace("-", "");
                g0.b(this.f43517a, "global_v2", "uuid", strE);
            }
            b.h(strE);
        }
        return strE;
    }

    public void a(Context context) {
        if (this.f43517a == null) {
            this.f43517a = context;
        }
    }
}
