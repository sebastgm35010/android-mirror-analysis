package com.google.android.libraries.navigation.internal.afb;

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
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class du extends k implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient long[] f19435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Object[] f19436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f19437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient boolean f19438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f19439e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f19440f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient long[] f19441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f19442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient int f19443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final transient int f19444j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f19445k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected transient er f19446l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected transient hi f19447m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected transient com.google.android.libraries.navigation.internal.afc.gf f19448n;

    public du() {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(16, 0.75f);
        this.f19442h = iA;
        this.f19444j = iA;
        this.f19437c = iA - 1;
        this.f19443i = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i7 = iA + 1;
        this.f19435a = new long[i7];
        this.f19436b = new Object[i7];
        this.f19441g = new long[i7];
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19445k, 0.75f);
        this.f19442h = iA;
        this.f19443i = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19437c = iA - 1;
        int i8 = iA + 1;
        long[] jArr = new long[i8];
        this.f19435a = jArr;
        Object[] objArr = new Object[i8];
        this.f19436b = objArr;
        long[] jArr2 = new long[i8];
        this.f19441g = jArr2;
        this.f19440f = -1;
        this.f19439e = -1;
        int i9 = this.f19445k;
        int i10 = -1;
        while (true) {
            int i11 = i9 - 1;
            if (i9 == 0) {
                break;
            }
            long j7 = objectInputStream.readLong();
            Object object = objectInputStream.readObject();
            if (j7 == 0) {
                i7 = this.f19442h;
                this.f19438d = true;
            } else {
                int iG = ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7)) & this.f19437c;
                while (jArr[iG] != 0) {
                    iG = (iG + 1) & this.f19437c;
                }
                i7 = iG;
            }
            jArr[i7] = j7;
            objArr[i7] = object;
            if (this.f19439e != -1) {
                long j8 = jArr2[i10];
                jArr2[i10] = j8 ^ (((((long) i7) & 4294967295L) ^ j8) & 4294967295L);
                long j9 = jArr2[i7];
                jArr2[i7] = ((((((long) i10) & 4294967295L) << 32) ^ j9) & (-4294967296L)) ^ j9;
            } else {
                this.f19439e = i7;
                jArr2[i7] = jArr2[i7] | (-4294967296L);
            }
            i9 = i11;
            i10 = i7;
        }
        this.f19440f = i10;
        if (i10 != -1) {
            jArr2[i10] = jArr2[i10] | 4294967295L;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        long[] jArr = this.f19435a;
        Object[] objArr = this.f19436b;
        dm dmVar = new dm(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19445k; i7 != 0; i7--) {
            int iG = dmVar.g();
            objectOutputStream.writeLong(jArr[iG]);
            objectOutputStream.writeObject(objArr[iG]);
        }
    }

    public final void A(int i7) {
        int i8;
        int i9;
        int i10 = i7 + 1;
        long[] jArr = this.f19435a;
        Object[] objArr = this.f19436b;
        long[] jArr2 = new long[i10];
        Object[] objArr2 = new Object[i10];
        int i11 = this.f19439e;
        long[] jArr3 = this.f19441g;
        long[] jArr4 = new long[i10];
        this.f19439e = -1;
        int i12 = this.f19445k;
        int i13 = -1;
        int i14 = -1;
        while (true) {
            i8 = i7 - 1;
            int i15 = i12 - 1;
            if (i12 == 0) {
                break;
            }
            long j7 = jArr[i11];
            if (j7 != 0) {
                int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(j7);
                while (true) {
                    i9 = iG & i8;
                    if (jArr2[i9] == 0) {
                        break;
                    } else {
                        iG = i9 + 1;
                    }
                }
            } else {
                i9 = i7;
            }
            jArr2[i9] = jArr[i11];
            objArr2[i9] = objArr[i11];
            if (i14 != -1) {
                long j8 = jArr4[i13];
                jArr4[i13] = (((((long) i9) & 4294967295L) ^ j8) & 4294967295L) ^ j8;
                long j9 = jArr4[i9];
                jArr4[i9] = j9 ^ ((((((long) i13) & 4294967295L) << 32) ^ j9) & (-4294967296L));
            } else {
                this.f19439e = i9;
                jArr4[i9] = -1;
            }
            i14 = i11;
            i13 = i9;
            objArr = objArr;
            i11 = (int) jArr3[i11];
            jArr = jArr;
            i12 = i15;
        }
        this.f19441g = jArr4;
        this.f19440f = i13;
        if (i13 != -1) {
            jArr4[i13] = jArr4[i13] | 4294967295L;
        }
        this.f19442h = i7;
        this.f19437c = i8;
        this.f19443i = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
        this.f19435a = jArr2;
        this.f19436b = objArr2;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.es
    public final es B() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.es
    public final es C() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.es
    public final es D() {
        throw new UnsupportedOperationException();
    }

    public final void E(int i7) {
        int iF = com.google.android.libraries.navigation.internal.aew.e.f((int) Math.ceil(i7 / 0.75f));
        if (iF >= this.f19442h || this.f19445k > com.google.android.libraries.navigation.internal.aew.e.d(iF, 0.75f)) {
            return;
        }
        try {
            A(iF);
        } catch (OutOfMemoryError unused) {
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.afb.di
    public final Object a(long j7, Object obj) {
        int i7;
        if (j7 == 0) {
            i7 = this.f19438d ? this.f19442h : -(this.f19442h + 1);
        } else {
            long[] jArr = this.f19435a;
            int iG = this.f19437c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
            long j8 = jArr[iG];
            if (j8 != 0) {
                if (j7 != j8) {
                    while (true) {
                        iG = (iG + 1) & this.f19437c;
                        long j9 = jArr[iG];
                        if (j9 == 0) {
                            i7 = -(iG + 1);
                        } else if (j7 == j9) {
                        }
                    }
                }
                i7 = iG;
            } else {
                i7 = -(iG + 1);
            }
        }
        if (i7 >= 0) {
            Object[] objArr = this.f19436b;
            Object obj2 = objArr[i7];
            objArr[i7] = obj;
            return obj2;
        }
        int i8 = (-i7) - 1;
        if (i8 == this.f19442h) {
            this.f19438d = true;
        }
        this.f19435a[i8] = j7;
        this.f19436b[i8] = obj;
        int i9 = this.f19445k;
        if (i9 == 0) {
            this.f19440f = i8;
            this.f19439e = i8;
            this.f19441g[i8] = -1;
        } else {
            long[] jArr2 = this.f19441g;
            int i10 = this.f19440f;
            long j10 = jArr2[i10];
            jArr2[i10] = j10 ^ (((((long) i8) & 4294967295L) ^ j10) & 4294967295L);
            jArr2[i8] = ((((long) i10) & 4294967295L) << 32) | 4294967295L;
            this.f19440f = i8;
        }
        this.f19445k = i9 + 1;
        if (i9 < this.f19443i) {
            return null;
        }
        A(com.google.android.libraries.navigation.internal.aew.e.a(i9 + 2, 0.75f));
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.di
    public final Object aN(long j7) {
        long j8;
        if (j7 == 0) {
            if (this.f19438d) {
                return this.f19436b[this.f19442h];
            }
            return null;
        }
        long[] jArr = this.f19435a;
        int iG = this.f19437c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr[iG];
        if (j9 == 0) {
            return null;
        }
        if (j7 == j9) {
            return this.f19436b[iG];
        }
        do {
            iG = (iG + 1) & this.f19437c;
            j8 = jArr[iG];
            if (j8 == 0) {
                return null;
            }
        } while (j7 != j8);
        return this.f19436b[iG];
    }

    @Override // com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.afb.di
    public final Object b(long j7) {
        long j8;
        if (j7 == 0) {
            if (this.f19438d) {
                return v();
            }
            return null;
        }
        long[] jArr = this.f19435a;
        int iG = this.f19437c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr[iG];
        if (j9 == 0) {
            return null;
        }
        if (j7 == j9) {
            return u(iG);
        }
        do {
            iG = (iG + 1) & this.f19437c;
            j8 = jArr[iG];
            if (j8 == 0) {
                return null;
            }
        } while (j7 != j8);
        return u(iG);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.afb.di
    public final boolean c(long j7) {
        long j8;
        if (j7 == 0) {
            return this.f19438d;
        }
        long[] jArr = this.f19435a;
        int iG = this.f19437c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr[iG];
        if (j9 == 0) {
            return false;
        }
        if (j7 != j9) {
            do {
                iG = (iG + 1) & this.f19437c;
                j8 = jArr[iG];
                if (j8 == 0) {
                    return false;
                }
            } while (j7 != j8);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, com.google.android.libraries.navigation.internal.afb.ea, java.util.Map
    public final void clear() {
        if (this.f19445k == 0) {
            return;
        }
        this.f19445k = 0;
        this.f19438d = false;
        Arrays.fill(this.f19435a, 0L);
        Arrays.fill(this.f19436b, (Object) null);
        this.f19440f = -1;
        this.f19439e = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.k, java.util.SortedMap
    public final /* bridge */ /* synthetic */ Comparator comparator() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final boolean containsValue(Object obj) {
        Object[] objArr = this.f19436b;
        long[] jArr = this.f19435a;
        if (this.f19438d && Objects.equals(objArr[this.f19442h], obj)) {
            return true;
        }
        int i7 = this.f19442h;
        while (i7 != 0) {
            i7--;
            if (jArr[i7] != 0 && Objects.equals(objArr[i7], obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.k, com.google.android.libraries.navigation.internal.afb.j, com.google.android.libraries.navigation.internal.afb.ea
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ he keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.k, com.google.android.libraries.navigation.internal.afb.j, com.google.android.libraries.navigation.internal.afb.ea
    /* JADX INFO: renamed from: e */
    public final com.google.android.libraries.navigation.internal.afc.gf values() {
        if (this.f19448n == null) {
            this.f19448n = new dl(this);
        }
        return this.f19448n;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final int hashCode() {
        long j7;
        int i7;
        int i8 = this.f19438d ? this.f19445k - 1 : this.f19445k;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int i11 = i8 - 1;
            if (i8 == 0) {
                break;
            }
            while (true) {
                j7 = this.f19435a[i9];
                i7 = i9 + 1;
                if (j7 != 0) {
                    break;
                }
                i9 = i7;
            }
            Object obj = this.f19436b[i9];
            int iC = com.google.android.libraries.navigation.internal.aew.e.c(j7);
            if (this != obj) {
                iC ^= obj == null ? 0 : obj.hashCode();
            }
            i10 += iC;
            i8 = i11;
            i9 = i7;
        }
        if (!this.f19438d) {
            return i10;
        }
        Object obj2 = this.f19436b[this.f19442h];
        return i10 + (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final boolean isEmpty() {
        return this.f19445k == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.k
    /* JADX INFO: renamed from: k */
    public final hi keySet() {
        if (this.f19447m == null) {
            this.f19447m = new dp(this);
        }
        return this.f19447m;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.k, com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.es
    public final long p() {
        if (this.f19445k != 0) {
            return this.f19435a[this.f19439e];
        }
        throw new NoSuchElementException();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19445k + map.size()) / 0.75f))));
        if (iMin > this.f19442h) {
            A(iMin);
        }
        super.putAll(map);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.es
    public final long q() {
        if (this.f19445k != 0) {
            return this.f19435a[this.f19440f];
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final du clone() {
        try {
            du duVar = (du) super.clone();
            duVar.f19447m = null;
            duVar.f19448n = null;
            duVar.f19446l = null;
            duVar.f19438d = this.f19438d;
            duVar.f19435a = (long[]) this.f19435a.clone();
            duVar.f19436b = (Object[]) this.f19436b.clone();
            duVar.f19441g = (long[]) this.f19441g.clone();
            return duVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.es
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final er t() {
        if (this.f19446l == null) {
            this.f19446l = new dr(this);
        }
        return this.f19446l;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19445k;
    }

    public final Object u(int i7) {
        long j7;
        Object[] objArr = this.f19436b;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f19445k--;
        x(i7);
        long[] jArr = this.f19435a;
        loop0: while (true) {
            int i8 = (i7 + 1) & this.f19437c;
            while (true) {
                j7 = jArr[i8];
                if (j7 != 0) {
                    int i9 = this.f19437c;
                    int iG = ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7)) & i9;
                    if (i7 > i8) {
                        if (i7 >= iG && iG > i8) {
                            break;
                        }
                        i8 = (i8 + 1) & i9;
                    } else {
                        if (i7 >= iG || iG > i8) {
                            break;
                        }
                        i8 = (i8 + 1) & i9;
                    }
                } else {
                    break loop0;
                }
            }
            jArr[i7] = j7;
            Object[] objArr2 = this.f19436b;
            objArr2[i7] = objArr2[i8];
            y(i8, i7);
            i7 = i8;
        }
        jArr[i7] = 0;
        this.f19436b[i7] = null;
        int i10 = this.f19442h;
        if (i10 > this.f19444j && this.f19445k < this.f19443i / 4 && i10 > 16) {
            A(i10 >> 1);
        }
        return obj;
    }

    public final Object v() {
        this.f19438d = false;
        Object[] objArr = this.f19436b;
        int i7 = this.f19442h;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f19445k--;
        x(i7);
        int i8 = this.f19442h;
        if (i8 > this.f19444j && this.f19445k < this.f19443i / 4 && i8 > 16) {
            A(i8 >> 1);
        }
        return obj;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.k, com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    public final Object w(int i7, Object obj) {
        Object[] objArr = this.f19436b;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    protected final void x(int i7) {
        if (this.f19445k == 0) {
            this.f19440f = -1;
            this.f19439e = -1;
            return;
        }
        if (this.f19439e == i7) {
            long[] jArr = this.f19441g;
            int i8 = (int) jArr[i7];
            this.f19439e = i8;
            if (i8 >= 0) {
                jArr[i8] = (-4294967296L) | jArr[i8];
                return;
            }
            return;
        }
        if (this.f19440f == i7) {
            long[] jArr2 = this.f19441g;
            int i9 = (int) (jArr2[i7] >>> 32);
            this.f19440f = i9;
            if (i9 >= 0) {
                jArr2[i9] = jArr2[i9] | 4294967295L;
                return;
            }
            return;
        }
        long[] jArr3 = this.f19441g;
        long j7 = jArr3[i7];
        int i10 = (int) j7;
        int i11 = (int) (j7 >>> 32);
        long j8 = jArr3[i11];
        jArr3[i11] = (4294967295L & ((j7 & 4294967295L) ^ j8)) ^ j8;
        long j9 = jArr3[i10];
        jArr3[i10] = ((-4294967296L) & ((j7 & (-4294967296L)) ^ j9)) ^ j9;
    }

    protected final void y(int i7, int i8) {
        if (this.f19445k == 1) {
            this.f19440f = i8;
            this.f19439e = i8;
            this.f19441g[i8] = -1;
            return;
        }
        long j7 = i8;
        if (this.f19439e == i7) {
            this.f19439e = i8;
            long[] jArr = this.f19441g;
            int i9 = (int) jArr[i7];
            long j8 = jArr[i9];
            jArr[i9] = ((((j7 & 4294967295L) << 32) ^ j8) & (-4294967296L)) ^ j8;
            jArr[i8] = jArr[i7];
            return;
        }
        if (this.f19440f == i7) {
            this.f19440f = i8;
            long[] jArr2 = this.f19441g;
            int i10 = (int) (jArr2[i7] >>> 32);
            long j9 = jArr2[i10];
            jArr2[i10] = (((j7 & 4294967295L) ^ j9) & 4294967295L) ^ j9;
            jArr2[i8] = jArr2[i7];
            return;
        }
        long[] jArr3 = this.f19441g;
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

    public final void z(int i7) {
        int i8;
        if (this.f19445k == 1 || (i8 = this.f19440f) == i7) {
            return;
        }
        if (this.f19439e == i7) {
            long[] jArr = this.f19441g;
            int i9 = (int) jArr[i7];
            this.f19439e = i9;
            jArr[i9] = (-4294967296L) | jArr[i9];
        } else {
            long[] jArr2 = this.f19441g;
            long j7 = jArr2[i7];
            int i10 = (int) j7;
            int i11 = (int) (j7 >>> 32);
            long j8 = jArr2[i11];
            jArr2[i11] = j8 ^ ((j8 ^ (j7 & 4294967295L)) & 4294967295L);
            long j9 = jArr2[i10];
            jArr2[i10] = ((-4294967296L) & ((j7 & (-4294967296L)) ^ j9)) ^ j9;
        }
        long[] jArr3 = this.f19441g;
        long j10 = jArr3[i8];
        jArr3[i8] = j10 ^ (((((long) i7) & 4294967295L) ^ j10) & 4294967295L);
        jArr3[i7] = ((((long) i8) & 4294967295L) << 32) | 4294967295L;
        this.f19440f = i7;
    }
}
