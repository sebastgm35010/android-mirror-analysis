package com.google.android.libraries.navigation.internal.si;

import com.google.android.libraries.navigation.internal.fz.h;
import com.google.android.libraries.navigation.internal.nh.f;
import com.google.android.libraries.navigation.internal.ze.bl;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f35644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dq.c f35645b;

    public b(com.google.android.libraries.navigation.internal.dq.c cVar, bl blVar) {
        this.f35645b = cVar;
        this.f35644a = new f(blVar);
        cVar.d().e(new a(this), blVar);
    }

    public static String b(h hVar) {
        if (hVar.b()) {
            return "SIGNED_OUT";
        }
        return hVar.aj() ? GrsBaseInfo.CountryCodeSource.UNKNOWN : hVar.d();
    }

    public final com.google.android.libraries.navigation.internal.nh.a a() {
        return this.f35644a.f29283a;
    }

    public final String c() {
        return b(this.f35645b.c());
    }
}
