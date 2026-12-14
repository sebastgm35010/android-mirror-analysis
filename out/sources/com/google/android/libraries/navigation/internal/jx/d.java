package com.google.android.libraries.navigation.internal.jx;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f27220a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f27221b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f27222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f27223d;

    public d(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.kc.b bVar2) {
        this.f27222c = bVar;
        this.f27223d = bVar2;
    }

    public final c a(int i7) {
        if (i7 == 0) {
            throw null;
        }
        int i8 = i7 - 1;
        if (i8 == 0) {
            c cVar = new c(i7, this.f27222c, this.f27223d);
            this.f27220a = cVar;
            return cVar;
        }
        if (i8 != 1) {
            throw new IllegalStateException(String.format("Unexpected identifier: %s, is it added to FpsProfilers.createFpsProfiler()?", b.a(i7)));
        }
        c cVar2 = new c(i7, this.f27222c, this.f27223d);
        this.f27221b = cVar2;
        return cVar2;
    }
}
