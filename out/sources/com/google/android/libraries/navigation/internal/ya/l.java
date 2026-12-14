package com.google.android.libraries.navigation.internal.ya;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f39533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f39534b;

    public l(char c7, char c8) {
        ar.a(c8 >= c7);
        this.f39533a = c7;
        this.f39534b = c8;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.s
    public final boolean b(char c7) {
        return this.f39533a <= c7 && c7 <= this.f39534b;
    }

    public final String toString() {
        return "CharMatcher.inRange('" + s.f(this.f39533a) + "', '" + s.f(this.f39534b) + "')";
    }
}
