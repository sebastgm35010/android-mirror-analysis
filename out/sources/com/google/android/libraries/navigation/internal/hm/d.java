package com.google.android.libraries.navigation.internal.hm;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f25972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f25973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.p.d f25974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f25975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f25976e;

    @Override // com.google.android.libraries.navigation.internal.hm.w
    public final x a() {
        if (this.f25975d == 3) {
            return new e(this.f25972a, this.f25973b, this.f25976e, this.f25974c);
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.libraries.navigation.internal.hm.w
    public final void b(boolean z6) {
        this.f25976e = z6;
        this.f25975d = (byte) (this.f25975d | 2);
    }
}
