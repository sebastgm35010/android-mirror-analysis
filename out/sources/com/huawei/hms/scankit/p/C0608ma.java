package com.huawei.hms.scankit.p;

import java.util.Formatter;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
class C0608ma {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0588ha f44493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0592ia[] f44494b;

    C0608ma(C0588ha c0588ha) {
        this.f44493a = new C0588ha(c0588ha);
        this.f44494b = new C0592ia[(c0588ha.d() - c0588ha.f()) + 1];
    }

    final void a(int i7, C0592ia c0592ia) {
        this.f44494b[c(i7)] = c0592ia;
    }

    final C0592ia b(int i7) {
        C0592ia c0592ia;
        C0592ia c0592ia2;
        C0592ia c0592iaA = a(i7);
        if (c0592iaA != null) {
            return c0592iaA;
        }
        for (int i8 = 1; i8 < 5; i8++) {
            int iC = c(i7) - i8;
            if (iC >= 0 && (c0592ia2 = this.f44494b[iC]) != null) {
                return c0592ia2;
            }
            int iC2 = c(i7) + i8;
            C0592ia[] c0592iaArr = this.f44494b;
            if (iC2 < c0592iaArr.length && (c0592ia = c0592iaArr[iC2]) != null) {
                return c0592ia;
            }
        }
        return null;
    }

    final int c(int i7) {
        return i7 - this.f44493a.f();
    }

    public String toString() {
        Formatter formatter = new Formatter();
        try {
            int i7 = 0;
            for (C0592ia c0592ia : this.f44494b) {
                if (c0592ia == null) {
                    int i8 = i7 + 1;
                    formatter.format("%3d:    |   %n", Integer.valueOf(i7));
                    i7 = i8;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i7), Integer.valueOf(c0592ia.c()), Integer.valueOf(c0592ia.e()));
                    i7++;
                }
            }
            String string = formatter.toString();
            formatter.close();
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    formatter.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    final C0592ia a(int i7) {
        return this.f44494b[c(i7)];
    }

    final C0588ha a() {
        return this.f44493a;
    }

    final C0592ia[] b() {
        return this.f44494b;
    }
}
