package com.google.android.libraries.navigation.internal.aad;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends InputStream implements InputStreamRetargetInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f6084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InputStream f6087e;

    public c(InputStream inputStream, int i7) {
        this.f6087e = inputStream;
        this.f6083a = i7;
        this.f6084b = new byte[Math.min(i7, 4096)];
    }

    private final boolean a() throws IOException {
        int i7 = this.f6083a;
        if (i7 <= 0) {
            return false;
        }
        if (this.f6085c < this.f6086d) {
            return true;
        }
        InputStream inputStream = this.f6087e;
        byte[] bArr = this.f6084b;
        int i8 = inputStream.read(bArr, 0, Math.min(i7, bArr.length));
        this.f6086d = i8;
        if (i8 <= 0) {
            this.f6083a = 0;
            return false;
        }
        this.f6085c = 0;
        return true;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f6086d - this.f6085c;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (!a()) {
            return -1;
        }
        this.f6083a--;
        byte[] bArr = this.f6084b;
        int i7 = this.f6085c;
        this.f6085c = i7 + 1;
        return bArr[i7] & 255;
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        if (!a()) {
            return -1;
        }
        int i9 = this.f6086d;
        int i10 = this.f6085c;
        int iMin = Math.min(i8, i9 - i10);
        System.arraycopy(this.f6084b, i10, bArr, i7, iMin);
        this.f6085c += iMin;
        this.f6083a -= iMin;
        return iMin;
    }
}
