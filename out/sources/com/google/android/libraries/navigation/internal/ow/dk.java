package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
public final class dk implements com.google.android.libraries.navigation.internal.ps.bc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30603a = 255;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ps.bn f30604b;

    public dk() {
        com.google.android.libraries.navigation.internal.ps.ah ahVar = new com.google.android.libraries.navigation.internal.ps.ah();
        ahVar.f32351e = false;
        ahVar.f32352f = false;
        ahVar.f32366t = -1;
        this.f30604b = com.google.android.libraries.navigation.internal.ps.bn.h(new com.google.android.libraries.navigation.internal.ps.ai(ahVar));
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bc
    public final com.google.android.libraries.navigation.internal.ps.bn d(int i7, com.google.android.libraries.navigation.internal.afa.ey eyVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bc
    public final com.google.android.libraries.navigation.internal.ps.bn j(long j7) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bc
    public final com.google.android.libraries.navigation.internal.ps.bn k(int i7) {
        com.google.android.libraries.navigation.internal.ps.bn bnVar;
        synchronized (this.f30604b) {
            bnVar = this.f30604b;
        }
        return bnVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bc
    public final com.google.android.libraries.navigation.internal.ps.bn l(int i7) {
        throw null;
    }
}
