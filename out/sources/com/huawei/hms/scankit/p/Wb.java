package com.huawei.hms.scankit.p;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
final class Wb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Wb f44264a = new Wb(Xb.f44272a, 0, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Xb f44266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f44267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f44268e;

    private Wb(Xb xb, int i7, int i8, int i9) {
        this.f44266c = xb;
        this.f44265b = i7;
        this.f44267d = i8;
        this.f44268e = i9;
    }

    int a() {
        return this.f44267d;
    }

    int b() {
        return this.f44268e;
    }

    int c() {
        return this.f44265b;
    }

    public String toString() {
        String[] strArr = Ub.f44234a;
        if (com.huawei.hms.scankit.util.b.a(strArr, this.f44265b)) {
            return String.format(Locale.ENGLISH, "%s bits=%d bytes=%d", strArr[this.f44265b], Integer.valueOf(this.f44268e), Integer.valueOf(this.f44267d));
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    Wb a(int i7, int i8) {
        int i9 = this.f44268e;
        Xb xbA = this.f44266c;
        int i10 = this.f44265b;
        if (i7 != i10) {
            int i11 = Ub.f44235b[i10][i7];
            int i12 = 65535 & i11;
            int i13 = i11 >> 16;
            xbA = xbA.a(i12, i13);
            i9 += i13;
        }
        int i14 = i7 == 2 ? 4 : 5;
        return new Wb(xbA.a(i8, i14), i7, 0, i9 + i14);
    }

    Wb b(int i7, int i8) {
        Xb xbA = this.f44266c;
        int i9 = this.f44265b;
        int i10 = i9 == 2 ? 4 : 5;
        if (i9 >= 0) {
            int[][] iArr = Ub.f44237d;
            if (i9 < iArr.length && i7 > 0) {
                int[] iArr2 = iArr[i9];
                if (i7 < iArr2.length) {
                    xbA = xbA.a(iArr2[i7], i10);
                }
            }
        }
        return new Wb(xbA.a(i8, 5), this.f44265b, 0, this.f44268e + i10 + 5);
    }

    Wb a(int i7) {
        int i8;
        Xb xbA = this.f44266c;
        int i9 = this.f44265b;
        int i10 = this.f44268e;
        if (i9 == 4 || i9 == 2) {
            int i11 = Ub.f44235b[i9][0];
            int i12 = 65535 & i11;
            int i13 = i11 >> 16;
            xbA = xbA.a(i12, i13);
            i10 += i13;
            i9 = 0;
        }
        int i14 = this.f44267d;
        if (i14 == 0 || i14 == 31) {
            i8 = 18;
        } else {
            i8 = i14 == 62 ? 9 : 8;
        }
        Wb wb = new Wb(xbA, i9, i14 + 1, i10 + i8);
        return wb.f44267d == 2078 ? wb.b(i7 + 1) : wb;
    }

    Wb b(int i7) {
        int i8 = this.f44267d;
        return i8 == 0 ? this : new Wb(this.f44266c.b(i7 - i8, i8), this.f44265b, 0, this.f44268e);
    }

    boolean a(Wb wb) {
        int i7;
        int i8 = this.f44268e + (Ub.f44235b[this.f44265b][wb.f44265b] >> 16);
        int i9 = wb.f44267d;
        if (i9 > 0 && ((i7 = this.f44267d) == 0 || i7 > i9)) {
            i8 += 10;
        }
        return i8 <= wb.f44268e;
    }

    C0650x a(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (Xb xbA = b(bArr.length).f44266c; xbA != null; xbA = xbA.a()) {
            linkedList.addFirst(xbA);
        }
        C0650x c0650x = new C0650x();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((Xb) it.next()).a(c0650x, bArr);
        }
        return c0650x;
    }
}
