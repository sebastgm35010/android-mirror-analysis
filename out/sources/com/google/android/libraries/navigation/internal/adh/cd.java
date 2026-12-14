package com.google.android.libraries.navigation.internal.adh;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class cd extends InputStream implements InputStreamRetargetInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator f15146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f15147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15148c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f15151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f15152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f15153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f15154i;

    public cd(Iterable iterable) {
        this.f15146a = iterable.iterator();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f15148c++;
        }
        this.f15149d = -1;
        if (b()) {
            return;
        }
        this.f15147b = ca.f15144c;
        this.f15149d = 0;
        this.f15150e = 0;
        this.f15154i = 0L;
    }

    private final void a(int i7) {
        int i8 = this.f15150e + i7;
        this.f15150e = i8;
        if (i8 == this.f15147b.limit()) {
            b();
        }
    }

    private final boolean b() {
        this.f15149d++;
        if (!this.f15146a.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) this.f15146a.next();
        this.f15147b = byteBuffer;
        this.f15150e = byteBuffer.position();
        if (this.f15147b.hasArray()) {
            this.f15151f = true;
            this.f15152g = this.f15147b.array();
            this.f15153h = this.f15147b.arrayOffset();
        } else {
            this.f15151f = false;
            this.f15154i = em.g(this.f15147b);
            this.f15152g = null;
        }
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.f15149d == this.f15148c) {
            return -1;
        }
        if (this.f15151f) {
            int i7 = this.f15152g[this.f15150e + this.f15153h] & 255;
            a(1);
            return i7;
        }
        int iA = em.a(((long) this.f15150e) + this.f15154i) & 255;
        a(1);
        return iA;
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        if (this.f15149d == this.f15148c) {
            return -1;
        }
        int iLimit = this.f15147b.limit();
        int i9 = this.f15150e;
        int i10 = iLimit - i9;
        if (i8 > i10) {
            i8 = i10;
        }
        if (this.f15151f) {
            System.arraycopy(this.f15152g, i9 + this.f15153h, bArr, i7, i8);
            a(i8);
        } else {
            int iPosition = this.f15147b.position();
            this.f15147b.position(this.f15150e);
            this.f15147b.get(bArr, i7, i8);
            this.f15147b.position(iPosition);
            a(i8);
        }
        return i8;
    }
}
