package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* JADX INFO: loaded from: classes4.dex */
final class q extends v {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15334e;

    public q(byte[] bArr, int i7, int i8) {
        super(bArr);
        x.q(i7, i7 + i8, bArr.length);
        this.f15333d = i7;
        this.f15334e = i8;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    @Override // com.google.android.libraries.navigation.internal.adh.v, com.google.android.libraries.navigation.internal.adh.x
    public final byte a(int i7) {
        x.y(i7, this.f15334e);
        return this.f15337a[this.f15333d + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.adh.v, com.google.android.libraries.navigation.internal.adh.x
    public final byte b(int i7) {
        return this.f15337a[this.f15333d + i7];
    }

    @Override // com.google.android.libraries.navigation.internal.adh.v
    protected final int c() {
        return this.f15333d;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.v, com.google.android.libraries.navigation.internal.adh.x
    public final int d() {
        return this.f15334e;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.v, com.google.android.libraries.navigation.internal.adh.x
    protected final void e(byte[] bArr, int i7, int i8, int i9) {
        System.arraycopy(this.f15337a, this.f15333d + i7, bArr, i8, i9);
    }

    Object writeReplace() {
        return new v(B());
    }
}
