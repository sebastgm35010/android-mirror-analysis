package com.google.android.libraries.navigation.internal.hm;

/* JADX INFO: loaded from: classes4.dex */
public abstract class x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f26013c = f().c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f26014d;

    static {
        w wVarF = f();
        wVarF.b(true);
        f26014d = wVarF.c();
    }

    public static w f() {
        d dVar = new d();
        dVar.f25975d = (byte) (dVar.f25975d | 1);
        dVar.b(false);
        return dVar;
    }

    public abstract com.google.android.libraries.navigation.internal.p.d a();

    public abstract Integer b();

    public abstract Integer c();

    public abstract boolean d();

    public abstract void e();
}
