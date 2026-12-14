package com.google.android.libraries.navigation.internal.yo;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
abstract class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f40530a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    @Override // com.google.android.libraries.navigation.internal.yo.c, com.google.android.libraries.navigation.internal.yo.n
    public final n a(byte[] bArr) {
        ar.q(bArr);
        e(bArr, bArr.length);
        return this;
    }

    protected abstract void b(byte b7);

    @Override // com.google.android.libraries.navigation.internal.yo.n
    public final void c(byte b7) {
        b(b7);
    }

    @Override // com.google.android.libraries.navigation.internal.yo.c, com.google.android.libraries.navigation.internal.yo.n
    public final n d(byte[] bArr, int i7) {
        ar.j(0, i7, bArr.length);
        e(bArr, i7);
        return this;
    }

    protected void e(byte[] bArr, int i7) {
        throw null;
    }
}
