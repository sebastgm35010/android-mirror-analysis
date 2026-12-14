package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class Sa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f44203a = {1, 3, 1, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f44204b = {1, 1, 3, 1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f44205c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f44206d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f44207e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0654y f44208f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.huawei.hms.scankit.aiscan.common.A f44212j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<Qa> f44209g = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f44211i = new int[5];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<Qa> f44210h = new ArrayList();

    private static final class a implements Comparator<Qa>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f44213a;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Qa qa, Qa qa2) {
            int iCompare = Integer.compare(qa2.a(), qa.a());
            return iCompare == 0 ? Float.compare(Math.abs(qa.e() - this.f44213a), Math.abs(qa2.e() - this.f44213a)) : iCompare;
        }

        private a(float f7) {
            this.f44213a = f7;
        }
    }

    private static final class b implements Comparator<Qa>, Serializable {
        private b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Qa qa, Qa qa2) {
            return Float.compare(qa.e(), qa2.e());
        }
    }

    private static final class c implements Comparator<Qa>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f44214a;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Qa qa, Qa qa2) {
            return Float.compare(Math.abs(qa2.e() - this.f44214a), Math.abs(qa.e() - this.f44214a));
        }

        private c(float f7) {
            this.f44214a = f7;
        }
    }

    public Sa(C0654y c0654y, com.huawei.hms.scankit.aiscan.common.A a7) {
        this.f44208f = c0654y;
        this.f44212j = a7;
    }

    protected static float a(int[] iArr, int[] iArr2, float f7) {
        int length = iArr.length;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            i7 += iArr[i9];
            i8 += iArr2[i9];
        }
        if (i7 < i8) {
            return Float.POSITIVE_INFINITY;
        }
        float f8 = i7;
        float f9 = f8 / i8;
        float f10 = f7 * f9;
        float f11 = 0.0f;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            float f12 = iArr2[i10] * f9;
            float f13 = i11;
            float f14 = f13 > f12 ? f13 - f12 : f12 - f13;
            if (f14 > f10) {
                return Float.POSITIVE_INFINITY;
            }
            f11 += f14;
        }
        return f11 / f8;
    }

    private boolean b(int[] iArr, int[] iArr2) {
        int i7 = iArr2[0];
        if ((i7 & 1) != 0) {
            iArr[i7] = iArr[i7] + 1;
        } else if (i7 == 4) {
            if (a(iArr, false)) {
                boolean zA = a(iArr, iArr2[1], iArr2[2], false);
                if (zA) {
                    iArr2[4] = 2;
                }
                if (!zA) {
                    zA = a(iArr, iArr2[1], iArr2[2]);
                }
                if (zA) {
                    iArr2[0] = 0;
                    a(iArr);
                    return true;
                }
            }
            if (b(iArr)) {
                int i8 = iArr2[2];
                for (int i9 = iArr2[0]; i9 > 2; i9--) {
                    i8 -= iArr[i9];
                }
                if (b(iArr, iArr2[1], i8)) {
                    d(iArr);
                    iArr2[0] = 3;
                    return true;
                }
            }
            if (_a.f44293d && a(iArr, true) && a(iArr, iArr2[1], iArr2[2], true)) {
                iArr2[0] = 0;
                a(iArr);
                return true;
            }
            d(iArr);
            iArr2[0] = 3;
        } else {
            int i10 = i7 + 1;
            iArr2[0] = i10;
            iArr[i10] = iArr[i10] + 1;
        }
        return false;
    }

    private Qa[] c() throws C0546a {
        Qa[] qaArrA = this.f44209g.size() > 2 ? a(true) : null;
        if (this.f44209g.size() == 2) {
            int i7 = this.f44209g.get(0).e() > this.f44209g.get(1).e() ? 0 : 1;
            if (Math.max(this.f44209g.get(0).e(), this.f44209g.get(1).e()) / Math.min(this.f44209g.get(0).e(), this.f44209g.get(1).e()) > 1.5d) {
                Qa qa = this.f44209g.get(i7);
                this.f44209g.clear();
                this.f44209g.add(qa);
            }
        }
        if (this.f44209g.size() == 1 && this.f44210h.size() > 1) {
            qaArrA = g();
        }
        if (this.f44209g.size() == 1 && this.f44210h.size() == 1) {
            this.f44209g.addAll(this.f44210h);
            this.f44210h.clear();
        }
        if (this.f44209g.size() == 2) {
            try {
                qaArrA = h();
            } catch (C0546a unused) {
                qaArrA = b();
            }
        }
        if (this.f44209g.size() != 0) {
            return qaArrA;
        }
        this.f44209g.addAll(this.f44210h);
        return this.f44209g.size() < 20 ? a(false) : f();
    }

    private int[] d() {
        a(this.f44211i);
        return this.f44211i;
    }

    private static void e() {
        f44205c = false;
        f44206d = false;
    }

    private Qa[] f() throws C0546a {
        int size = this.f44209g.size();
        if (size < 3) {
            throw C0546a.a();
        }
        float fE = 0.0f;
        if (size > 3) {
            Iterator<Qa> it = this.f44209g.iterator();
            float f7 = 0.0f;
            float f8 = 0.0f;
            while (it.hasNext()) {
                float fE2 = it.next().e();
                f7 += fE2;
                f8 += fE2 * fE2;
            }
            float f9 = size;
            float f10 = f7 / f9;
            float fSqrt = (float) Math.sqrt((f8 / f9) - (f10 * f10));
            Collections.sort(this.f44209g, new c(f10));
            float fMax = Math.max(0.2f * f10, fSqrt);
            int i7 = 0;
            while (i7 < this.f44209g.size() && this.f44209g.size() > 3) {
                if (Math.abs(this.f44209g.get(i7).e() - f10) > fMax) {
                    this.f44209g.remove(i7);
                    i7--;
                }
                i7++;
            }
        }
        if (this.f44209g.size() > 3) {
            Iterator<Qa> it2 = this.f44209g.iterator();
            while (it2.hasNext()) {
                fE += it2.next().e();
            }
            Collections.sort(this.f44209g, new a(fE / this.f44209g.size()));
            List<Qa> list = this.f44209g;
            list.subList(3, list.size()).clear();
        }
        double[] dArr = {a(this.f44209g.get(0), this.f44209g.get(1)), a(this.f44209g.get(1), this.f44209g.get(2)), a(this.f44209g.get(0), this.f44209g.get(2))};
        Arrays.sort(dArr);
        double d7 = dArr[1];
        double d8 = dArr[0];
        if (Math.abs(((d7 + d8) - dArr[2]) / ((Math.sqrt(d8) * 2.0d) * Math.sqrt(dArr[1]))) <= 0.25d) {
            return new Qa[]{this.f44209g.get(0), this.f44209g.get(1), this.f44209g.get(2)};
        }
        throw C0546a.a();
    }

    private Qa[] g() throws C0546a {
        boolean z6;
        Collections.sort(this.f44210h, f44207e);
        double[] dArr = new double[3];
        Qa[] qaArr = new Qa[3];
        int i7 = 0;
        double d7 = Double.MAX_VALUE;
        while (i7 < this.f44209g.size()) {
            Qa qa = this.f44209g.get(i7);
            float fE = qa.e();
            int i8 = 0;
            while (i8 < this.f44210h.size() - 1) {
                Qa qa2 = this.f44210h.get(i8);
                double dE = qa2.e() / fE;
                if (dE <= 1.25d && dE >= 0.75d) {
                    double dA = a(qa, qa2);
                    if (Math.sqrt(dA) >= fE * 13.0f) {
                        int i9 = i8 + 1;
                        while (i9 < this.f44210h.size()) {
                            Qa qa3 = this.f44210h.get(i9);
                            int i10 = i7;
                            double dE2 = qa3.e() / fE;
                            if (dE2 > 1.25d || dE2 < 0.75d) {
                                z6 = true;
                            } else {
                                dArr[0] = dA;
                                dArr[1] = a(qa2, qa3);
                                dArr[2] = a(qa, qa3);
                                Arrays.sort(dArr);
                                double dAbs = Math.abs(dArr[2] - (dArr[1] * 2.0d)) + Math.abs(dArr[2] - (dArr[0] * 2.0d));
                                double d8 = dArr[2];
                                double d9 = dAbs / d8;
                                z6 = true;
                                double d10 = dArr[1];
                                double d11 = dArr[0];
                                double dSqrt = ((d10 + d11) - d8) / ((Math.sqrt(d11) * 2.0d) * Math.sqrt(dArr[1]));
                                if (d9 < d7 && Math.abs(dSqrt) < 0.2d) {
                                    qaArr[0] = qa;
                                    qaArr[1] = qa2;
                                    qaArr[2] = qa3;
                                    d7 = d9;
                                }
                            }
                            i9++;
                            i7 = i10;
                        }
                    }
                }
                i8++;
                i7 = i7;
            }
            i7++;
        }
        if (d7 != Double.MAX_VALUE) {
            return qaArr;
        }
        throw C0546a.a();
    }

    private Qa[] h() throws C0546a {
        Qa qa;
        Qa qa2;
        double d7;
        char c7 = 0;
        Qa qa3 = this.f44209g.get(0);
        char c8 = 1;
        Qa qa4 = this.f44209g.get(1);
        Qa qa5 = this.f44209g.get(1);
        double dA = a(qa3, qa4);
        double[] dArr = new double[3];
        float fMin = Math.min(qa3.e(), qa4.e());
        Collections.sort(this.f44209g, new c(fMin));
        int i7 = 0;
        double d8 = Double.MAX_VALUE;
        while (i7 < this.f44210h.size()) {
            Qa qa6 = this.f44210h.get(i7);
            float fE = qa6.e();
            if (fE > 1.25f * fMin || fE < 0.75f * fMin) {
                qa = qa3;
                qa2 = qa4;
                d7 = dA;
            } else {
                dArr[c7] = dA;
                dArr[c8] = a(qa4, qa6);
                dArr[2] = a(qa3, qa6);
                Arrays.sort(dArr);
                double dAbs = Math.abs(dArr[2] - (dArr[c8] * 2.0d)) + Math.abs(dArr[2] - (dArr[c7] * 2.0d));
                double d9 = dArr[2];
                double d10 = dAbs / d9;
                double d11 = dArr[c8];
                double d12 = dArr[c7];
                double dSqrt = ((d11 + d12) - d9) / ((Math.sqrt(d12) * 2.0d) * Math.sqrt(dArr[c8]));
                if (!_a.f44293d || Math.abs(dSqrt) >= 0.25d) {
                    qa = qa3;
                    qa2 = qa4;
                    d7 = dA;
                } else {
                    char c9 = (qa3.b() >= ((float) this.f44208f.d()) * 0.3f || qa4.b() <= ((float) this.f44208f.d()) * 0.7f) ? c7 : (char) 1;
                    boolean z6 = qa4.b() < ((float) this.f44208f.d()) * 0.3f && qa3.b() > ((float) this.f44208f.d()) * 0.7f;
                    boolean z7 = qa3.c() < ((float) this.f44208f.b()) * 0.3f && qa4.c() > ((float) this.f44208f.b()) * 0.7f;
                    qa2 = qa4;
                    boolean z8 = qa4.c() < ((float) this.f44208f.b()) * 0.3f && qa3.c() > ((float) this.f44208f.b()) * 0.7f;
                    qa = qa3;
                    boolean z9 = qa6.b() < ((float) this.f44208f.d()) * 0.3f || qa6.b() > ((float) this.f44208f.d()) * 0.7f;
                    d7 = dA;
                    boolean z10 = qa6.c() < ((float) this.f44208f.b()) * 0.3f || qa6.c() > ((float) this.f44208f.b()) * 0.7f;
                    if (((c9 != 0 || z6) && !z9) || ((z7 || z8) && !z10)) {
                    }
                }
                if (d10 < d8 && Math.abs(dSqrt) < 0.25d) {
                    qa5 = qa6;
                    d8 = d10;
                }
            }
            i7++;
            qa4 = qa2;
            qa3 = qa;
            dA = d7;
            c7 = 0;
            c8 = 1;
        }
        if (d8 == Double.MAX_VALUE) {
            throw C0546a.a();
        }
        this.f44209g.add(qa5);
        return new Qa[]{this.f44209g.get(0), this.f44209g.get(1), this.f44209g.get(2)};
    }

    protected final void d(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    final Ta a() throws C0546a {
        int iB = this.f44208f.b();
        int iD = this.f44208f.d();
        int i7 = (iB * 3) / 388;
        if (i7 < 3) {
            i7 = 3;
        }
        if (_a.f44299j) {
            i7 = 2;
        }
        a(i7, iB, iD);
        Qa[] qaArrC = c();
        if (qaArrC != null) {
            com.huawei.hms.scankit.aiscan.common.z.a(qaArrC);
            if (((double) (this.f44208f.b() * this.f44208f.d())) / (Math.sqrt(a(qaArrC[0], qaArrC[1])) * Math.sqrt(a(qaArrC[1], qaArrC[2]))) <= 900.0d) {
                return new Ta(qaArrC);
            }
            throw C0546a.a();
        }
        throw C0546a.a();
    }

    private boolean d(int i7, int i8, int i9, int[] iArr) {
        int i10;
        int i11;
        int i12;
        C0654y c0654y = this.f44208f;
        while (i7 >= 0 && !c0654y.b(i8, i7) && (i12 = iArr[3]) <= i9) {
            iArr[3] = i12 + 1;
            i7--;
        }
        if (i7 >= 0 && iArr[3] <= i9) {
            while (i7 >= 0 && c0654y.b(i8, i7) && (i11 = iArr[2]) <= i9) {
                iArr[2] = i11 + 1;
                i7--;
            }
            if (i7 >= 0 && iArr[2] <= i9) {
                while (i7 >= 0 && !c0654y.b(i8, i7)) {
                    int i13 = iArr[1];
                    if (i13 > i9) {
                        break;
                    }
                    iArr[1] = i13 + 1;
                    i7--;
                }
                if (i7 >= 0 && iArr[1] <= i9) {
                    while (i7 >= 0 && c0654y.b(i8, i7) && (i10 = iArr[0]) <= i9) {
                        iArr[0] = i10 + 1;
                        i7--;
                    }
                    return iArr[0] > i9;
                }
            }
        }
        return true;
    }

    private void a(int i7, int i8, int i9) {
        int i10;
        int[] iArr = new int[5];
        for (int i11 = i7 - 1; i11 < i8; i11 += i7) {
            a(iArr);
            int[] iArr2 = {0, i11, 0, i9, i7};
            int i12 = 0;
            while (i12 < i9) {
                iArr2[2] = i12;
                if (this.f44208f.b(i12, i11)) {
                    a(iArr, iArr2);
                } else {
                    if (b(iArr, iArr2)) {
                    }
                    i12++;
                }
                i12 = iArr2[2];
                i7 = iArr2[4];
                i12++;
            }
            if (b(iArr)) {
                i10 = i9;
                for (int i13 = iArr2[0]; i13 > 2; i13--) {
                    i10 -= iArr[i13];
                }
                b(iArr, i11, i10);
            } else {
                i10 = i9;
            }
            if (a(iArr, false) && a(iArr, i11, i10, false)) {
                i7 = 2;
            }
        }
    }

    protected static boolean c(int[] iArr) {
        int i7 = 0;
        for (int i8 = 0; i8 < 5; i8++) {
            int i9 = iArr[i8];
            if (i9 == 0) {
                return false;
            }
            i7 += i9;
        }
        if (i7 < 7) {
            return false;
        }
        float f7 = i7 / 7.0f;
        float f8 = 0.75f * f7;
        return Math.abs(f7 - ((float) iArr[0])) < f8 && Math.abs(f7 - ((float) iArr[1])) < f8 && Math.abs((f7 * 3.0f) - ((float) iArr[2])) < 3.0f * f8 && Math.abs(f7 - ((float) iArr[3])) < f8 && Math.abs(f7 - ((float) iArr[4])) < f8;
    }

    private float b(int i7, int i8, int i9, int i10, boolean z6) {
        int i11;
        int i12;
        C0654y c0654y = this.f44208f;
        int iB = c0654y.b();
        int[] iArrD = d();
        if (b(i7, i8, i9, iArrD)) {
            return Float.NaN;
        }
        int i13 = i7 + 1;
        while (i13 < iB && c0654y.b(i8, i13)) {
            iArrD[2] = iArrD[2] + 1;
            i13++;
        }
        if (i13 == iB) {
            return Float.NaN;
        }
        while (i13 < iB && !c0654y.b(i8, i13) && (i12 = iArrD[3]) < i9) {
            iArrD[3] = i12 + 1;
            i13++;
        }
        if (i13 == iB || iArrD[3] >= i9) {
            return Float.NaN;
        }
        while (i13 < iB && c0654y.b(i8, i13) && (i11 = iArrD[4]) < i9) {
            iArrD[4] = i11 + 1;
            i13++;
        }
        int i14 = iArrD[4];
        if (i14 >= i9 && !f44206d && !f44205c) {
            return Float.NaN;
        }
        int i15 = iArrD[0] + iArrD[1] + iArrD[2] + iArrD[3] + i14;
        if (z6) {
            if (Math.abs(i15 - i10) * 5 >= i10 * 3 && !f44206d && !f44205c) {
                return Float.NaN;
            }
        } else if (i15 >= i10 * 3 || i15 * 3 <= i10) {
            return Float.NaN;
        }
        if (a(iArrD, z6)) {
            return a(iArrD, i13);
        }
        return Float.NaN;
    }

    private boolean c(int i7, int i8, int i9, int[] iArr) {
        int i10;
        int i11;
        C0654y c0654y = this.f44208f;
        while (i7 >= 0 && !c0654y.b(i8, i7) && (i11 = iArr[1]) <= i9) {
            iArr[1] = i11 + 1;
            i7--;
        }
        if (i7 < 0 || iArr[1] > i9) {
            return true;
        }
        while (i7 >= 0 && c0654y.b(i8, i7) && (i10 = iArr[0]) <= i9) {
            iArr[0] = i10 + 1;
            i7--;
        }
        return iArr[0] > i9;
    }

    private void a(int[] iArr, int[] iArr2) {
        int i7 = iArr2[0];
        if ((i7 & 1) == 1) {
            iArr2[0] = i7 + 1;
        }
        int i8 = iArr2[0];
        if (i8 >= 0 && i8 < iArr.length) {
            iArr[i8] = iArr[i8] + 1;
        }
        if (iArr2[2] == iArr2[3] - 1 && iArr2[0] == 4) {
            if (a(iArr, false)) {
                boolean zA = a(iArr, iArr2[1], iArr2[2], false);
                if (zA) {
                    iArr2[4] = 2;
                }
                if (!zA) {
                    zA = a(iArr, iArr2[1], iArr2[2]);
                }
                if (zA) {
                    iArr2[0] = 0;
                    a(iArr);
                    while (iArr2[2] < this.f44208f.d() && !this.f44208f.b(iArr2[2], iArr2[1])) {
                        iArr2[2] = iArr2[2] + 1;
                    }
                }
            }
            if (_a.f44293d && a(iArr, true) && a(iArr, iArr2[1], iArr2[2], true)) {
                iArr2[0] = 0;
                a(iArr);
            }
        }
    }

    private boolean b(int i7, int i8, int i9, int[] iArr) {
        int i10;
        C0654y c0654y = this.f44208f;
        while (i7 >= 0 && c0654y.b(i8, i7)) {
            iArr[2] = iArr[2] + 1;
            i7--;
        }
        if (i7 < 0) {
            return true;
        }
        while (i7 >= 0 && !c0654y.b(i8, i7)) {
            int i11 = iArr[1];
            if (i11 > i9) {
                break;
            }
            iArr[1] = i11 + 1;
            i7--;
        }
        if (i7 < 0 || iArr[1] > i9) {
            return true;
        }
        while (i7 >= 0 && c0654y.b(i8, i7) && (i10 = iArr[0]) <= i9) {
            iArr[0] = i10 + 1;
            i7--;
        }
        return (iArr[0] <= i9 || f44206d || f44205c) ? false : true;
    }

    protected static boolean b(int[] iArr) {
        int i7 = 0;
        for (int i8 = 0; i8 < 3; i8++) {
            int i9 = iArr[i8];
            if (i9 == 0) {
                return false;
            }
            i7 += i9;
        }
        if (i7 < 7) {
            return false;
        }
        float f7 = i7 / 7.0f;
        float f8 = 0.5f * f7;
        return Math.abs(f7 - ((float) iArr[0])) < f8 && Math.abs((5.0f * f7) - ((float) iArr[1])) < f8 && Math.abs(f7 - ((float) iArr[2])) < f8;
    }

    private static float a(int[] iArr, int i7) {
        return ((i7 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    private float b(int i7, int i8, int i9, int i10) {
        int i11;
        C0654y c0654y = this.f44208f;
        int iB = c0654y.b();
        int[] iArrD = d();
        if (d(i7, i8, i9, iArrD)) {
            return Float.NaN;
        }
        int i12 = i7 + 1;
        while (i12 < iB && !c0654y.b(i8, i12) && (i11 = iArrD[3]) <= i9) {
            iArrD[3] = i11 + 1;
            i12++;
        }
        if (i12 < 0 || iArrD[3] > i9) {
            return Float.NaN;
        }
        while (i12 < iB && c0654y.b(i8, i12)) {
            iArrD[4] = iArrD[4] + 1;
            i12++;
        }
        int i13 = iArrD[4];
        if (i13 <= i9 && Math.abs(((((iArrD[0] + iArrD[1]) + iArrD[2]) + iArrD[3]) + i13) - i10) * 5 < i10 * 2 && a(iArrD, true)) {
            return a(iArrD, i12);
        }
        return Float.NaN;
    }

    protected static boolean a(int[] iArr, boolean z6) {
        float f7;
        float f8;
        e();
        int i7 = 0;
        for (int i8 = 0; i8 < 5; i8++) {
            int i9 = iArr[i8];
            if (i9 == 0) {
                return false;
            }
            i7 += i9;
        }
        if (i7 < 7) {
            return false;
        }
        if (z6 && _a.f44293d) {
            f8 = 0.75f;
            f7 = 1.0f;
        } else {
            f7 = 3.0f;
            f8 = 0.5f;
        }
        float f9 = i7 / 7.0f;
        float f10 = f8 * f9;
        if (Math.abs(f9 - iArr[0]) < f10 && Math.abs(f9 - iArr[1]) < f10 && Math.abs((3.0f * f9) - iArr[2]) < f7 * f10 && Math.abs(f9 - iArr[3]) < f10 && Math.abs(f9 - iArr[4]) < f10) {
            return true;
        }
        if (!z6) {
            return false;
        }
        int[] iArr2 = new int[iArr.length - 1];
        int i10 = 0;
        while (i10 < iArr.length - 1) {
            int i11 = i10 + 1;
            iArr2[i10] = iArr[i11];
            i10 = i11;
        }
        int[] iArr3 = new int[iArr.length - 1];
        for (int i12 = 0; i12 < iArr.length - 1; i12++) {
            iArr3[i12] = iArr[i12];
        }
        float fA = a(iArr2, f44203a, 0.5f);
        float fA2 = a(iArr3, f44204b, 0.5f);
        boolean z7 = fA < 0.3f;
        f44205c = z7;
        boolean z8 = fA2 < 0.3f;
        f44206d = z8;
        return z7 || z8;
    }

    protected final boolean b(int[] iArr, int i7, int i8) {
        int i9 = iArr[0];
        int i10 = iArr[1];
        int i11 = i9 + i10 + iArr[2];
        float f7 = i8 - (i11 / 2);
        int i12 = (int) f7;
        float fA = a(i7, i12, i10, i11);
        if (Float.isNaN(fA)) {
            int i13 = iArr[1];
            fA = a(i7, (int) (f7 - ((i13 * 2) / 5)), (int) (((i13 * 2) / 5) + f7), i13, i11);
            if (Float.isNaN(fA) && _a.f44293d) {
                fA = b(i7, i12, iArr[1], i11);
            }
        }
        if (Float.isNaN(fA)) {
            return false;
        }
        return a(false, fA, f7, i11 / 7.0f);
    }

    protected final void a(int[] iArr) {
        for (int i7 = 0; i7 < iArr.length; i7++) {
            iArr[i7] = 0;
        }
    }

    private boolean a(int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int[] iArrD = d();
        int i12 = 0;
        while (i7 >= i12 && i8 >= i12 && this.f44208f.b(i8 - i12, i7 - i12)) {
            iArrD[2] = iArrD[2] + 1;
            i12++;
        }
        if (iArrD[2] == 0) {
            return false;
        }
        while (i7 >= i12 && i8 >= i12 && !this.f44208f.b(i8 - i12, i7 - i12)) {
            iArrD[1] = iArrD[1] + 1;
            i12++;
        }
        if (iArrD[1] == 0) {
            return false;
        }
        while (i7 >= i12 && i8 >= i12 && this.f44208f.b(i8 - i12, i7 - i12)) {
            iArrD[0] = iArrD[0] + 1;
            i12++;
        }
        if (iArrD[0] == 0) {
            return false;
        }
        int iB = this.f44208f.b();
        int iD = this.f44208f.d();
        int i13 = 1;
        while (true) {
            int i14 = i7 + i13;
            if (i14 >= iB || (i11 = i8 + i13) >= iD || !this.f44208f.b(i11, i14)) {
                break;
            }
            iArrD[2] = iArrD[2] + 1;
            i13++;
        }
        while (true) {
            int i15 = i7 + i13;
            if (i15 >= iB || (i10 = i8 + i13) >= iD || this.f44208f.b(i10, i15)) {
                break;
            }
            iArrD[3] = iArrD[3] + 1;
            i13++;
        }
        if (iArrD[3] == 0) {
            return false;
        }
        while (true) {
            int i16 = i7 + i13;
            if (i16 >= iB || (i9 = i8 + i13) >= iD || !this.f44208f.b(i9, i16)) {
                break;
            }
            iArrD[4] = iArrD[4] + 1;
            i13++;
        }
        if (iArrD[4] == 0) {
            return false;
        }
        return c(iArrD);
    }

    private Qa[] b() throws C0546a {
        Qa qa = this.f44209g.get(0);
        Qa qa2 = this.f44209g.get(1);
        float[] fArr = qa.b() < qa2.b() ? new float[]{qa.b(), qa2.b()} : new float[]{qa2.b(), qa.b()};
        float[] fArr2 = qa.b() < qa2.b() ? new float[]{qa.c(), qa2.c()} : new float[]{qa2.c(), qa.c()};
        float fE = (qa.e() + qa2.e()) / 2.0f;
        float fE2 = ((qa.e() + qa2.e()) * 7.0f) / 1.5f;
        if (Math.abs(fArr[0] - fArr[1]) > fE2 && Math.abs(fArr2[0] - fArr2[1]) <= fE2) {
            float f7 = fArr[0];
            float f8 = fArr2[0];
            this.f44209g.add(new Qa((f7 + f8) - fArr2[1], (f8 + fArr[1]) - f7, fE, false, 0));
        } else if (Math.abs(fArr[0] - fArr[1]) <= fE2 && Math.abs(fArr2[0] - fArr2[1]) > fE2) {
            float f9 = fArr[0];
            float f10 = fArr[1];
            if (f9 < f10) {
                float f11 = fArr2[0] + f10;
                float f12 = fArr2[1];
                this.f44209g.add(new Qa(f11 - f12, (f12 + f10) - f9, fE, false, 0));
            } else {
                float f13 = fArr2[1] + f9;
                float f14 = fArr2[0];
                this.f44209g.add(new Qa(f13 - f14, (f14 + f9) - f10, fE, false, 0));
            }
        } else if (Math.abs(fArr[0] - fArr[1]) > fE2 && Math.abs(fArr2[0] - fArr2[1]) > fE2) {
            float f15 = fArr[0];
            float f16 = fArr[1];
            float f17 = fArr2[1];
            float f18 = fArr2[0];
            this.f44209g.add(new Qa((((f15 + f16) + f17) - f18) / 2.0f, (((f18 + f17) + f15) - f16) / 2.0f, fE, false, 0));
        }
        if (this.f44209g.size() == 3) {
            return new Qa[]{this.f44209g.get(0), this.f44209g.get(1), this.f44209g.get(2)};
        }
        throw C0546a.a();
    }

    private float a(int i7, int i8, int i9, int i10, boolean z6) {
        int i11;
        int i12;
        C0654y c0654y = this.f44208f;
        int iD = c0654y.d();
        int[] iArrD = d();
        if (a(i7, i8, i9, iArrD)) {
            return Float.NaN;
        }
        int i13 = i7 + 1;
        while (i13 < iD && c0654y.b(i13, i8)) {
            iArrD[2] = iArrD[2] + 1;
            i13++;
        }
        if (i13 == iD) {
            return Float.NaN;
        }
        while (i13 < iD && !c0654y.b(i13, i8) && (i12 = iArrD[3]) < i9) {
            iArrD[3] = i12 + 1;
            i13++;
        }
        if (i13 == iD || iArrD[3] >= i9) {
            return Float.NaN;
        }
        while (i13 < iD && c0654y.b(i13, i8) && (i11 = iArrD[4]) < i9) {
            iArrD[4] = i11 + 1;
            i13++;
        }
        int i14 = iArrD[4];
        if (i14 >= i9 && !f44206d && !f44205c) {
            return Float.NaN;
        }
        if ((Math.abs(((((iArrD[0] + iArrD[1]) + iArrD[2]) + iArrD[3]) + i14) - i10) * 5 < i10 || f44206d || f44205c) && a(iArrD, z6)) {
            return a(iArrD, i13);
        }
        return Float.NaN;
    }

    private boolean a(int i7, int i8, int i9, int[] iArr) {
        int i10;
        C0654y c0654y = this.f44208f;
        while (i7 >= 0 && c0654y.b(i7, i8)) {
            iArr[2] = iArr[2] + 1;
            i7--;
        }
        if (i7 < 0) {
            return true;
        }
        while (i7 >= 0 && !c0654y.b(i7, i8)) {
            int i11 = iArr[1];
            if (i11 > i9) {
                break;
            }
            iArr[1] = i11 + 1;
            i7--;
        }
        if (i7 < 0 || iArr[1] > i9) {
            return true;
        }
        while (i7 >= 0 && c0654y.b(i7, i8) && (i10 = iArr[0]) <= i9) {
            iArr[0] = i10 + 1;
            i7--;
        }
        return (iArr[0] <= i9 || f44206d || f44205c) ? false : true;
    }

    protected final boolean a(int[] iArr, int i7, int i8, boolean z6) {
        int i9;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = i10 + i11 + i12 + i13 + i14;
        if (f44205c) {
            i9 = i11 + i11 + i12 + i13 + i14;
        } else {
            i9 = f44206d ? i10 + i11 + i12 + i13 + i13 : i15;
        }
        int iA = (int) a(iArr, i8);
        float fB = b(i7, iA, iArr[2], i9, z6);
        if (!Float.isNaN(fB)) {
            float f7 = i9 / 7.0f;
            int i16 = (int) fB;
            float fA = a(iA, i16, iArr[2], i9, z6);
            if (!Float.isNaN(fA) && (a(i16, (int) fA) || (z6 && (f44206d || f44205c)))) {
                if (!z6) {
                    for (int i17 = 0; i17 < this.f44209g.size(); i17++) {
                        Qa qa = this.f44209g.get(i17);
                        if (qa.a(f7, fB, fA)) {
                            this.f44209g.set(i17, qa.a(fB, fA, f7, true));
                            return true;
                        }
                    }
                    Qa qa2 = new Qa(fA, fB, f7, true);
                    this.f44209g.add(qa2);
                    com.huawei.hms.scankit.aiscan.common.A a7 = this.f44212j;
                    if (a7 != null) {
                        a7.a(qa2);
                    }
                    return true;
                }
                return a(false, fB, fA, f7);
            }
        }
        return false;
    }

    private static double a(Qa qa, Qa qa2) {
        double dB = qa.b() - qa2.b();
        double dC = qa.c() - qa2.c();
        return (dB * dB) + (dC * dC);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006c  */
    private Qa[] a(boolean z6) throws C0546a {
        float f7;
        Collections.sort(this.f44209g, f44207e);
        float f8 = z6 ? 0.4f : 0.25f;
        double[] dArr = new double[3];
        Qa[] qaArr = new Qa[3];
        int i7 = 0;
        double d7 = Double.MAX_VALUE;
        while (true) {
            char c7 = 2;
            if (i7 >= this.f44209g.size() - 2) {
                break;
            }
            Qa qa = this.f44209g.get(i7);
            float fE = qa.e();
            i7++;
            int i8 = i7;
            while (i8 < this.f44209g.size() - 1) {
                Qa qa2 = this.f44209g.get(i8);
                double dA = a(qa, qa2);
                i8++;
                int i9 = i8;
                while (i9 < this.f44209g.size()) {
                    Qa qa3 = this.f44209g.get(i9);
                    if (qa3.e() > 1.4f * fE) {
                        f7 = fE;
                    } else {
                        dArr[0] = dA;
                        dArr[1] = a(qa2, qa3);
                        dArr[c7] = a(qa, qa3);
                        Arrays.sort(dArr);
                        double dAbs = Math.abs(dArr[c7] - (dArr[1] * 2.0d)) + Math.abs(dArr[c7] - (dArr[0] * 2.0d));
                        double d8 = dArr[c7];
                        double d9 = dAbs / d8;
                        double d10 = dArr[1];
                        double d11 = dArr[0];
                        double dSqrt = ((d10 + d11) - d8) / ((Math.sqrt(d11) * 2.0d) * Math.sqrt(dArr[1]));
                        if (d9 < d7) {
                            f7 = fE;
                            if (Math.abs(dSqrt) < f8) {
                                qaArr[0] = qa;
                                qaArr[1] = qa2;
                                c7 = 2;
                                qaArr[2] = qa3;
                                d7 = d9;
                            } else {
                                c7 = 2;
                            }
                        } else {
                            f7 = fE;
                        }
                    }
                    i9++;
                    fE = f7;
                }
            }
        }
        if (Double.MAX_VALUE != d7) {
            return qaArr;
        }
        throw C0546a.a();
    }

    private float a(int i7, int i8, int i9, int i10) {
        int i11;
        int i12;
        C0654y c0654y = this.f44208f;
        int iB = c0654y.b();
        int[] iArrD = d();
        if (c(i7, i8, i9, iArrD)) {
            return Float.NaN;
        }
        int i13 = i7 + 1;
        while (i13 < iB && !c0654y.b(i8, i13)) {
            int i14 = iArrD[1];
            if (i14 > i9) {
                break;
            }
            iArrD[1] = i14 + 1;
            i13++;
        }
        if (i13 < 0 || iArrD[1] > i9) {
            return Float.NaN;
        }
        while (i13 < iB && c0654y.b(i8, i13)) {
            iArrD[2] = iArrD[2] + 1;
            i13++;
        }
        if (i13 == iB) {
            return Float.NaN;
        }
        while (i13 < iB && !c0654y.b(i8, i13) && (i12 = iArrD[3]) < i9) {
            iArrD[3] = i12 + 1;
            i13++;
        }
        if (i13 == iB || iArrD[3] >= i9) {
            return Float.NaN;
        }
        while (i13 < iB && c0654y.b(i8, i13) && (i11 = iArrD[4]) < i9) {
            iArrD[4] = i11 + 1;
            i13++;
        }
        int i15 = iArrD[4];
        if (i15 >= i9 || Math.abs(((((iArrD[0] + iArrD[1]) + iArrD[2]) + iArrD[3]) + i15) - i10) * 5 >= i10 * 2) {
            return Float.NaN;
        }
        if (_a.f44293d) {
            if (a(iArrD, true)) {
                return a(iArrD, i13);
            }
            return Float.NaN;
        }
        if (a(iArrD, false)) {
            return a(iArrD, i13);
        }
        return Float.NaN;
    }

    private float a(int i7, int i8, int i9, int i10, int i11) {
        int i12;
        int i13;
        C0654y c0654y = this.f44208f;
        int iB = c0654y.b();
        int i14 = i8;
        while (i14 <= i9) {
            int[] iArrD = d();
            int i15 = i7;
            while (i15 >= 0 && !c0654y.b(i14, i15) && (i13 = iArrD[1]) <= i10) {
                iArrD[1] = i13 + 1;
                i15--;
            }
            if (i15 >= 0) {
                double d7 = ((double) i10) * 1.5d;
                if (iArrD[1] > d7) {
                    continue;
                } else {
                    while (i15 >= 0 && c0654y.b(i14, i15) && (i12 = iArrD[0]) <= i10) {
                        iArrD[0] = i12 + 1;
                        i15--;
                    }
                    if (iArrD[0] > i10 / 2) {
                        continue;
                    } else {
                        int i16 = i7 + 1;
                        while (i16 < iB && !c0654y.b(i14, i16)) {
                            int i17 = iArrD[1];
                            if (i17 > i10) {
                                break;
                            }
                            iArrD[1] = i17 + 1;
                            i16++;
                        }
                        if (i16 >= 0 && iArrD[1] <= d7) {
                            while (i16 < iB && c0654y.b(i14, i16)) {
                                iArrD[2] = iArrD[2] + 1;
                                i16++;
                            }
                            if (Math.abs(((iArrD[0] + iArrD[1]) + iArrD[2]) - i11) * 5 < i11 * 2 && b(iArrD)) {
                                return (i16 - (iArrD[1] / 2)) - iArrD[2];
                            }
                        }
                    }
                }
            }
            i14 += i9 - i8;
        }
        return Float.NaN;
    }

    protected final boolean a(int[] iArr, int i7, int i8) {
        int i9 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        float fA = a(iArr, i8);
        float fB = b(i7, (int) fA, iArr[2], i9, false);
        if (Float.isNaN(fB)) {
            int i10 = iArr[2];
            int i11 = iArr[1];
            int i12 = iArr[3];
            fB = a(i7, (int) ((fA - (i10 / 2)) - (i11 / 2)), (int) ((i10 / 2) + fA + (i12 / 2)), i11 + i10 + i12, i9);
        }
        if (Float.isNaN(fB)) {
            return false;
        }
        return a(false, fB, fA, i9 / 7.0f);
    }

    private boolean a(boolean z6, float f7, float f8, float f9) {
        for (int i7 = 0; i7 < this.f44210h.size(); i7++) {
            Qa qa = this.f44210h.get(i7);
            if (qa.a(f9, f7, f8)) {
                this.f44210h.set(i7, qa.a(f7, f8, f9, false));
                return true;
            }
        }
        if (z6) {
            return true;
        }
        Qa qa2 = new Qa(f8, f7, f9, false);
        this.f44210h.add(qa2);
        com.huawei.hms.scankit.aiscan.common.A a7 = this.f44212j;
        if (a7 == null) {
            return true;
        }
        a7.a(qa2);
        return true;
    }
}
