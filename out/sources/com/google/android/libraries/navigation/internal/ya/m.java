package com.google.android.libraries.navigation.internal.ya;

/* JADX INFO: loaded from: classes4.dex */
final class m extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f39535a;

    public m(char c7) {
        this.f39535a = c7;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.s
    public final boolean b(char c7) {
        return c7 == this.f39535a;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.s
    public final s c(s sVar) {
        return sVar.b(this.f39535a) ? sVar : new q(this, sVar);
    }

    public final String toString() {
        return "CharMatcher.is('" + s.f(this.f39535a) + "')";
    }
}
