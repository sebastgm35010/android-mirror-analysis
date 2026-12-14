package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
final class du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.an f31732b;

    public du(int i7, com.google.android.libraries.navigation.internal.ya.an anVar) {
        this.f31731a = i7;
        this.f31732b = anVar;
    }

    public static du a(int i7, ea eaVar) {
        return new du(i7, com.google.android.libraries.navigation.internal.ya.an.i(eaVar));
    }

    public final String toString() {
        return "{renderId=" + this.f31731a + ", placement=" + this.f31732b.toString() + "}";
    }
}
