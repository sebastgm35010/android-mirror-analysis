package com.google.android.libraries.navigation.internal.ro;

/* JADX INFO: loaded from: classes4.dex */
public final class cf implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c[] f34408a;

    public cf(c[] cVarArr) {
        this.f34408a = cVarArr;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final long a() {
        if (e() == b.f34306d) {
            return -1L;
        }
        long j7 = 0;
        for (c cVar : this.f34408a) {
            long jA = cVar.a();
            if (jA != -1) {
                j7 += jA;
            }
        }
        return j7;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final void b() {
        for (c cVar : this.f34408a) {
            cVar.b();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final void c(a aVar) {
        new ce(this, aVar).c();
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final boolean d() {
        for (c cVar : this.f34408a) {
            if (!cVar.d()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final int e() {
        for (c cVar : this.f34408a) {
            if (cVar.e() != b.f34306d) {
                return cVar.e();
            }
        }
        return b.f34306d;
    }
}
