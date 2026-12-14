package com.google.android.libraries.navigation.internal.ti;

import com.google.android.libraries.navigation.internal.aef.dd;
import com.google.android.libraries.navigation.internal.yv.aq;
import com.google.android.libraries.navigation.internal.yv.ar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f36635b;

    static {
        m mVarE = e();
        mVarE.b(ar.f41468a);
        mVarE.d(aq.f41463a);
        mVarE.c(dd.f16637a);
        ((c) mVarE).f36607a = new com.google.android.libraries.navigation.internal.ol.f().a();
        f36635b = mVarE.a();
    }

    public static m e() {
        c cVar = new c();
        cVar.b(ar.f41468a);
        cVar.d(aq.f41463a);
        cVar.c(dd.f16637a);
        cVar.f36607a = new com.google.android.libraries.navigation.internal.ol.f().a();
        return cVar;
    }

    public abstract com.google.android.libraries.navigation.internal.ol.i a();

    public abstract int b();

    public abstract int c();

    public abstract int d();
}
