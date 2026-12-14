package com.huawei.hms.scankit.p;

import java.util.Arrays;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0570cc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f44337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f44340d;

    public C0570cc(CharSequence charSequence, int i7, int i8) {
        this.f44337a = charSequence;
        this.f44339c = i7;
        this.f44338b = i8;
        byte[] bArr = new byte[i7 * i8];
        this.f44340d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    private boolean b(int i7, int i8) {
        return this.f44340d[(i8 * this.f44339c) + i7] >= 0;
    }

    private void c(int i7) {
        a(this.f44338b - 3, 0, i7, 1);
        a(this.f44338b - 2, 0, i7, 2);
        a(this.f44338b - 1, 0, i7, 3);
        a(0, this.f44339c - 2, i7, 4);
        a(0, this.f44339c - 1, i7, 5);
        a(1, this.f44339c - 1, i7, 6);
        a(2, this.f44339c - 1, i7, 7);
        a(3, this.f44339c - 1, i7, 8);
    }

    private void d(int i7) {
        a(this.f44338b - 1, 0, i7, 1);
        a(this.f44338b - 1, this.f44339c - 1, i7, 2);
        a(0, this.f44339c - 3, i7, 3);
        a(0, this.f44339c - 2, i7, 4);
        a(0, this.f44339c - 1, i7, 5);
        a(1, this.f44339c - 3, i7, 6);
        a(1, this.f44339c - 2, i7, 7);
        a(1, this.f44339c - 1, i7, 8);
    }

    public final boolean a(int i7, int i8) {
        return this.f44340d[(i8 * this.f44339c) + i7] == 1;
    }

    private void a(int i7, int i8, boolean z6) {
        this.f44340d[(i8 * this.f44339c) + i7] = z6 ? (byte) 1 : (byte) 0;
    }

    private void b(int i7) {
        a(this.f44338b - 3, 0, i7, 1);
        a(this.f44338b - 2, 0, i7, 2);
        a(this.f44338b - 1, 0, i7, 3);
        a(0, this.f44339c - 4, i7, 4);
        a(0, this.f44339c - 3, i7, 5);
        a(0, this.f44339c - 2, i7, 6);
        a(0, this.f44339c - 1, i7, 7);
        a(1, this.f44339c - 1, i7, 8);
    }

    public final void a() {
        int i7;
        int i8;
        int i9 = 0;
        int i10 = 0;
        int i11 = 4;
        while (true) {
            if (i11 == this.f44338b && i9 == 0) {
                a(i10);
                i10++;
            }
            if (i11 == this.f44338b - 2 && i9 == 0 && this.f44339c % 4 != 0) {
                b(i10);
                i10++;
            }
            if (i11 == this.f44338b - 2 && i9 == 0 && this.f44339c % 8 == 4) {
                c(i10);
                i10++;
            }
            if (i11 == this.f44338b + 4 && i9 == 2 && this.f44339c % 8 == 0) {
                d(i10);
                i10++;
            }
            while (true) {
                if (i11 < this.f44338b && i9 >= 0 && !b(i9, i11)) {
                    a(i11, i9, i10);
                    i10++;
                }
                int i12 = i11 - 2;
                int i13 = i9 + 2;
                if (i12 < 0 || i13 >= this.f44339c) {
                    break;
                }
                i11 = i12;
                i9 = i13;
            }
            int i14 = i11 - 1;
            int i15 = i9 + 5;
            while (true) {
                if (i14 >= 0 && i15 < this.f44339c && !b(i15, i14)) {
                    a(i14, i15, i10);
                    i10++;
                }
                int i16 = i14 + 2;
                int i17 = i15 - 2;
                i7 = this.f44338b;
                if (i16 >= i7 || i17 < 0) {
                    break;
                }
                i14 = i16;
                i15 = i17;
            }
            i11 = i14 + 5;
            i9 = i15 - 1;
            if (i11 >= i7 && i9 >= (i8 = this.f44339c)) {
                break;
            }
        }
        if (b(i8 - 1, i7 - 1)) {
            return;
        }
        a(this.f44339c - 1, this.f44338b - 1, true);
        a(this.f44339c - 2, this.f44338b - 2, true);
    }

    private void a(int i7, int i8, int i9, int i10) {
        if (i7 < 0) {
            int i11 = this.f44338b;
            i7 += i11;
            i8 += 4 - ((i11 + 4) % 8);
        }
        if (i8 < 0) {
            int i12 = this.f44339c;
            i8 += i12;
            i7 += 4 - ((i12 + 4) % 8);
        }
        a(i8, i7, (this.f44337a.charAt(i9) & (1 << (8 - i10))) != 0);
    }

    private void a(int i7, int i8, int i9) {
        int i10 = i7 - 2;
        int i11 = i8 - 2;
        a(i10, i11, i9, 1);
        int i12 = i8 - 1;
        a(i10, i12, i9, 2);
        int i13 = i7 - 1;
        a(i13, i11, i9, 3);
        a(i13, i12, i9, 4);
        a(i13, i8, i9, 5);
        a(i7, i11, i9, 6);
        a(i7, i12, i9, 7);
        a(i7, i8, i9, 8);
    }

    private void a(int i7) {
        a(this.f44338b - 1, 0, i7, 1);
        a(this.f44338b - 1, 1, i7, 2);
        a(this.f44338b - 1, 2, i7, 3);
        a(0, this.f44339c - 2, i7, 4);
        a(0, this.f44339c - 1, i7, 5);
        a(1, this.f44339c - 1, i7, 6);
        a(2, this.f44339c - 1, i7, 7);
        a(3, this.f44339c - 1, i7, 8);
    }
}
