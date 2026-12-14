package com.google.android.libraries.navigation.internal.adh;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
final class dp extends InputStream implements InputStreamRetargetInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dq f15229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Cdo f15230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u f15231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f15235g;

    public dp(dq dqVar) {
        this.f15229a = dqVar;
        d();
    }

    private final int a() {
        return this.f15229a.f15238d - (this.f15234f + this.f15233e);
    }

    private final int b(byte[] bArr, int i7, int i8) {
        int i9 = i8;
        while (i9 > 0) {
            c();
            u uVar = this.f15231c;
            if (uVar == null) {
                break;
            }
            int i10 = this.f15232d;
            int i11 = this.f15233e;
            int iMin = Math.min(i10 - i11, i9);
            if (bArr != null) {
                uVar.z(bArr, i11, i7, iMin);
                i7 += iMin;
            }
            this.f15233e += iMin;
            i9 -= iMin;
        }
        return i8 - i9;
    }

    private final void c() {
        if (this.f15231c != null) {
            int i7 = this.f15233e;
            int i8 = this.f15232d;
            if (i7 == i8) {
                this.f15234f += i8;
                int iD = 0;
                this.f15233e = 0;
                if (this.f15230b.hasNext()) {
                    u next = this.f15230b.next();
                    this.f15231c = next;
                    iD = next.d();
                } else {
                    this.f15231c = null;
                }
                this.f15232d = iD;
            }
        }
    }

    private final void d() {
        Cdo cdo = new Cdo(this.f15229a);
        this.f15230b = cdo;
        u next = cdo.next();
        this.f15231c = next;
        this.f15232d = next.d();
        this.f15233e = 0;
        this.f15234f = 0;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return a();
    }

    @Override // java.io.InputStream
    public final void mark(int i7) {
        this.f15235g = this.f15234f + this.f15233e;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        c();
        u uVar = this.f15231c;
        if (uVar == null) {
            return -1;
        }
        int i7 = this.f15233e;
        this.f15233e = i7 + 1;
        return uVar.a(i7) & 255;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        d();
        b(null, 0, this.f15235g);
    }

    @Override // java.io.InputStream
    public final long skip(long j7) {
        if (j7 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (j7 > 2147483647L) {
            j7 = 2147483647L;
        }
        return b(null, 0, (int) j7);
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) {
        bArr.getClass();
        if (i7 >= 0 && i8 >= 0 && i8 <= bArr.length - i7) {
            int iB = b(bArr, i7, i8);
            if (iB == 0) {
                return (i8 > 0 || a() == 0) ? -1 : 0;
            }
            return iB;
        }
        throw new IndexOutOfBoundsException();
    }
}
