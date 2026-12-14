package com.google.android.libraries.navigation.internal.adh;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends FilterInputStream implements InputStreamRetargetInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15019a;

    public a(InputStream inputStream, int i7) {
        super(inputStream);
        this.f15019a = i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        return Math.min(super.available(), this.f15019a);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (this.f15019a <= 0) {
            return -1;
        }
        int i7 = super.read();
        if (i7 >= 0) {
            this.f15019a--;
        }
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j7) throws IOException {
        int iSkip = (int) super.skip(Math.min(j7, this.f15019a));
        if (iSkip >= 0) {
            this.f15019a -= iSkip;
        }
        return iSkip;
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        int i9 = this.f15019a;
        if (i9 <= 0) {
            return -1;
        }
        int i10 = super.read(bArr, i7, Math.min(i8, i9));
        if (i10 >= 0) {
            this.f15019a -= i10;
        }
        return i10;
    }
}
