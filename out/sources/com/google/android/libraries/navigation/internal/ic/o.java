package com.google.android.libraries.navigation.internal.ic;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f26174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f26175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26176c;

    public o(Object obj, boolean z6, int i7) {
        this.f26174a = obj;
        this.f26175b = z6;
        this.f26176c = i7;
    }

    static o b(int i7, Exception exc) {
        new n(i7, exc);
        return new o(null, false, i7);
    }

    public final void a(com.google.android.libraries.navigation.internal.kb.j jVar) {
        jVar.b(this.f26176c - 1);
    }
}
