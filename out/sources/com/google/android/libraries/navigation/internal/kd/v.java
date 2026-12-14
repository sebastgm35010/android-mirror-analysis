package com.google.android.libraries.navigation.internal.kd;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    u f27590a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kq.x f27591d;

    @Deprecated
    public v(String str, x xVar) {
        this(str, xVar, 4, 2025, b.f27471a);
    }

    @Override // com.google.android.libraries.navigation.internal.kd.aa
    public final /* bridge */ /* synthetic */ Object a(com.google.android.libraries.navigation.internal.kb.n nVar) {
        return b();
    }

    public final synchronized u b() {
        try {
            if (this.f27590a == null) {
                this.f27590a = new u(new com.google.android.libraries.navigation.internal.kb.k(), af.f27329a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f27590a;
    }

    @Deprecated
    public v(String str, x xVar, int i7, int i8, com.google.android.libraries.navigation.internal.kq.x xVar2) {
        super(str, xVar);
        this.f27590a = null;
        this.f27591d = xVar2;
    }
}
