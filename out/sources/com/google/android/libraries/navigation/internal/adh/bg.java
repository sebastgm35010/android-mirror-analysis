package com.google.android.libraries.navigation.internal.adh;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
public final class bg implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final bn f15119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f15120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final es f15121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f15122d;

    public bg(bn bnVar, int i7, es esVar, boolean z6) {
        this.f15119a = bnVar;
        this.f15120b = i7;
        this.f15121c = esVar;
        this.f15122d = z6;
    }

    public static final cx e(cx cxVar, cy cyVar) {
        ((bb) cxVar).z((bi) cyVar);
        return cxVar;
    }

    public static final dd f() {
        throw new UnsupportedOperationException();
    }

    public final int a() {
        return this.f15120b;
    }

    public final es b() {
        return this.f15121c;
    }

    public final et c() {
        return this.f15121c.f15302s;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f15120b - ((bg) obj).f15120b;
    }

    public final boolean d() {
        return this.f15122d;
    }
}
