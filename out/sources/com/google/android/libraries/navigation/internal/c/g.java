package com.google.android.libraries.navigation.internal.c;

import androidx.annotation.VisibleForTesting;
import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class g extends FilterInputStream implements InputStreamRetargetInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f21466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f21467b;

    public g(InputStream inputStream, long j7) {
        super(inputStream);
        this.f21466a = j7;
    }

    final long a() {
        return this.f21466a - this.f21467b;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i7 = super.read();
        if (i7 != -1) {
            this.f21467b++;
        }
        return i7;
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        int i9 = super.read(bArr, i7, i8);
        if (i9 != -1) {
            this.f21467b += (long) i9;
        }
        return i9;
    }
}
