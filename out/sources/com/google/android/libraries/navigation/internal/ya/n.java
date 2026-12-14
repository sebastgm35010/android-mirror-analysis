package com.google.android.libraries.navigation.internal.ya;

/* JADX INFO: loaded from: classes4.dex */
final class n extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f39536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f39537b;

    public n(char c7, char c8) {
        this.f39536a = c7;
        this.f39537b = c8;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.s
    public final boolean b(char c7) {
        return c7 == this.f39536a || c7 == this.f39537b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + s.f(this.f39536a) + s.f(this.f39537b) + "\")";
    }
}
