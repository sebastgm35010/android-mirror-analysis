package com.google.android.libraries.navigation.internal.afc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collector;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class gt extends v implements Serializable, Cloneable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f19904l = 0;
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient Object[] f19905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient int f19906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient boolean f19907c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient long[] f19910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected transient int f19911g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected transient int f19912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final transient int f19913i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f19914j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient int f19908d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19909e = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final float f19915k = 0.75f;

    static {
        Collector.of(new Supplier() { // from class: com.google.android.libraries.navigation.internal.afc.gp
            @Override // java.util.function.Supplier
            public final Object get() {
                return new gt();
            }
        }, new BiConsumer() { // from class: com.google.android.libraries.navigation.internal.afc.gq
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((gt) obj).add(obj2);
            }
        }, new BinaryOperator() { // from class: com.google.android.libraries.navigation.internal.afc.gr
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                gt gtVar = (gt) obj;
                int i7 = gt.f19904l;
                gtVar.addAll((gt) obj2);
                return gtVar;
            }
        }, new Collector.Characteristics[0]);
    }

    public gt() {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(16, 0.75f);
        this.f19911g = iA;
        this.f19913i = iA;
        this.f19906b = iA - 1;
        this.f19912h = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i7 = iA + 1;
        this.f19905a = new Object[i7];
        this.f19910f = new long[i7];
    }

    private final void k(int i7) {
        Object obj;
        this.f19914j--;
        h(i7);
        Object[] objArr = this.f19905a;
        loop0: while (true) {
            int i8 = (i7 + 1) & this.f19906b;
            while (true) {
                obj = objArr[i8];
                if (obj != null) {
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                    int i9 = this.f19906b;
                    int i10 = iE & i9;
                    if (i7 > i8) {
                        if (i7 >= i10 && i10 > i8) {
                            break;
                        } else {
                            i8 = (i8 + 1) & i9;
                        }
                    } else if (i7 >= i10 || i10 > i8) {
                        break;
                    } else {
                        i8 = (i8 + 1) & i9;
                    }
                } else {
                    break loop0;
                }
            }
            objArr[i7] = obj;
            i(i8, i7);
            i7 = i8;
        }
        objArr[i7] = null;
        int i11 = this.f19911g;
        if (i11 <= this.f19913i || this.f19914j >= this.f19912h / 4 || i11 <= 16) {
            return;
        }
        j(i11 >> 1);
    }

    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int iE;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19914j, this.f19915k);
        this.f19911g = iA;
        this.f19912h = com.google.android.libraries.navigation.internal.aew.e.d(iA, this.f19915k);
        this.f19906b = iA - 1;
        ?? r6 = 1;
        int i7 = iA + 1;
        Object[] objArr = new Object[i7];
        this.f19905a = objArr;
        long[] jArr = new long[i7];
        this.f19910f = jArr;
        this.f19909e = -1;
        this.f19908d = -1;
        int i8 = this.f19914j;
        int i9 = -1;
        while (true) {
            int i10 = i8 - 1;
            if (i8 == 0) {
                break;
            }
            Object object = objectInputStream.readObject();
            if (object == null) {
                iE = this.f19911g;
                this.f19907c = r6;
            } else {
                iE = com.google.android.libraries.navigation.internal.aew.e.e(object.hashCode()) & this.f19906b;
                if (objArr[iE] != null) {
                    do {
                        iE = (iE + r6) & this.f19906b;
                    } while (objArr[iE] != null);
                }
            }
            objArr[iE] = object;
            if (this.f19908d != -1) {
                long j7 = jArr[i9];
                jArr[i9] = (((((long) iE) & 4294967295L) ^ j7) & 4294967295L) ^ j7;
                long j8 = jArr[iE];
                jArr[iE] = j8 ^ ((((4294967295L & ((long) i9)) << 32) ^ j8) & (-4294967296L));
            } else {
                this.f19908d = iE;
                jArr[iE] = jArr[iE] | (-4294967296L);
            }
            i8 = i10;
            i9 = iE;
            objArr = objArr;
            r6 = 1;
        }
        this.f19909e = i9;
        if (i9 != -1) {
            jArr[i9] = jArr[i9] | 4294967295L;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        gs gsVar = new gs(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19914j; i7 != 0; i7--) {
            objectOutputStream.writeObject(gsVar.next());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, com.google.android.libraries.navigation.internal.afc.hi
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ge listIterator() {
        return new gs(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i7;
        Object obj2;
        if (obj != null) {
            Object[] objArr = this.f19905a;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19906b;
            Object obj3 = objArr[iE];
            if (obj3 != null) {
                if (!obj3.equals(obj)) {
                    do {
                        iE = (iE + 1) & this.f19906b;
                        obj2 = objArr[iE];
                        if (obj2 != null) {
                        }
                    } while (!obj2.equals(obj));
                }
                return false;
            }
            objArr[iE] = obj;
            i7 = iE;
        } else {
            if (this.f19907c) {
                return false;
            }
            i7 = this.f19911g;
            this.f19907c = true;
        }
        int i8 = this.f19914j;
        if (i8 == 0) {
            this.f19909e = i7;
            this.f19908d = i7;
            this.f19910f[i7] = -1;
        } else {
            long[] jArr = this.f19910f;
            int i9 = this.f19909e;
            long j7 = jArr[i9];
            jArr[i9] = j7 ^ (((((long) i7) & 4294967295L) ^ j7) & 4294967295L);
            jArr[i7] = ((((long) i9) & 4294967295L) << 32) | 4294967295L;
            this.f19909e = i7;
        }
        this.f19914j = i8 + 1;
        if (i8 >= this.f19912h) {
            j(com.google.android.libraries.navigation.internal.aew.e.a(i8 + 2, this.f19915k));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        if (this.f19915k <= 0.5d) {
            int iA = com.google.android.libraries.navigation.internal.aew.e.a(collection.size(), this.f19915k);
            if (iA > this.f19911g) {
                j(iA);
            }
        } else {
            int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19914j + collection.size()) / this.f19915k))));
            if (iMin > this.f19911g) {
                j(iMin);
            }
        }
        return super.addAll(collection);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ gi listIterator() {
        return new gs(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new hq(new gs(this), com.google.android.libraries.navigation.internal.aew.g.a(this), 81);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f19914j == 0) {
            return;
        }
        this.f19914j = 0;
        this.f19907c = false;
        Arrays.fill(this.f19905a, (Object) null);
        this.f19909e = -1;
        this.f19908d = -1;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.f19907c;
        }
        Object[] objArr = this.f19905a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19906b;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (!obj.equals(obj3)) {
            do {
                iE = (iE + 1) & this.f19906b;
                obj2 = objArr[iE];
                if (obj2 == null) {
                    return false;
                }
            } while (!obj.equals(obj2));
        }
        return true;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final gt clone() {
        try {
            gt gtVar = (gt) super.clone();
            gtVar.f19905a = (Object[]) this.f19905a.clone();
            gtVar.f19907c = this.f19907c;
            gtVar.f19910f = (long[]) this.f19910f.clone();
            return gtVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, java.util.SortedSet
    /* JADX INFO: renamed from: e */
    public final hi headSet(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, java.util.SortedSet
    /* JADX INFO: renamed from: f */
    public final hi subSet(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        if (this.f19914j != 0) {
            return this.f19905a[this.f19908d];
        }
        throw new NoSuchElementException();
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        int i7 = this.f19908d;
        while (i7 != -1) {
            int i8 = (int) this.f19910f[i7];
            consumer.accept(this.f19905a[i7]);
            i7 = i8;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, java.util.SortedSet
    /* JADX INFO: renamed from: g */
    public final hi tailSet(Object obj) {
        throw new UnsupportedOperationException();
    }

    protected final void h(int i7) {
        if (this.f19914j == 0) {
            this.f19909e = -1;
            this.f19908d = -1;
            return;
        }
        if (this.f19908d == i7) {
            long[] jArr = this.f19910f;
            int i8 = (int) jArr[i7];
            this.f19908d = i8;
            if (i8 >= 0) {
                jArr[i8] = (-4294967296L) | jArr[i8];
                return;
            }
            return;
        }
        if (this.f19909e == i7) {
            long[] jArr2 = this.f19910f;
            int i9 = (int) (jArr2[i7] >>> 32);
            this.f19909e = i9;
            if (i9 >= 0) {
                jArr2[i9] = jArr2[i9] | 4294967295L;
                return;
            }
            return;
        }
        long[] jArr3 = this.f19910f;
        long j7 = jArr3[i7];
        int i10 = (int) j7;
        int i11 = (int) (j7 >>> 32);
        long j8 = jArr3[i11];
        jArr3[i11] = (4294967295L & ((j7 & 4294967295L) ^ j8)) ^ j8;
        long j9 = jArr3[i10];
        jArr3[i10] = ((-4294967296L) & ((j7 & (-4294967296L)) ^ j9)) ^ j9;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, java.util.Collection, java.util.Set
    public final int hashCode() {
        Object obj;
        int i7 = this.f19907c ? this.f19914j - 1 : this.f19914j;
        int iHashCode = 0;
        int i8 = 0;
        while (true) {
            int i9 = i7 - 1;
            if (i7 == 0) {
                return iHashCode;
            }
            do {
                obj = this.f19905a[i8];
                i8++;
            } while (obj == null);
            if (this != obj) {
                iHashCode += obj.hashCode();
            }
            i7 = i9;
        }
    }

    protected final void i(int i7, int i8) {
        if (this.f19914j == 1) {
            this.f19909e = i8;
            this.f19908d = i8;
            this.f19910f[i8] = -1;
            return;
        }
        long j7 = i8;
        if (this.f19908d == i7) {
            this.f19908d = i8;
            long[] jArr = this.f19910f;
            int i9 = (int) jArr[i7];
            long j8 = jArr[i9];
            jArr[i9] = ((((j7 & 4294967295L) << 32) ^ j8) & (-4294967296L)) ^ j8;
            jArr[i8] = jArr[i7];
            return;
        }
        if (this.f19909e == i7) {
            this.f19909e = i8;
            long[] jArr2 = this.f19910f;
            int i10 = (int) (jArr2[i7] >>> 32);
            long j9 = jArr2[i10];
            jArr2[i10] = (((j7 & 4294967295L) ^ j9) & 4294967295L) ^ j9;
            jArr2[i8] = jArr2[i7];
            return;
        }
        long[] jArr3 = this.f19910f;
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f19914j == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: iterator */
    public final /* synthetic */ Iterator listIterator() {
        return new gs(this);
    }

    protected final void j(int i7) {
        int i8;
        int i9;
        int i10 = i7 + 1;
        Object[] objArr = this.f19905a;
        Object[] objArr2 = new Object[i10];
        int i11 = this.f19908d;
        long[] jArr = this.f19910f;
        long[] jArr2 = new long[i10];
        this.f19908d = -1;
        int i12 = this.f19914j;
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
                    if (objArr2[i9] == null) {
                        break;
                    } else {
                        iE = i9 + 1;
                    }
                }
            } else {
                i9 = i7;
            }
            objArr2[i9] = objArr[i11];
            if (i14 != -1) {
                long j7 = jArr2[i13];
                jArr2[i13] = (((((long) i9) & 4294967295L) ^ j7) & 4294967295L) ^ j7;
                long j8 = jArr2[i9];
                jArr2[i9] = j8 ^ ((((((long) i13) & 4294967295L) << 32) ^ j8) & (-4294967296L));
            } else {
                this.f19908d = i9;
                jArr2[i9] = -1;
            }
            i14 = i11;
            i13 = i9;
            i12 = i15;
            objArr2 = objArr2;
            i11 = (int) jArr[i11];
            objArr = objArr;
        }
        Object[] objArr3 = objArr2;
        this.f19910f = jArr2;
        this.f19909e = i13;
        if (i13 != -1) {
            jArr2[i13] = jArr2[i13] | 4294967295L;
        }
        this.f19911g = i7;
        this.f19906b = i8;
        this.f19912h = com.google.android.libraries.navigation.internal.aew.e.d(i7, this.f19915k);
        this.f19905a = objArr3;
    }

    @Override // java.util.SortedSet
    public final Object last() {
        if (this.f19914j != 0) {
            return this.f19905a[this.f19909e];
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Object obj2;
        if (obj == null) {
            if (!this.f19907c) {
                return false;
            }
            this.f19907c = false;
            Object[] objArr = this.f19905a;
            int i7 = this.f19911g;
            objArr[i7] = null;
            this.f19914j--;
            h(i7);
            int i8 = this.f19911g;
            if (i8 > this.f19913i && this.f19914j < this.f19912h / 4 && i8 > 16) {
                j(i8 >> 1);
            }
            return true;
        }
        Object[] objArr2 = this.f19905a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19906b;
        Object obj3 = objArr2[iE];
        if (obj3 == null) {
            return false;
        }
        if (obj.equals(obj3)) {
            k(iE);
            return true;
        }
        do {
            iE = (iE + 1) & this.f19906b;
            obj2 = objArr2[iE];
            if (obj2 == null) {
                return false;
            }
        } while (!obj.equals(obj2));
        k(iE);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19914j;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
