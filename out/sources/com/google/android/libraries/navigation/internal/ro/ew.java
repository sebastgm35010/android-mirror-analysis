package com.google.android.libraries.navigation.internal.ro;

/* JADX INFO: loaded from: classes4.dex */
final class ew implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f34602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rq.f f34603b;

    public ew(com.google.android.libraries.navigation.internal.ir.e eVar, long[] jArr, int i7, String str) {
        this.f34602a = eVar;
        this.f34603b = new com.google.android.libraries.navigation.internal.rq.f(jArr);
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final long a() {
        return -1L;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final void b() {
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final void c(a aVar) {
        if (aVar != null) {
            aVar.b(this);
        }
        this.f34602a.a(this.f34603b);
        if (aVar != null) {
            aVar.a(this);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final boolean d() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final int e() {
        return b.f34306d;
    }
}
