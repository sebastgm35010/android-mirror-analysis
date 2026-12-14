package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class af extends ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f15050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15052c;

    public af(byte[] bArr, int i7, int i8) {
        int length = bArr.length;
        if (((length - i8) | i8) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i8)));
        }
        this.f15050a = bArr;
        this.f15052c = 0;
        this.f15051b = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai, com.google.android.libraries.navigation.internal.adh.n
    public final void a(byte[] bArr, int i7, int i8) throws IOException {
        e(bArr, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void aA(x xVar) throws IOException {
        w(xVar.d());
        xVar.o(this);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void aw() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void ax(byte b7) throws IOException {
        try {
            byte[] bArr = this.f15050a;
            int i7 = this.f15052c;
            this.f15052c = i7 + 1;
            bArr[i7] = b7;
        } catch (IndexOutOfBoundsException e7) {
            throw new ag(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f15052c), Integer.valueOf(this.f15051b), 1), e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void ay(int i7, boolean z6) throws IOException {
        u(i7, 0);
        ax(z6 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void az(int i7, x xVar) throws IOException {
        u(i7, 2);
        aA(xVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final int b() {
        return this.f15051b - this.f15052c;
    }

    public final void e(byte[] bArr, int i7, int i8) throws IOException {
        try {
            System.arraycopy(bArr, i7, this.f15050a, this.f15052c, i8);
            this.f15052c += i8;
        } catch (IndexOutOfBoundsException e7) {
            throw new ag(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f15052c), Integer.valueOf(this.f15051b), Integer.valueOf(i8)), e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void i(int i7, int i8) throws IOException {
        u(i7, 5);
        j(i8);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void j(int i7) throws IOException {
        try {
            byte[] bArr = this.f15050a;
            int i8 = this.f15052c;
            bArr[i8] = (byte) (i7 & 255);
            bArr[i8 + 1] = (byte) ((i7 >> 8) & 255);
            bArr[i8 + 2] = (byte) ((i7 >> 16) & 255);
            this.f15052c = i8 + 4;
            bArr[i8 + 3] = (byte) ((i7 >> 24) & 255);
        } catch (IndexOutOfBoundsException e7) {
            throw new ag(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f15052c), Integer.valueOf(this.f15051b), 1), e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void k(int i7, long j7) throws IOException {
        u(i7, 1);
        l(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void l(long j7) throws IOException {
        try {
            byte[] bArr = this.f15050a;
            int i7 = this.f15052c;
            bArr[i7] = (byte) (((int) j7) & 255);
            bArr[i7 + 1] = (byte) (((int) (j7 >> 8)) & 255);
            bArr[i7 + 2] = (byte) (((int) (j7 >> 16)) & 255);
            bArr[i7 + 3] = (byte) (((int) (j7 >> 24)) & 255);
            bArr[i7 + 4] = (byte) (((int) (j7 >> 32)) & 255);
            bArr[i7 + 5] = (byte) (((int) (j7 >> 40)) & 255);
            bArr[i7 + 6] = (byte) (((int) (j7 >> 48)) & 255);
            this.f15052c = i7 + 8;
            bArr[i7 + 7] = (byte) (((int) (j7 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e7) {
            throw new ag(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f15052c), Integer.valueOf(this.f15051b), 1), e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void m(int i7, int i8) throws IOException {
        u(i7, 0);
        n(i8);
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
        int i7 = this.f15052c;
        try {
            int iW = ai.W(str.length() * 3);
            int iW2 = ai.W(str.length());
            if (iW2 != iW) {
                w(er.b(str));
                this.f15052c = er.a(str, this.f15050a, this.f15052c, b());
                return;
            }
            int i8 = i7 + iW2;
            this.f15052c = i8;
            int iA = er.a(str, this.f15050a, i8, b());
            this.f15052c = i7;
            w((iA - i7) - iW2);
            this.f15052c = iA;
        } catch (eq e7) {
            this.f15052c = i7;
            ad(str, e7);
        } catch (IndexOutOfBoundsException e8) {
            throw new ag(e8);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void u(int i7, int i8) throws IOException {
        w(eu.c(i7, i8));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void v(int i7, int i8) throws IOException {
        u(i7, 0);
        w(i8);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void w(int i7) throws IOException {
        while ((i7 & (-128)) != 0) {
            try {
                byte[] bArr = this.f15050a;
                int i8 = this.f15052c;
                this.f15052c = i8 + 1;
                bArr[i8] = (byte) ((i7 | 128) & 255);
                i7 >>>= 7;
            } catch (IndexOutOfBoundsException e7) {
                throw new ag(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f15052c), Integer.valueOf(this.f15051b), 1), e7);
            }
        }
        byte[] bArr2 = this.f15050a;
        int i9 = this.f15052c;
        this.f15052c = i9 + 1;
        bArr2[i9] = (byte) i7;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void x(int i7, long j7) throws IOException {
        u(i7, 0);
        y(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void y(long j7) throws IOException {
        if (!ai.f15055e || b() < 10) {
            while ((j7 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f15050a;
                    int i7 = this.f15052c;
                    this.f15052c = i7 + 1;
                    bArr[i7] = (byte) ((((int) j7) | 128) & 255);
                    j7 >>>= 7;
                } catch (IndexOutOfBoundsException e7) {
                    throw new ag(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f15052c), Integer.valueOf(this.f15051b), 1), e7);
                }
            }
            byte[] bArr2 = this.f15050a;
            int i8 = this.f15052c;
            this.f15052c = i8 + 1;
            bArr2[i8] = (byte) j7;
            return;
        }
        while (true) {
            int i9 = (int) j7;
            if ((j7 & (-128)) == 0) {
                byte[] bArr3 = this.f15050a;
                int i10 = this.f15052c;
                this.f15052c = i10 + 1;
                em.p(bArr3, i10, (byte) i9);
                return;
            }
            byte[] bArr4 = this.f15050a;
            int i11 = this.f15052c;
            this.f15052c = i11 + 1;
            em.p(bArr4, i11, (byte) ((i9 | 128) & 255));
            j7 >>>= 7;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final void z(byte[] bArr, int i7) throws IOException {
        w(i7);
        e(bArr, 0, i7);
    }
}
