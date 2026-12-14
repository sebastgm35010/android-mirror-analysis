package com.google.android.libraries.navigation.internal.kh;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends e implements a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f27659q;

    public /* synthetic */ boolean ai() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.a
    public final long b() {
        return this.f27659q;
    }

    protected abstract f c();

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Long.compare(this.f27659q, ((a) obj).b());
    }

    public /* synthetic */ String e() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.a
    public final f m() {
        f fVarC = c();
        fVarC.f27662c = this.f27659q;
        return fVarC;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.e
    public final a p(long j7) {
        this.f27659q = j7;
        return this;
    }
}
