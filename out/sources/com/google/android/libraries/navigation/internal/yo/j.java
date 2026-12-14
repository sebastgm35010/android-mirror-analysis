package com.google.android.libraries.navigation.internal.yo;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class j extends l implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f40551a;

    public j(int i7) {
        this.f40551a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final int a() {
        return this.f40551a;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final int b() {
        return 32;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final long c() {
        throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final boolean d(l lVar) {
        return this.f40551a == lVar.a();
    }

    @Override // com.google.android.libraries.navigation.internal.yo.l
    public final byte[] e() {
        int i7 = this.f40551a;
        return new byte[]{(byte) i7, (byte) (i7 >> 8), (byte) (i7 >> 16), (byte) (i7 >> 24)};
    }
}
