package com.google.android.libraries.navigation.internal.yk;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f40480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.yg.c f40481b;

    protected c(com.google.android.libraries.navigation.internal.yg.c cVar, int i7) {
        if (cVar == null) {
            throw new IllegalArgumentException("format options cannot be null");
        }
        if (i7 < 0) {
            throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.b(i7, "invalid index: "));
        }
        this.f40480a = i7;
        this.f40481b = cVar;
    }

    public abstract void a(d dVar, Object obj);
}
