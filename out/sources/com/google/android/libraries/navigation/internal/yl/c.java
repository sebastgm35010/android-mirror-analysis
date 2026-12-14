package com.google.android.libraries.navigation.internal.yl;

import com.google.android.libraries.navigation.internal.yg.ak;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ak f40485a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40486c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f40487d = -1;

    public c(ak akVar) {
        com.google.android.libraries.navigation.internal.ym.b.c(akVar, "context");
        this.f40485a = akVar;
    }

    protected abstract Object a();

    protected abstract void b(int i7, int i8, com.google.android.libraries.navigation.internal.yk.c cVar);

    public final d f() {
        return this.f40485a.f40328a;
    }

    public final String g() {
        return this.f40485a.f40329b;
    }
}
