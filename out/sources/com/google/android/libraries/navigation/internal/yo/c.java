package com.google.android.libraries.navigation.internal.yo;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
abstract class c implements n {
    @Override // com.google.android.libraries.navigation.internal.yo.n
    public n a(byte[] bArr) {
        return d(bArr, bArr.length);
    }

    @Override // com.google.android.libraries.navigation.internal.yo.n
    public n d(byte[] bArr, int i7) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.n
    public n f(CharSequence charSequence, Charset charset) {
        return a(charSequence.toString().getBytes(charset));
    }

    @Override // com.google.android.libraries.navigation.internal.yo.n
    public void g(int i7) {
        c((byte) i7);
        c((byte) (i7 >>> 8));
        c((byte) (i7 >>> 16));
        c((byte) (i7 >> 24));
    }

    @Override // com.google.android.libraries.navigation.internal.yo.n
    public void h(long j7) {
        for (int i7 = 0; i7 < 64; i7 += 8) {
            c((byte) (j7 >>> i7));
        }
    }
}
