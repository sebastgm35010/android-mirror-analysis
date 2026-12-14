package com.google.android.libraries.navigation.internal.bs;

/* JADX INFO: loaded from: classes4.dex */
final class s extends ch {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.r f21193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f21195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f21197e;

    @Override // com.google.android.libraries.navigation.internal.bs.ch
    public final ci a() {
        com.google.android.libraries.geo.mapcore.api.model.r rVar;
        if (this.f21197e != 3 || (rVar = this.f21193a) == null) {
            throw new IllegalStateException();
        }
        return new t(rVar, this.f21195c, this.f21196d, this.f21194b);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.ch
    public final void b(long j7) {
        this.f21195c = j7;
        this.f21197e = (byte) (this.f21197e | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.ch
    public final void c(int i7) {
        this.f21196d = i7;
        this.f21197e = (byte) (this.f21197e | 2);
    }
}
