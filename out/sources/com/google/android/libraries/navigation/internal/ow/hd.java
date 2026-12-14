package com.google.android.libraries.navigation.internal.ow;

import android.util.LongSparseArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
public final class hd implements com.google.android.libraries.navigation.internal.ox.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final he f30854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LongSparseArray f30855b = new LongSparseArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final hc f30856c;

    public hd(he heVar) {
        this.f30854a = heVar;
        this.f30856c = new hc(heVar);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.as
    public final int a() {
        return 2;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.as
    public final com.google.android.libraries.navigation.internal.nu.s b(com.google.android.libraries.navigation.internal.ace.fy fyVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.as
    public final com.google.android.libraries.navigation.internal.nu.an c(long j7) {
        bb bbVar;
        synchronized (this) {
            try {
                bbVar = (bb) this.f30855b.get(j7);
                if (bbVar == null) {
                    bbVar = new bb((int) j7, this.f30856c);
                    this.f30855b.put(j7, bbVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bbVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bc
    public final com.google.android.libraries.navigation.internal.ps.bn d(int i7, com.google.android.libraries.navigation.internal.afa.ey eyVar) {
        return he.z(i7, (com.google.android.libraries.navigation.internal.ps.v) this.f30854a.f30865h.get(), eyVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bc
    public final com.google.android.libraries.navigation.internal.ps.bn j(long j7) {
        return this.f30854a.t(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bc
    public final com.google.android.libraries.navigation.internal.ps.bn k(int i7) {
        return com.google.android.libraries.navigation.internal.ps.bn.f32553a;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bc
    public final com.google.android.libraries.navigation.internal.ps.bn l(int i7) {
        com.google.android.libraries.navigation.internal.ps.bp bpVarU = this.f30854a.u();
        return bpVarU != null ? bpVarU.b(i7) : com.google.android.libraries.navigation.internal.ps.bn.f32553a;
    }
}
