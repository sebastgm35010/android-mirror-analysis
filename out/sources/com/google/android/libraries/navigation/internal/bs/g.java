package com.google.android.libraries.navigation.internal.bs;

/* JADX INFO: loaded from: classes4.dex */
final class g extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f21108e;

    @Override // com.google.android.libraries.navigation.internal.bs.b
    public final c a() {
        if (this.f21108e == 15) {
            return new h(this.f21104a, this.f21105b, this.f21106c, this.f21107d);
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.libraries.navigation.internal.bs.b
    public final void b(int i7) {
        this.f21106c = i7;
        this.f21108e = (byte) (this.f21108e | 4);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.b
    public final void c(int i7) {
        this.f21107d = i7;
        this.f21108e = (byte) (this.f21108e | 8);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.b
    public final void d(int i7) {
        this.f21104a = i7;
        this.f21108e = (byte) (this.f21108e | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.b
    public final void e(int i7) {
        this.f21105b = i7;
        this.f21108e = (byte) (this.f21108e | 2);
    }
}
