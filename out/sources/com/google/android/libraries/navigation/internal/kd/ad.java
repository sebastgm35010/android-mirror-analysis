package com.google.android.libraries.navigation.internal.kd;

/* JADX INFO: loaded from: classes4.dex */
public final class ad extends aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ac f27327a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kq.x f27328d;

    public ad(String str, x xVar) {
        this(str, xVar, 12, 2300, b.f27471a);
    }

    @Override // com.google.android.libraries.navigation.internal.kd.aa
    public final /* bridge */ /* synthetic */ Object a(com.google.android.libraries.navigation.internal.kb.n nVar) {
        return b();
    }

    public final synchronized ac b() {
        try {
            if (this.f27327a == null) {
                this.f27327a = new ac(new com.google.android.libraries.navigation.internal.kb.m());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f27327a;
    }

    @Deprecated
    public ad(String str, x xVar, int i7, int i8) {
        this(str, xVar, i7, i8, b.f27471a);
    }

    @Deprecated
    public ad(String str, x xVar, int i7, int i8, com.google.android.libraries.navigation.internal.kq.x xVar2) {
        super(str, xVar);
        this.f27327a = null;
        this.f27328d = xVar2;
    }
}
