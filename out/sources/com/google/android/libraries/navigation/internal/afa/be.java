package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gf;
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
public final class be extends e implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient int[] f19075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient Object[] f19076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient int f19077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient boolean f19078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19079e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient int f19080f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected transient long[] f19081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected transient int f19082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected transient int f19083i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final transient int f19084j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f19085k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected transient ca f19086l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected transient fd f19087m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected transient gf f19088n;

    public be() {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(16, 0.75f);
        this.f19082h = iA;
        this.f19084j = iA;
        this.f19077c = iA - 1;
        this.f19083i = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i7 = iA + 1;
        this.f19075a = new int[i7];
        this.f19076b = new Object[i7];
        this.f19081g = new long[i7];
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19085k, 0.75f);
        this.f19082h = iA;
        this.f19083i = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19077c = iA - 1;
        boolean z6 = true;
        int i8 = iA + 1;
        int[] iArr = new int[i8];
        this.f19075a = iArr;
        Object[] objArr = new Object[i8];
        this.f19076b = objArr;
        long[] jArr = new long[i8];
        this.f19081g = jArr;
        this.f19080f = -1;
        this.f19079e = -1;
        int i9 = this.f19085k;
        int i10 = -1;
        while (true) {
            int i11 = i9 - 1;
            if (i9 == 0) {
                break;
            }
            int i12 = objectInputStream.readInt();
            Object object = objectInputStream.readObject();
            if (i12 != 0) {
                int i13 = this.f19077c;
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(i12);
                while (true) {
                    i7 = i13 & iE;
                    if (iArr[i7] == 0) {
                        break;
                    }
                    i13 = i7 + 1;
                    iE = this.f19077c;
                }
            } else {
                i7 = this.f19082h;
                this.f19078d = z6;
            }
            iArr[i7] = i12;
            objArr[i7] = object;
            if (this.f19079e != -1) {
                long j7 = jArr[i10];
                jArr[i10] = (((((long) i7) & 4294967295L) ^ j7) & 4294967295L) ^ j7;
                long j8 = jArr[i7];
                jArr[i7] = j8 ^ ((((((long) i10) & 4294967295L) << 32) ^ j8) & (-4294967296L));
            } else {
                this.f19079e = i7;
                jArr[i7] = jArr[i7] | (-4294967296L);
            }
            i9 = i11;
            iArr = iArr;
            i10 = i7;
            z6 = true;
        }
        this.f19080f = i10;
        if (i10 != -1) {
            jArr[i10] = jArr[i10] | 4294967295L;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        int[] iArr = this.f19075a;
        Object[] objArr = this.f19076b;
        aw awVar = new aw(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19085k; i7 != 0; i7--) {
            int iG = awVar.g();
            objectOutputStream.writeInt(iArr[iG]);
            objectOutputStream.writeObject(objArr[iG]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.cb
    public final cb A() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.cb
    public final cb B() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.cb
    public final cb C() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.c, com.google.android.libraries.navigation.internal.afa.as
    public final Object a(int i7, Object obj) {
        int i8;
        if (i7 == 0) {
            i8 = this.f19078d ? this.f19082h : -(this.f19082h + 1);
        } else {
            int[] iArr = this.f19075a;
            int iE = this.f19077c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
            int i9 = iArr[iE];
            if (i9 != 0) {
                if (i7 != i9) {
                    while (true) {
                        iE = (iE + 1) & this.f19077c;
                        int i10 = iArr[iE];
                        if (i10 == 0) {
                            i8 = -(iE + 1);
                        } else if (i7 == i10) {
                        }
                    }
                }
                i8 = iE;
            } else {
                i8 = -(iE + 1);
            }
        }
        if (i8 >= 0) {
            Object[] objArr = this.f19076b;
            Object obj2 = objArr[i8];
            objArr[i8] = obj;
            return obj2;
        }
        int i11 = (-i8) - 1;
        if (i11 == this.f19082h) {
            this.f19078d = true;
        }
        this.f19075a[i11] = i7;
        this.f19076b[i11] = obj;
        int i12 = this.f19085k;
        if (i12 == 0) {
            this.f19080f = i11;
            this.f19079e = i11;
            this.f19081g[i11] = -1;
        } else {
            long[] jArr = this.f19081g;
            int i13 = this.f19080f;
            long j7 = jArr[i13];
            jArr[i13] = j7 ^ (((((long) i11) & 4294967295L) ^ j7) & 4294967295L);
            jArr[i11] = ((((long) i13) & 4294967295L) << 32) | 4294967295L;
            this.f19080f = i11;
        }
        this.f19085k = i12 + 1;
        if (i12 < this.f19083i) {
            return null;
        }
        z(com.google.android.libraries.navigation.internal.aew.e.a(i12 + 2, 0.75f));
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.c, com.google.android.libraries.navigation.internal.afa.as
    public final Object b(int i7) {
        int i8;
        if (i7 == 0) {
            if (this.f19078d) {
                return w();
            }
            return null;
        }
        int[] iArr = this.f19075a;
        int iE = this.f19077c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i9 = iArr[iE];
        if (i9 == 0) {
            return null;
        }
        if (i7 == i9) {
            return v(iE);
        }
        do {
            iE = (iE + 1) & this.f19077c;
            i8 = iArr[iE];
            if (i8 == 0) {
                return null;
            }
        } while (i7 != i8);
        return v(iE);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d, com.google.android.libraries.navigation.internal.afa.c, com.google.android.libraries.navigation.internal.afa.as
    public final boolean c(int i7) {
        int i8;
        if (i7 == 0) {
            return this.f19078d;
        }
        int[] iArr = this.f19075a;
        int iE = this.f19077c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i9 = iArr[iE];
        if (i9 == 0) {
            return false;
        }
        if (i7 != i9) {
            do {
                iE = (iE + 1) & this.f19077c;
                i8 = iArr[iE];
                if (i8 == 0) {
                    return false;
                }
            } while (i7 != i8);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d, com.google.android.libraries.navigation.internal.afa.bj, java.util.Map
    public final void clear() {
        if (this.f19085k == 0) {
            return;
        }
        this.f19085k = 0;
        this.f19078d = false;
        Arrays.fill(this.f19075a, 0);
        Arrays.fill(this.f19076b, (Object) null);
        this.f19080f = -1;
        this.f19079e = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.e, java.util.SortedMap
    public final /* bridge */ /* synthetic */ Comparator comparator() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d, java.util.Map
    public final boolean containsValue(Object obj) {
        Object[] objArr = this.f19076b;
        int[] iArr = this.f19075a;
        if (this.f19078d && Objects.equals(objArr[this.f19082h], obj)) {
            return true;
        }
        int i7 = this.f19082h;
        while (i7 != 0) {
            i7--;
            if (iArr[i7] != 0 && Objects.equals(objArr[i7], obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ ey keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.e, com.google.android.libraries.navigation.internal.afa.d, com.google.android.libraries.navigation.internal.afa.bj
    /* JADX INFO: renamed from: e */
    public final gf values() {
        if (this.f19088n == null) {
            this.f19088n = new av(this);
        }
        return this.f19088n;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d, java.util.Map
    public final int hashCode() {
        int iHashCode;
        int i7;
        int i8 = this.f19078d ? this.f19085k - 1 : this.f19085k;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int i11 = i8 - 1;
            if (i8 == 0) {
                break;
            }
            while (true) {
                iHashCode = this.f19075a[i9];
                i7 = i9 + 1;
                if (iHashCode != 0) {
                    break;
                }
                i9 = i7;
            }
            Object obj = this.f19076b[i9];
            if (this != obj) {
                iHashCode ^= obj == null ? 0 : obj.hashCode();
            }
            i10 += iHashCode;
            i8 = i11;
            i9 = i7;
        }
        if (!this.f19078d) {
            return i10;
        }
        Object obj2 = this.f19076b[this.f19082h];
        return i10 + (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d, java.util.Map
    public final boolean isEmpty() {
        return this.f19085k == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.e
    /* JADX INFO: renamed from: k */
    public final fd keySet() {
        if (this.f19087m == null) {
            this.f19087m = new az(this);
        }
        return this.f19087m;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.e, com.google.android.libraries.navigation.internal.afa.d, java.util.Map, java.util.SortedMap
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.as
    public final Object p(int i7) {
        int i8;
        if (i7 == 0) {
            if (this.f19078d) {
                return this.f19076b[this.f19082h];
            }
            return null;
        }
        int[] iArr = this.f19075a;
        int iE = this.f19077c & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i9 = iArr[iE];
        if (i9 == 0) {
            return null;
        }
        if (i7 == i9) {
            return this.f19076b[iE];
        }
        do {
            iE = (iE + 1) & this.f19077c;
            i8 = iArr[iE];
            if (i8 == 0) {
                return null;
            }
        } while (i7 != i8);
        return this.f19076b[iE];
    }

    @Override // com.google.android.libraries.navigation.internal.afa.d, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19085k + map.size()) / 0.75f))));
        if (iMin > this.f19082h) {
            z(iMin);
        }
        super.putAll(map);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.cb
    public final int q() {
        if (this.f19085k != 0) {
            return this.f19075a[this.f19079e];
        }
        throw new NoSuchElementException();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.cb
    public final int r() {
        if (this.f19085k != 0) {
            return this.f19075a[this.f19080f];
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final be clone() {
        try {
            be beVar = (be) super.clone();
            beVar.f19087m = null;
            beVar.f19088n = null;
            beVar.f19086l = null;
            beVar.f19078d = this.f19078d;
            beVar.f19075a = (int[]) this.f19075a.clone();
            beVar.f19076b = (Object[]) this.f19076b.clone();
            beVar.f19081g = (long[]) this.f19081g.clone();
            return beVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.c, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19085k;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.cb
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final ca u() {
        if (this.f19086l == null) {
            this.f19086l = new bb(this);
        }
        return this.f19086l;
    }

    public final Object v(int i7) {
        int i8;
        Object[] objArr = this.f19076b;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f19085k--;
        x(i7);
        int[] iArr = this.f19075a;
        loop0: while (true) {
            int i9 = (i7 + 1) & this.f19077c;
            while (true) {
                i8 = iArr[i9];
                if (i8 != 0) {
                    int i10 = this.f19077c;
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(i8) & i10;
                    if (i7 > i9) {
                        if (i7 >= iE && iE > i9) {
                            break;
                        }
                        i9 = (i9 + 1) & i10;
                    } else {
                        if (i7 >= iE || iE > i9) {
                            break;
                        }
                        i9 = (i9 + 1) & i10;
                    }
                } else {
                    break loop0;
                }
            }
            iArr[i7] = i8;
            Object[] objArr2 = this.f19076b;
            objArr2[i7] = objArr2[i9];
            y(i9, i7);
            i7 = i9;
        }
        iArr[i7] = 0;
        this.f19076b[i7] = null;
        int i11 = this.f19082h;
        if (i11 > this.f19084j && this.f19085k < this.f19083i / 4 && i11 > 16) {
            z(i11 >> 1);
        }
        return obj;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.e, com.google.android.libraries.navigation.internal.afa.d, java.util.Map, java.util.SortedMap
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    public final Object w() {
        this.f19078d = false;
        Object[] objArr = this.f19076b;
        int i7 = this.f19082h;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f19085k--;
        x(i7);
        int i8 = this.f19082h;
        if (i8 > this.f19084j && this.f19085k < this.f19083i / 4 && i8 > 16) {
            z(i8 >> 1);
        }
        return obj;
    }

    protected final void x(int i7) {
        if (this.f19085k == 0) {
            this.f19080f = -1;
            this.f19079e = -1;
            return;
        }
        if (this.f19079e == i7) {
            long[] jArr = this.f19081g;
            int i8 = (int) jArr[i7];
            this.f19079e = i8;
            if (i8 >= 0) {
                jArr[i8] = (-4294967296L) | jArr[i8];
                return;
            }
            return;
        }
        if (this.f19080f == i7) {
            long[] jArr2 = this.f19081g;
            int i9 = (int) (jArr2[i7] >>> 32);
            this.f19080f = i9;
            if (i9 >= 0) {
                jArr2[i9] = jArr2[i9] | 4294967295L;
                return;
            }
            return;
        }
        long[] jArr3 = this.f19081g;
        long j7 = jArr3[i7];
        int i10 = (int) j7;
        int i11 = (int) (j7 >>> 32);
        long j8 = jArr3[i11];
        jArr3[i11] = (4294967295L & ((j7 & 4294967295L) ^ j8)) ^ j8;
        long j9 = jArr3[i10];
        jArr3[i10] = ((-4294967296L) & ((j7 & (-4294967296L)) ^ j9)) ^ j9;
    }

    protected final void y(int i7, int i8) {
        if (this.f19085k == 1) {
            this.f19080f = i8;
            this.f19079e = i8;
            this.f19081g[i8] = -1;
            return;
        }
        long j7 = i8;
        if (this.f19079e == i7) {
            this.f19079e = i8;
            long[] jArr = this.f19081g;
            int i9 = (int) jArr[i7];
            long j8 = jArr[i9];
            jArr[i9] = ((((j7 & 4294967295L) << 32) ^ j8) & (-4294967296L)) ^ j8;
            jArr[i8] = jArr[i7];
            return;
        }
        if (this.f19080f == i7) {
            this.f19080f = i8;
            long[] jArr2 = this.f19081g;
            int i10 = (int) (jArr2[i7] >>> 32);
            long j9 = jArr2[i10];
            jArr2[i10] = (((j7 & 4294967295L) ^ j9) & 4294967295L) ^ j9;
            jArr2[i8] = jArr2[i7];
            return;
        }
        long[] jArr3 = this.f19081g;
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

    protected final void z(int i7) {
        int i8;
        int i9;
        int i10 = i7 + 1;
        int[] iArr = this.f19075a;
        Object[] objArr = this.f19076b;
        int[] iArr2 = new int[i10];
        Object[] objArr2 = new Object[i10];
        int i11 = this.f19079e;
        long[] jArr = this.f19081g;
        long[] jArr2 = new long[i10];
        this.f19079e = -1;
        int i12 = this.f19085k;
        int i13 = -1;
        int i14 = -1;
        while (true) {
            i8 = i7 - 1;
            int i15 = i12 - 1;
            if (i12 == 0) {
                break;
            }
            int i16 = iArr[i11];
            if (i16 != 0) {
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(i16);
                while (true) {
                    i9 = iE & i8;
                    if (iArr2[i9] == 0) {
                        break;
                    } else {
                        iE = i9 + 1;
                    }
                }
            } else {
                i9 = i7;
            }
            iArr2[i9] = iArr[i11];
            objArr2[i9] = objArr[i11];
            if (i14 != -1) {
                long j7 = jArr2[i13];
                jArr2[i13] = (((((long) i9) & 4294967295L) ^ j7) & 4294967295L) ^ j7;
                long j8 = jArr2[i9];
                jArr2[i9] = j8 ^ ((((((long) i13) & 4294967295L) << 32) ^ j8) & (-4294967296L));
            } else {
                this.f19079e = i9;
                jArr2[i9] = -1;
            }
            i14 = i11;
            i13 = i9;
            i12 = i15;
            objArr = objArr;
            i11 = (int) jArr[i11];
            iArr = iArr;
        }
        this.f19081g = jArr2;
        this.f19080f = i13;
        if (i13 != -1) {
            jArr2[i13] = jArr2[i13] | 4294967295L;
        }
        this.f19082h = i7;
        this.f19077c = i8;
        this.f19083i = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
        this.f19075a = iArr2;
        this.f19076b = objArr2;
    }
}
