package com.google.android.libraries.navigation.internal.afc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.BiFunction;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class et extends l implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object[] f19813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Object[] f19814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f19815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient boolean f19816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f19817e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f19818f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient long[] f19819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f19820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient int f19821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final transient int f19822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f19823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected transient fp f19824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected transient hi f19825m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected transient gf f19826n;

    public et() {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(16, 0.75f);
        this.f19820h = iA;
        this.f19822j = iA;
        this.f19815c = iA - 1;
        this.f19821i = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i7 = iA + 1;
        this.f19813a = new Object[i7];
        this.f19814b = new Object[i7];
        this.f19819g = new long[i7];
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19823k, 0.75f);
        this.f19820h = iA;
        this.f19821i = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19815c = iA - 1;
        boolean z6 = true;
        int i8 = iA + 1;
        Object[] objArr = new Object[i8];
        this.f19813a = objArr;
        Object[] objArr2 = new Object[i8];
        this.f19814b = objArr2;
        long[] jArr = new long[i8];
        this.f19819g = jArr;
        this.f19818f = -1;
        this.f19817e = -1;
        int i9 = this.f19823k;
        int i10 = -1;
        while (true) {
            int i11 = i9 - 1;
            if (i9 == 0) {
                break;
            }
            Object object = objectInputStream.readObject();
            Object object2 = objectInputStream.readObject();
            if (object != null) {
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(object.hashCode());
                int i12 = this.f19815c;
                while (true) {
                    i7 = iE & i12;
                    if (objArr[i7] == null) {
                        break;
                    }
                    iE = i7 + 1;
                    i12 = this.f19815c;
                }
            } else {
                i7 = this.f19820h;
                this.f19816d = z6;
            }
            objArr[i7] = object;
            objArr2[i7] = object2;
            if (this.f19817e != -1) {
                long j7 = jArr[i10];
                jArr[i10] = (((((long) i7) & 4294967295L) ^ j7) & 4294967295L) ^ j7;
                long j8 = jArr[i7];
                jArr[i7] = j8 ^ ((((((long) i10) & 4294967295L) << 32) ^ j8) & (-4294967296L));
            } else {
                this.f19817e = i7;
                jArr[i7] = jArr[i7] | (-4294967296L);
            }
            i9 = i11;
            objArr = objArr;
            i10 = i7;
            z6 = true;
        }
        this.f19818f = i10;
        if (i10 != -1) {
            jArr[i10] = jArr[i10] | 4294967295L;
        }
    }

    private final int u(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.f19816d ? this.f19820h : -(this.f19820h + 1);
        }
        Object[] objArr = this.f19813a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19815c;
        Object obj3 = objArr[iE];
        if (obj3 != null) {
            if (!obj.equals(obj3)) {
                do {
                    iE = (iE + 1) & this.f19815c;
                    obj2 = objArr[iE];
                    if (obj2 == null) {
                    }
                } while (!obj.equals(obj2));
            }
            return iE;
        }
        return -(iE + 1);
    }

    private final void v(int i7, Object obj, Object obj2) {
        if (i7 == this.f19820h) {
            this.f19816d = true;
        }
        this.f19813a[i7] = obj;
        this.f19814b[i7] = obj2;
        int i8 = this.f19823k;
        if (i8 == 0) {
            this.f19818f = i7;
            this.f19817e = i7;
            this.f19819g[i7] = -1;
        } else {
            long[] jArr = this.f19819g;
            int i9 = this.f19818f;
            long j7 = jArr[i9];
            jArr[i9] = j7 ^ (((((long) i7) & 4294967295L) ^ j7) & 4294967295L);
            jArr[i7] = ((((long) i9) & 4294967295L) << 32) | 4294967295L;
            this.f19818f = i7;
        }
        this.f19823k = i8 + 1;
        if (i8 >= this.f19821i) {
            p(com.google.android.libraries.navigation.internal.aew.e.a(i8 + 2, 0.75f));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object[] objArr = this.f19813a;
        Object[] objArr2 = this.f19814b;
        el elVar = new el(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19823k; i7 != 0; i7--) {
            int iC = elVar.c();
            objectOutputStream.writeObject(objArr[iC]);
            objectOutputStream.writeObject(objArr2[iC]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k
    /* JADX INFO: renamed from: a */
    public final gf values() {
        if (this.f19826n == null) {
            this.f19826n = new ek(this);
        }
        return this.f19826n;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ hd keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, com.google.android.libraries.navigation.internal.afc.ey, java.util.Map
    public final void clear() {
        if (this.f19823k == 0) {
            return;
        }
        this.f19823k = 0;
        this.f19816d = false;
        Arrays.fill(this.f19813a, (Object) null);
        Arrays.fill(this.f19814b, (Object) null);
        this.f19818f = -1;
        this.f19817e = -1;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        Objects.requireNonNull(biFunction);
        int iU = u(obj);
        Object objApply = biFunction.apply(obj, iU >= 0 ? this.f19814b[iU] : null);
        if (objApply == null) {
            if (iU >= 0) {
                if (obj == null) {
                    k();
                } else {
                    j(iU);
                }
            }
            return null;
        }
        if (iU < 0) {
            v((-iU) - 1, obj, objApply);
            return objApply;
        }
        this.f19814b[iU] = objApply;
        return objApply;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        Object obj2;
        Objects.requireNonNull(biFunction);
        int iU = u(obj);
        if (iU < 0 || (obj2 = this.f19814b[iU]) == null) {
            return null;
        }
        Object objApply = biFunction.apply(obj, obj2);
        if (objApply != null) {
            this.f19814b[iU] = objApply;
            return objApply;
        }
        if (obj == null) {
            k();
            return null;
        }
        j(iU);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, com.google.android.libraries.navigation.internal.afc.i, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.f19816d;
        }
        Object[] objArr = this.f19813a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19815c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (!obj.equals(obj3)) {
            do {
                iE = (iE + 1) & this.f19815c;
                obj2 = objArr[iE];
                if (obj2 == null) {
                    return false;
                }
            } while (!obj.equals(obj2));
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final boolean containsValue(Object obj) {
        Object[] objArr = this.f19814b;
        Object[] objArr2 = this.f19813a;
        if (this.f19816d && Objects.equals(objArr[this.f19820h], obj)) {
            return true;
        }
        int i7 = this.f19820h;
        while (i7 != 0) {
            i7--;
            if (objArr2[i7] != null && Objects.equals(objArr[i7], obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.l
    /* JADX INFO: renamed from: f */
    public final hi keySet() {
        if (this.f19825m == null) {
            this.f19825m = new eo(this);
        }
        return this.f19825m;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        if (this.f19823k != 0) {
            return this.f19813a[this.f19817e];
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final et clone() {
        try {
            et etVar = (et) super.clone();
            etVar.f19825m = null;
            etVar.f19826n = null;
            etVar.f19824l = null;
            etVar.f19816d = this.f19816d;
            etVar.f19813a = (Object[]) this.f19813a.clone();
            etVar.f19814b = (Object[]) this.f19814b.clone();
            etVar.f19819g = (long[]) this.f19819g.clone();
            return etVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.eh, com.google.android.libraries.navigation.internal.aew.d
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            if (this.f19816d) {
                return this.f19814b[this.f19820h];
            }
            return null;
        }
        Object[] objArr = this.f19813a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19815c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return null;
        }
        if (obj.equals(obj3)) {
            return this.f19814b[iE];
        }
        do {
            iE = (iE + 1) & this.f19815c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return null;
            }
        } while (!obj.equals(obj2));
        return this.f19814b[iE];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3;
        if (obj != null) {
            Object[] objArr = this.f19813a;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19815c;
            Object obj4 = objArr[iE];
            if (obj4 != null) {
                if (obj.equals(obj4)) {
                    return this.f19814b[iE];
                }
                do {
                    iE = (iE + 1) & this.f19815c;
                    obj3 = objArr[iE];
                    if (obj3 != null) {
                    }
                } while (!obj.equals(obj3));
                return this.f19814b[iE];
            }
        } else if (this.f19816d) {
            return this.f19814b[this.f19820h];
        }
        return obj2;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.fq
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final fp i() {
        if (this.f19824l == null) {
            this.f19824l = new eq(this);
        }
        return this.f19824l;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final int hashCode() {
        Object obj;
        int i7;
        int i8 = this.f19816d ? this.f19823k - 1 : this.f19823k;
        int i9 = 0;
        int i10 = 0;
        int iHashCode = 0;
        while (true) {
            int i11 = i8 - 1;
            if (i8 == 0) {
                break;
            }
            while (true) {
                obj = this.f19813a[i9];
                i7 = i9 + 1;
                if (obj != null) {
                    break;
                }
                i9 = i7;
            }
            if (this != obj) {
                iHashCode = obj.hashCode();
            }
            Object obj2 = this.f19814b[i9];
            if (this != obj2) {
                iHashCode = (obj2 == null ? 0 : obj2.hashCode()) ^ iHashCode;
            }
            i10 += iHashCode;
            i8 = i11;
            i9 = i7;
        }
        if (!this.f19816d) {
            return i10;
        }
        Object obj3 = this.f19814b[this.f19820h];
        return i10 + (obj3 != null ? obj3.hashCode() : 0);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.l, java.util.SortedMap
    public final /* bridge */ /* synthetic */ SortedMap headMap(Object obj) {
        return q();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final boolean isEmpty() {
        return this.f19823k == 0;
    }

    public final Object j(int i7) {
        Object obj;
        Object[] objArr = this.f19814b;
        Object obj2 = objArr[i7];
        objArr[i7] = null;
        this.f19823k--;
        m(i7);
        Object[] objArr2 = this.f19813a;
        loop0: while (true) {
            int i8 = (i7 + 1) & this.f19815c;
            while (true) {
                obj = objArr2[i8];
                if (obj != null) {
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                    int i9 = this.f19815c;
                    int i10 = iE & i9;
                    if (i7 > i8) {
                        if (i7 >= i10 && i10 > i8) {
                            break;
                        }
                        i8 = (i8 + 1) & i9;
                    } else {
                        if (i7 >= i10 || i10 > i8) {
                            break;
                        }
                        i8 = (i8 + 1) & i9;
                    }
                } else {
                    break loop0;
                }
            }
            objArr2[i7] = obj;
            Object[] objArr3 = this.f19814b;
            objArr3[i7] = objArr3[i8];
            n(i8, i7);
            i7 = i8;
        }
        objArr2[i7] = null;
        this.f19814b[i7] = null;
        int i11 = this.f19820h;
        if (i11 > this.f19822j && this.f19823k < this.f19821i / 4 && i11 > 16) {
            p(i11 >> 1);
        }
        return obj2;
    }

    public final Object k() {
        this.f19816d = false;
        Object[] objArr = this.f19813a;
        int i7 = this.f19820h;
        objArr[i7] = null;
        Object[] objArr2 = this.f19814b;
        Object obj = objArr2[i7];
        objArr2[i7] = null;
        this.f19823k--;
        m(i7);
        int i8 = this.f19820h;
        if (i8 > this.f19822j && this.f19823k < this.f19821i / 4 && i8 > 16) {
            p(i8 >> 1);
        }
        return obj;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.l, com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    public final Object l(int i7, Object obj) {
        Object[] objArr = this.f19814b;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        if (this.f19823k != 0) {
            return this.f19813a[this.f19818f];
        }
        throw new NoSuchElementException();
    }

    protected final void m(int i7) {
        if (this.f19823k == 0) {
            this.f19818f = -1;
            this.f19817e = -1;
            return;
        }
        if (this.f19817e == i7) {
            long[] jArr = this.f19819g;
            int i8 = (int) jArr[i7];
            this.f19817e = i8;
            if (i8 >= 0) {
                jArr[i8] = (-4294967296L) | jArr[i8];
                return;
            }
            return;
        }
        if (this.f19818f == i7) {
            long[] jArr2 = this.f19819g;
            int i9 = (int) (jArr2[i7] >>> 32);
            this.f19818f = i9;
            if (i9 >= 0) {
                jArr2[i9] = jArr2[i9] | 4294967295L;
                return;
            }
            return;
        }
        long[] jArr3 = this.f19819g;
        long j7 = jArr3[i7];
        int i10 = (int) j7;
        int i11 = (int) (j7 >>> 32);
        long j8 = jArr3[i11];
        jArr3[i11] = (4294967295L & ((j7 & 4294967295L) ^ j8)) ^ j8;
        long j9 = jArr3[i10];
        jArr3[i10] = ((-4294967296L) & ((j7 & (-4294967296L)) ^ j9)) ^ j9;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        Object obj3;
        Objects.requireNonNull(biFunction);
        Objects.requireNonNull(obj2);
        int iU = u(obj);
        if (iU < 0 || (obj3 = this.f19814b[iU]) == null) {
            if (iU < 0) {
                v((-iU) - 1, obj, obj2);
            } else {
                this.f19814b[iU] = obj2;
            }
            return obj2;
        }
        Object objApply = biFunction.apply(obj3, obj2);
        if (objApply != null) {
            this.f19814b[iU] = objApply;
            return objApply;
        }
        if (obj == null) {
            k();
            return null;
        }
        j(iU);
        return null;
    }

    protected final void n(int i7, int i8) {
        if (this.f19823k == 1) {
            this.f19818f = i8;
            this.f19817e = i8;
            this.f19819g[i8] = -1;
            return;
        }
        long j7 = i8;
        if (this.f19817e == i7) {
            this.f19817e = i8;
            long[] jArr = this.f19819g;
            int i9 = (int) jArr[i7];
            long j8 = jArr[i9];
            jArr[i9] = ((((j7 & 4294967295L) << 32) ^ j8) & (-4294967296L)) ^ j8;
            jArr[i8] = jArr[i7];
            return;
        }
        if (this.f19818f == i7) {
            this.f19818f = i8;
            long[] jArr2 = this.f19819g;
            int i10 = (int) (jArr2[i7] >>> 32);
            long j9 = jArr2[i10];
            jArr2[i10] = (((j7 & 4294967295L) ^ j9) & 4294967295L) ^ j9;
            jArr2[i8] = jArr2[i7];
            return;
        }
        long[] jArr3 = this.f19819g;
        long j10 = jArr3[i7];
        int i11 = (int) j10;
        int i12 = (int) (j10 >>> 32);
        long j11 = jArr3[i12];
        long j12 = j7 & 4294967295L;
        long j13 = j12 << 32;
        jArr3[i12] = ((j12 ^ j11) & 4294967295L) ^ j11;
        long j14 = jArr3[i11];
        jArr3[i11] = j14 ^ ((-4294967296L) & (j14 ^ j13));
        jArr3[i8] = j10;
    }

    public final void o(int i7) {
        int i8;
        if (this.f19823k == 1 || (i8 = this.f19818f) == i7) {
            return;
        }
        if (this.f19817e == i7) {
            long[] jArr = this.f19819g;
            int i9 = (int) jArr[i7];
            this.f19817e = i9;
            jArr[i9] = (-4294967296L) | jArr[i9];
        } else {
            long[] jArr2 = this.f19819g;
            long j7 = jArr2[i7];
            int i10 = (int) j7;
            int i11 = (int) (j7 >>> 32);
            long j8 = jArr2[i11];
            jArr2[i11] = j8 ^ ((j8 ^ (j7 & 4294967295L)) & 4294967295L);
            long j9 = jArr2[i10];
            jArr2[i10] = ((-4294967296L) & ((j7 & (-4294967296L)) ^ j9)) ^ j9;
        }
        long[] jArr3 = this.f19819g;
        long j10 = jArr3[i8];
        jArr3[i8] = j10 ^ (((((long) i7) & 4294967295L) ^ j10) & 4294967295L);
        jArr3[i7] = ((((long) i8) & 4294967295L) << 32) | 4294967295L;
        this.f19818f = i7;
    }

    public final void p(int i7) {
        int i8;
        int i9;
        int i10 = i7 + 1;
        Object[] objArr = this.f19813a;
        Object[] objArr2 = this.f19814b;
        Object[] objArr3 = new Object[i10];
        Object[] objArr4 = new Object[i10];
        int i11 = this.f19817e;
        long[] jArr = this.f19819g;
        long[] jArr2 = new long[i10];
        this.f19817e = -1;
        int i12 = this.f19823k;
        int i13 = -1;
        int i14 = -1;
        while (true) {
            i8 = i7 - 1;
            int i15 = i12 - 1;
            if (i12 == 0) {
                break;
            }
            Object obj = objArr[i11];
            if (obj != null) {
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                while (true) {
                    i9 = iE & i8;
                    if (objArr3[i9] == null) {
                        break;
                    } else {
                        iE = i9 + 1;
                    }
                }
            } else {
                i9 = i7;
            }
            objArr3[i9] = objArr[i11];
            objArr4[i9] = objArr2[i11];
            if (i14 != -1) {
                long j7 = jArr2[i13];
                jArr2[i13] = (((((long) i9) & 4294967295L) ^ j7) & 4294967295L) ^ j7;
                long j8 = jArr2[i9];
                jArr2[i9] = j8 ^ ((((((long) i13) & 4294967295L) << 32) ^ j8) & (-4294967296L));
            } else {
                this.f19817e = i9;
                jArr2[i9] = -1;
            }
            i14 = i11;
            i13 = i9;
            i12 = i15;
            objArr2 = objArr2;
            i11 = (int) jArr[i11];
            objArr = objArr;
        }
        this.f19819g = jArr2;
        this.f19818f = i13;
        if (i13 != -1) {
            jArr2[i13] = jArr2[i13] | 4294967295L;
        }
        this.f19820h = i7;
        this.f19815c = i8;
        this.f19821i = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
        this.f19813a = objArr3;
        this.f19814b = objArr4;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, com.google.android.libraries.navigation.internal.afc.ey, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int iU = u(obj);
        if (iU < 0) {
            v((-iU) - 1, obj, obj2);
            return null;
        }
        Object[] objArr = this.f19814b;
        Object obj3 = objArr[iU];
        objArr[iU] = obj2;
        return obj3;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19823k + map.size()) / 0.75f))));
        if (iMin > this.f19820h) {
            p(iMin);
        }
        super.putAll(map);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        int iU = u(obj);
        if (iU >= 0) {
            return this.f19814b[iU];
        }
        v((-iU) - 1, obj, obj2);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.fq
    public final fq q() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.fq
    public final fq r() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, com.google.android.libraries.navigation.internal.afc.ey, java.util.Map
    public final Object remove(Object obj) {
        Object obj2;
        if (obj == null) {
            if (this.f19816d) {
                return k();
            }
            return null;
        }
        Object[] objArr = this.f19813a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19815c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return null;
        }
        if (obj.equals(obj3)) {
            return j(iE);
        }
        do {
            iE = (iE + 1) & this.f19815c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return null;
            }
        } while (!obj.equals(obj2));
        return j(iE);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final Object replace(Object obj, Object obj2) {
        int iU = u(obj);
        if (iU < 0) {
            return null;
        }
        Object[] objArr = this.f19814b;
        Object obj3 = objArr[iU];
        objArr[iU] = obj2;
        return obj3;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.fq
    public final fq s() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.i, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19823k;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.l, java.util.SortedMap
    public final /* bridge */ /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        return r();
    }

    public final void t(int i7) {
        int iF = com.google.android.libraries.navigation.internal.aew.e.f((int) Math.ceil(i7 / 0.75f));
        if (iF >= this.f19820h || this.f19823k > com.google.android.libraries.navigation.internal.aew.e.d(iF, 0.75f)) {
            return;
        }
        try {
            p(iF);
        } catch (OutOfMemoryError unused) {
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.l, java.util.SortedMap
    public final /* bridge */ /* synthetic */ SortedMap tailMap(Object obj) {
        return s();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.l, com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iU = u(obj);
        if (iU < 0 || !Objects.equals(obj2, this.f19814b[iU])) {
            return false;
        }
        this.f19814b[iU] = obj3;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        if (obj == null) {
            if (!this.f19816d || !Objects.equals(obj2, this.f19814b[this.f19820h])) {
                return false;
            }
            k();
            return true;
        }
        Object[] objArr = this.f19813a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19815c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (obj.equals(obj3) && Objects.equals(obj2, this.f19814b[iE])) {
            j(iE);
            return true;
        }
        while (true) {
            iE = (iE + 1) & this.f19815c;
            Object obj4 = objArr[iE];
            if (obj4 == null) {
                return false;
            }
            if (obj.equals(obj4) && Objects.equals(obj2, this.f19814b[iE])) {
                j(iE);
                return true;
            }
        }
    }
}
