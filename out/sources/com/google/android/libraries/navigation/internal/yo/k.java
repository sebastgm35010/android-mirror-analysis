package com.google.android.libraries.navigation.internal.yo;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class k extends l implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f40552a;

    public k(long j7) {
        this.f40552a = j7;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final int a() {
        return (int) this.f40552a;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final int b() {
        return 64;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final long c() {
        return this.f40552a;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final boolean d(l lVar) {
        return this.f40552a == lVar.c();
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final byte[] e() {
        long j7 = this.f40552a;
        return new byte[]{(byte) j7, (byte) (j7 >> 8), (byte) (j7 >> 16), (byte) (j7 >> 24), (byte) (j7 >> 32), (byte) (j7 >> 40), (byte) (j7 >> 48), (byte) (j7 >> 56)};
    }
}
