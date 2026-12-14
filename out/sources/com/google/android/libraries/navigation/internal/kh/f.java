package com.google.android.libraries.navigation.internal.kh;

import com.google.android.libraries.navigation.internal.afc.ef;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ef f27661b = new ef();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f27662c;

    public f(String str) {
        this.f27660a = str;
    }

    public final f a(String str, double d7) {
        n(str, Double.toString(d7));
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.a
    public final /* synthetic */ boolean ai() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.a
    public final long b() {
        return this.f27662c;
    }

    public final f c(String str, float f7) {
        n(str, Float.toString(f7));
        return this;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Long.compare(this.f27662c, ((a) obj).b());
    }

    public final f d(String str, int i7) {
        n(str, Integer.toString(i7));
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.a
    public final /* synthetic */ String e() {
        return null;
    }

    public final f g(String str, long j7) {
        n(str, Long.toString(j7));
        return this;
    }

    public final f h(String str, boolean z6) {
        n(str, Boolean.toString(z6));
        return this;
    }

    public final f i(String str, double d7) {
        return Double.isNaN(d7) ? this : a(str, d7);
    }

    public final f j(String str, float f7) {
        return Float.isNaN(f7) ? this : c(str, f7);
    }

    public final f k(String str, String str2) {
        if (str2 == null) {
            return this;
        }
        n(str, str2);
        return this;
    }

    public final f l(String str, boolean z6) {
        return z6 ? h(str, true) : this;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.a
    public final f m() {
        return this;
    }

    public final void n(String str, String str2) {
        this.f27661b.put(str, str2);
    }
}
