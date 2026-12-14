package com.google.android.libraries.navigation.internal.adh;

/* JADX INFO: loaded from: classes4.dex */
abstract class ae extends ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f15046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f15047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f15048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f15049d;

    public ae(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        byte[] bArr = new byte[Math.max(i7, 20)];
        this.f15046a = bArr;
        this.f15047b = bArr.length;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ai
    public final int b() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    final void c(byte b7) {
        int i7 = this.f15048c;
        this.f15048c = i7 + 1;
        this.f15046a[i7] = b7;
        this.f15049d++;
    }

    final void d(int i7) {
        int i8 = this.f15048c;
        byte[] bArr = this.f15046a;
        bArr[i8] = (byte) (i7 & 255);
        bArr[i8 + 1] = (byte) ((i7 >> 8) & 255);
        bArr[i8 + 2] = (byte) ((i7 >> 16) & 255);
        this.f15048c = i8 + 4;
        bArr[i8 + 3] = (byte) ((i7 >> 24) & 255);
        this.f15049d += 4;
    }

    final void e(long j7) {
        int i7 = this.f15048c;
        byte[] bArr = this.f15046a;
        bArr[i7] = (byte) (j7 & 255);
        bArr[i7 + 1] = (byte) ((j7 >> 8) & 255);
        bArr[i7 + 2] = (byte) ((j7 >> 16) & 255);
        bArr[i7 + 3] = (byte) (255 & (j7 >> 24));
        bArr[i7 + 4] = (byte) (((int) (j7 >> 32)) & 255);
        bArr[i7 + 5] = (byte) (((int) (j7 >> 40)) & 255);
        bArr[i7 + 6] = (byte) (((int) (j7 >> 48)) & 255);
        this.f15048c = i7 + 8;
        bArr[i7 + 7] = (byte) (((int) (j7 >> 56)) & 255);
        this.f15049d += 8;
    }

    final void f(int i7, int i8) {
        g(eu.c(i7, i8));
    }

    final void g(int i7) {
        if (!ai.f15055e) {
            while ((i7 & (-128)) != 0) {
                byte[] bArr = this.f15046a;
                int i8 = this.f15048c;
                this.f15048c = i8 + 1;
                bArr[i8] = (byte) ((i7 | 128) & 255);
                this.f15049d++;
                i7 >>>= 7;
            }
            byte[] bArr2 = this.f15046a;
            int i9 = this.f15048c;
            this.f15048c = i9 + 1;
            bArr2[i9] = (byte) i7;
            this.f15049d++;
            return;
        }
        long j7 = this.f15048c;
        while ((i7 & (-128)) != 0) {
            byte[] bArr3 = this.f15046a;
            int i10 = this.f15048c;
            this.f15048c = i10 + 1;
            em.p(bArr3, i10, (byte) ((i7 | 128) & 255));
            i7 >>>= 7;
        }
        byte[] bArr4 = this.f15046a;
        int i11 = this.f15048c;
        this.f15048c = i11 + 1;
        em.p(bArr4, i11, (byte) i7);
        this.f15049d += (int) (((long) this.f15048c) - j7);
    }

    final void h(long j7) {
        if (ai.f15055e) {
            long j8 = this.f15048c;
            while (true) {
                int i7 = (int) j7;
                if ((j7 & (-128)) == 0) {
                    byte[] bArr = this.f15046a;
                    int i8 = this.f15048c;
                    this.f15048c = i8 + 1;
                    em.p(bArr, i8, (byte) i7);
                    this.f15049d += (int) (((long) this.f15048c) - j8);
                    return;
                }
                byte[] bArr2 = this.f15046a;
                int i9 = this.f15048c;
                this.f15048c = i9 + 1;
                em.p(bArr2, i9, (byte) ((i7 | 128) & 255));
                j7 >>>= 7;
            }
        } else {
            while (true) {
                int i10 = (int) j7;
                if ((j7 & (-128)) == 0) {
                    byte[] bArr3 = this.f15046a;
                    int i11 = this.f15048c;
                    this.f15048c = i11 + 1;
                    bArr3[i11] = (byte) i10;
                    this.f15049d++;
                    return;
                }
                byte[] bArr4 = this.f15046a;
                int i12 = this.f15048c;
                this.f15048c = i12 + 1;
                bArr4[i12] = (byte) ((i10 | 128) & 255);
                this.f15049d++;
                j7 >>>= 7;
            }
        }
    }
}
