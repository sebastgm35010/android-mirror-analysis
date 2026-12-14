package com.google.android.libraries.navigation.internal.adh;

/* JADX INFO: loaded from: classes4.dex */
final class co implements cw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cw[] f15176a;

    public co(cw... cwVarArr) {
        this.f15176a = cwVarArr;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cw
    public final cv a(Class cls) {
        for (int i7 = 0; i7 < 2; i7++) {
            cw cwVar = this.f15176a[i7];
            if (cwVar.b(cls)) {
                return cwVar.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.cw
    public final boolean b(Class cls) {
        for (int i7 = 0; i7 < 2; i7++) {
            if (this.f15176a[i7].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
