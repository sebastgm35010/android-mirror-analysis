package com.google.android.libraries.navigation.internal.yq;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
final class j extends OutputStream {
    public final String toString() {
        return "ByteStreams.nullOutputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(int i7) {
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        ar.q(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i7, int i8) {
        ar.q(bArr);
        ar.j(i7, i8 + i7, bArr.length);
    }
}
