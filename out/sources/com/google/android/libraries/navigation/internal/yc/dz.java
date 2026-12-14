package com.google.android.libraries.navigation.internal.yc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class dz extends AbstractMap implements Serializable, az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient Object[] f39833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient Object[] f39834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f39835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient int f39836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f39837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int[] f39838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient az f39839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient int[] f39840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient int[] f39841i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private transient int[] f39842j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private transient int[] f39843k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private transient int f39844l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private transient int[] f39845m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private transient Set f39846n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private transient Set f39847o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private transient Set f39848p;

    private dz() {
        k();
    }

    public static dz g() {
        return new dz();
    }

    private final int o(int i7) {
        return i7 & (this.f39840h.length - 1);
    }

    private final void p(int i7, int i8) {
        com.google.android.libraries.navigation.internal.ya.ar.a(i7 != -1);
        int iO = o(i8);
        int[] iArr = this.f39840h;
        int i9 = iArr[iO];
        if (i9 == i7) {
            int[] iArr2 = this.f39842j;
            iArr[iO] = iArr2[i7];
            iArr2[i7] = -1;
            return;
        }
        int i10 = this.f39842j[i9];
        while (true) {
            int i11 = i9;
            i9 = i10;
            if (i9 == -1) {
                throw new AssertionError("Expected to find entry with key ".concat(String.valueOf(this.f39833a[i7])));
            }
            if (i9 == i7) {
                int[] iArr3 = this.f39842j;
                iArr3[i11] = iArr3[i7];
                iArr3[i7] = -1;
                return;
            }
            i10 = this.f39842j[i9];
        }
    }

    private final void q(int i7, int i8) {
        com.google.android.libraries.navigation.internal.ya.ar.a(i7 != -1);
        int iO = o(i8);
        int[] iArr = this.f39841i;
        int i9 = iArr[iO];
        if (i9 == i7) {
            int[] iArr2 = this.f39843k;
            iArr[iO] = iArr2[i7];
            iArr2[i7] = -1;
            return;
        }
        int i10 = this.f39843k[i9];
        while (true) {
            int i11 = i9;
            i9 = i10;
            if (i9 == -1) {
                throw new AssertionError("Expected to find entry with value ".concat(String.valueOf(this.f39834b[i7])));
            }
            if (i9 == i7) {
                int[] iArr3 = this.f39843k;
                iArr3[i11] = iArr3[i7];
                iArr3[i7] = -1;
                return;
            }
            i10 = this.f39843k[i9];
        }
    }

    private final void r(int i7) {
        int length = this.f39842j.length;
        if (length < i7) {
            int iF = ef.f(length, i7);
            this.f39833a = Arrays.copyOf(this.f39833a, iF);
            this.f39834b = Arrays.copyOf(this.f39834b, iF);
            this.f39842j = x(this.f39842j, iF);
            this.f39843k = x(this.f39843k, iF);
            this.f39845m = x(this.f39845m, iF);
            this.f39838f = x(this.f39838f, iF);
        }
        if (this.f39840h.length < i7) {
            int iC = ed.c(i7);
            this.f39840h = w(iC);
            this.f39841i = w(iC);
            for (int i8 = 0; i8 < this.f39835c; i8++) {
                int iO = o(ed.b(this.f39833a[i8]));
                int[] iArr = this.f39842j;
                int[] iArr2 = this.f39840h;
                iArr[i8] = iArr2[iO];
                iArr2[iO] = i8;
                int iO2 = o(ed.b(this.f39834b[i8]));
                int[] iArr3 = this.f39843k;
                int[] iArr4 = this.f39841i;
                iArr3[i8] = iArr4[iO2];
                iArr4[iO2] = i8;
            }
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i7 = objectInputStream.readInt();
        k();
        mc.b(this, objectInputStream, i7);
    }

    private final void s(int i7, int i8) {
        com.google.android.libraries.navigation.internal.ya.ar.a(i7 != -1);
        int iO = o(i8);
        int[] iArr = this.f39842j;
        int[] iArr2 = this.f39840h;
        iArr[i7] = iArr2[iO];
        iArr2[iO] = i7;
    }

    private final void t(int i7, int i8) {
        com.google.android.libraries.navigation.internal.ya.ar.a(i7 != -1);
        int iO = o(i8);
        int[] iArr = this.f39843k;
        int[] iArr2 = this.f39841i;
        iArr[i7] = iArr2[iO];
        iArr2[iO] = i7;
    }

    private final void u(int i7, int i8, int i9) {
        int i10;
        int i11;
        com.google.android.libraries.navigation.internal.ya.ar.a(i7 != -1);
        p(i7, i8);
        q(i7, i9);
        v(this.f39845m[i7], this.f39838f[i7]);
        int i12 = this.f39835c - 1;
        if (i12 != i7) {
            int i13 = this.f39845m[i12];
            int i14 = this.f39838f[i12];
            v(i13, i7);
            v(i7, i14);
            Object[] objArr = this.f39833a;
            Object obj = objArr[i12];
            Object[] objArr2 = this.f39834b;
            Object obj2 = objArr2[i12];
            objArr[i7] = obj;
            objArr2[i7] = obj2;
            int iO = o(ed.b(obj));
            int[] iArr = this.f39840h;
            int i15 = iArr[iO];
            if (i15 == i12) {
                iArr[iO] = i7;
            } else {
                int i16 = this.f39842j[i15];
                while (true) {
                    i10 = i15;
                    i15 = i16;
                    if (i15 == i12) {
                        break;
                    } else {
                        i16 = this.f39842j[i15];
                    }
                }
                this.f39842j[i10] = i7;
            }
            int[] iArr2 = this.f39842j;
            iArr2[i7] = iArr2[i12];
            iArr2[i12] = -1;
            int iO2 = o(ed.b(obj2));
            int[] iArr3 = this.f39841i;
            int i17 = iArr3[iO2];
            if (i17 == i12) {
                iArr3[iO2] = i7;
            } else {
                int i18 = this.f39843k[i17];
                while (true) {
                    i11 = i17;
                    i17 = i18;
                    if (i17 == i12) {
                        break;
                    } else {
                        i18 = this.f39843k[i17];
                    }
                }
                this.f39843k[i11] = i7;
            }
            int[] iArr4 = this.f39843k;
            iArr4[i7] = iArr4[i12];
            iArr4[i12] = -1;
        }
        Object[] objArr3 = this.f39833a;
        int i19 = this.f39835c - 1;
        objArr3[i19] = null;
        this.f39834b[i19] = null;
        this.f39835c = i19;
        this.f39836d++;
    }

    private final void v(int i7, int i8) {
        if (i7 == -2) {
            this.f39837e = i8;
        } else {
            this.f39838f[i7] = i8;
        }
        if (i8 == -2) {
            this.f39844l = i7;
        } else {
            this.f39845m[i8] = i7;
        }
    }

    private static int[] w(int i7) {
        int[] iArr = new int[i7];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        mc.d(this, objectOutputStream);
    }

    private static int[] x(int[] iArr, int i7) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, i7);
        Arrays.fill(iArrCopyOf, length, i7, -1);
        return iArrCopyOf;
    }

    final int a(Object obj, int i7, int[] iArr, int[] iArr2, Object[] objArr) {
        int i8 = iArr[o(i7)];
        while (i8 != -1) {
            if (com.google.android.libraries.navigation.internal.ya.am.a(objArr[i8], obj)) {
                return i8;
            }
            i8 = iArr2[i8];
        }
        return -1;
    }

    final int b(Object obj) {
        return c(obj, ed.b(obj));
    }

    final int c(Object obj, int i7) {
        return a(obj, i7, this.f39840h, this.f39842j, this.f39833a);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Arrays.fill(this.f39833a, 0, this.f39835c, (Object) null);
        Arrays.fill(this.f39834b, 0, this.f39835c, (Object) null);
        Arrays.fill(this.f39840h, -1);
        Arrays.fill(this.f39841i, -1);
        Arrays.fill(this.f39842j, 0, this.f39835c, -1);
        Arrays.fill(this.f39843k, 0, this.f39835c, -1);
        Arrays.fill(this.f39845m, 0, this.f39835c, -1);
        Arrays.fill(this.f39838f, 0, this.f39835c, -1);
        this.f39835c = 0;
        this.f39837e = -2;
        this.f39844l = -2;
        this.f39836d++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return b(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        return e(obj) != -1;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.az
    public final az d() {
        az azVar = this.f39839g;
        if (azVar != null) {
            return azVar;
        }
        dt dtVar = new dt(this);
        this.f39839g = dtVar;
        return dtVar;
    }

    final int e(Object obj) {
        return f(obj, ed.b(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f39848p;
        if (set != null) {
            return set;
        }
        ds dsVar = new ds(this);
        this.f39848p = dsVar;
        return dsVar;
    }

    final int f(Object obj, int i7) {
        return a(obj, i7, this.f39841i, this.f39843k, this.f39834b);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        int iB = b(obj);
        if (iB == -1) {
            return null;
        }
        return this.f39834b[iB];
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Set values() {
        Set set = this.f39847o;
        if (set != null) {
            return set;
        }
        dw dwVar = new dw(this);
        this.f39847o = dwVar;
        return dwVar;
    }

    final void i(int i7, int i8) {
        u(i7, i8, ed.b(this.f39834b[i7]));
    }

    final void j(int i7, int i8) {
        u(i7, ed.b(this.f39833a[i7]), i8);
    }

    final void k() {
        bo.d(16, "expectedSize");
        int iC = ed.c(16);
        this.f39835c = 0;
        this.f39833a = new Object[16];
        this.f39834b = new Object[16];
        this.f39840h = w(iC);
        this.f39841i = w(iC);
        this.f39842j = w(16);
        this.f39843k = w(16);
        this.f39837e = -2;
        this.f39844l = -2;
        this.f39845m = w(16);
        this.f39838f = w(16);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.f39846n;
        if (set != null) {
            return set;
        }
        dv dvVar = new dv(this);
        this.f39846n = dvVar;
        return dvVar;
    }

    final Object l(Object obj, Object obj2) {
        int iB = ed.b(obj);
        int iF = f(obj, iB);
        if (iF != -1) {
            Object obj3 = this.f39833a[iF];
            if (com.google.android.libraries.navigation.internal.ya.am.a(obj3, obj2)) {
                return obj2;
            }
            m(iF, obj2);
            return obj3;
        }
        int i7 = this.f39844l;
        int iB2 = ed.b(obj2);
        com.google.android.libraries.navigation.internal.ya.ar.f(c(obj2, iB2) == -1, "Key already present: %s", obj2);
        r(this.f39835c + 1);
        Object[] objArr = this.f39833a;
        int i8 = this.f39835c;
        objArr[i8] = obj2;
        this.f39834b[i8] = obj;
        s(i8, iB2);
        t(this.f39835c, iB);
        int i9 = i7 == -2 ? this.f39837e : this.f39838f[i7];
        v(i7, this.f39835c);
        v(this.f39835c, i9);
        this.f39835c++;
        this.f39836d++;
        return null;
    }

    public final void m(int i7, Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.a(i7 != -1);
        int iC = c(obj, ed.b(obj));
        int i8 = this.f39844l;
        if (iC != -1) {
            throw new IllegalArgumentException("Key already present in map: ".concat(String.valueOf(obj)));
        }
        if (i8 == i7) {
            i8 = this.f39845m[i7];
        } else if (i8 == this.f39835c) {
            i8 = iC;
        }
        if (i7 == -2) {
            iC = this.f39838f[-2];
        } else if (this.f39835c != -2) {
            iC = -2;
        }
        v(this.f39845m[i7], this.f39838f[i7]);
        p(i7, ed.b(this.f39833a[i7]));
        this.f39833a[i7] = obj;
        s(i7, ed.b(obj));
        v(i8, i7);
        v(i7, iC);
    }

    public final void n(int i7, Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.a(i7 != -1);
        int iB = ed.b(obj);
        if (f(obj, iB) != -1) {
            throw new IllegalArgumentException("Value already present in map: ".concat(String.valueOf(obj)));
        }
        q(i7, ed.b(this.f39834b[i7]));
        this.f39834b[i7] = obj;
        t(i7, iB);
    }

    @Override // java.util.AbstractMap, java.util.Map, com.google.android.libraries.navigation.internal.yc.az
    public final Object put(Object obj, Object obj2) {
        int iB = ed.b(obj);
        int iC = c(obj, iB);
        if (iC != -1) {
            Object obj3 = this.f39834b[iC];
            if (com.google.android.libraries.navigation.internal.ya.am.a(obj3, obj2)) {
                return obj2;
            }
            n(iC, obj2);
            return obj3;
        }
        int iB2 = ed.b(obj2);
        com.google.android.libraries.navigation.internal.ya.ar.f(f(obj2, iB2) == -1, "Value already present: %s", obj2);
        r(this.f39835c + 1);
        Object[] objArr = this.f39833a;
        int i7 = this.f39835c;
        objArr[i7] = obj;
        this.f39834b[i7] = obj2;
        s(i7, iB);
        t(this.f39835c, iB2);
        v(this.f39844l, this.f39835c);
        v(this.f39835c, -2);
        this.f39835c++;
        this.f39836d++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        int iB = ed.b(obj);
        int iC = c(obj, iB);
        if (iC == -1) {
            return null;
        }
        Object obj2 = this.f39834b[iC];
        i(iC, iB);
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f39835c;
    }
}
