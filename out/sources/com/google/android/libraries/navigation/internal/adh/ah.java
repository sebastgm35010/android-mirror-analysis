package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class ah extends ae {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final OutputStream f15053g;

    public ah(OutputStream outputStream, int i7) {
        super(i7);
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f15053g = outputStream;
    }

    private final void au() throws IOException {
        this.f15053g.write(this.f15046a, 0, this.f15048c);
        this.f15048c = 0;
    }

    private final void av(int i7) throws IOException {
        if (this.f15047b - this.f15048c < i7) {
            au();
        }
    }

    public final void A(byte[] bArr, int i7, int i8) throws IOException {
        int i9 = this.f15047b;
        int i10 = this.f15048c;
        int i11 = i9 - i10;
        if (i11 >= i8) {
            System.arraycopy(bArr, i7, this.f15046a, i10, i8);
            this.f15048c += i8;
            this.f15049d += i8;
            return;
        }
        System.arraycopy(bArr, i7, this.f15046a, i10, i11);
        int i12 = i7 + i11;
        this.f15048c = this.f15047b;
        this.f15049d += i11;
        au();
        int i13 = i8 - i11;
        if (i13 <= this.f15047b) {
            System.arraycopy(bArr, i12, this.f15046a, 0, i13);
            this.f15048c = i13;
        } else {
            this.f15053g.write(bArr, i12, i13);
        }
        this.f15049d += i13;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai, com.google.android.libraries.navigation.internal.adh.n
    public final void a(byte[] bArr, int i7, int i8) throws IOException {
        A(bArr, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void aA(x xVar) throws IOException {
        w(xVar.d());
        xVar.o(this);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void aw() throws IOException {
        if (this.f15048c > 0) {
            au();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void ax(byte b7) throws IOException {
        if (this.f15048c == this.f15047b) {
            au();
        }
        c(b7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void ay(int i7, boolean z6) throws IOException {
        av(11);
        f(i7, 0);
        c(z6 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void az(int i7, x xVar) throws IOException {
        u(i7, 2);
        aA(xVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void i(int i7, int i8) throws IOException {
        av(14);
        f(i7, 5);
        d(i8);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void j(int i7) throws IOException {
        av(4);
        d(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void k(int i7, long j7) throws IOException {
        av(18);
        f(i7, 1);
        e(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void l(long j7) throws IOException {
        av(8);
        e(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void m(int i7, int i8) throws IOException {
        av(20);
        f(i7, 0);
        if (i8 >= 0) {
            g(i8);
        } else {
            h(i8);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void n(int i7) throws IOException {
        if (i7 >= 0) {
            w(i7);
        } else {
            y(i7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void o(int i7, cy cyVar, dr drVar) throws IOException {
        u(i7, 2);
        w(((c) cyVar).j(drVar));
        drVar.j(cyVar, this.f15056f);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void p(cy cyVar) throws IOException {
        w(cyVar.p());
        cyVar.aI(this);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void q(int i7, cy cyVar) throws IOException {
        u(1, 3);
        v(2, i7);
        u(3, 2);
        p(cyVar);
        u(1, 4);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void r(int i7, x xVar) throws IOException {
        u(1, 3);
        v(2, i7);
        az(3, xVar);
        u(1, 4);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void s(int i7, String str) throws IOException {
        u(i7, 2);
        t(str);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void t(String str) throws IOException {
        int iB;
        try {
            int length = str.length() * 3;
            int iW = ai.W(length);
            int i7 = iW + length;
            int i8 = this.f15047b;
            if (i7 > i8) {
                byte[] bArr = new byte[length];
                int iA = er.a(str, bArr, 0, length);
                w(iA);
                A(bArr, 0, iA);
                return;
            }
            if (i7 > i8 - this.f15048c) {
                au();
            }
            int iW2 = ai.W(str.length());
            int i9 = this.f15048c;
            try {
                if (iW2 == iW) {
                    int i10 = i9 + iW2;
                    this.f15048c = i10;
                    int iA2 = er.a(str, this.f15046a, i10, this.f15047b - i10);
                    this.f15048c = i9;
                    iB = (iA2 - i9) - iW2;
                    g(iB);
                    this.f15048c = iA2;
                } else {
                    iB = er.b(str);
                    g(iB);
                    this.f15048c = er.a(str, this.f15046a, this.f15048c, iB);
                }
                this.f15049d += iB;
            } catch (eq e7) {
                this.f15049d -= this.f15048c - i9;
                this.f15048c = i9;
                throw e7;
            } catch (ArrayIndexOutOfBoundsException e8) {
                throw new ag(e8);
            }
        } catch (eq e9) {
            ad(str, e9);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void u(int i7, int i8) throws IOException {
        w(eu.c(i7, i8));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void v(int i7, int i8) throws IOException {
        av(20);
        f(i7, 0);
        g(i8);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void w(int i7) throws IOException {
        av(5);
        g(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void x(int i7, long j7) throws IOException {
        av(20);
        f(i7, 0);
        h(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void y(long j7) throws IOException {
        av(10);
        h(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void z(byte[] bArr, int i7) throws IOException {
        w(i7);
        A(bArr, 0, i7);
    }
}
