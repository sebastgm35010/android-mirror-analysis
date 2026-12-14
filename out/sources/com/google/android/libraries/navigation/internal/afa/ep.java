package com.google.android.libraries.navigation.internal.afa;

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
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class ep extends q implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient int[] f19228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient int f19229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient boolean f19230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient int f19231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient long[] f19233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected transient int f19234g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected transient int f19235h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final transient int f19236i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final float f19238k;

    public ep() {
        this(16);
    }

    private final void H(int i7) {
        int i8;
        if (this.f19237j == 1 || (i8 = this.f19232e) == i7) {
            return;
        }
        if (this.f19231d == i7) {
            long[] jArr = this.f19233f;
            int i9 = (int) jArr[i7];
            this.f19231d = i9;
            jArr[i9] = (-4294967296L) | jArr[i9];
        } else {
            long[] jArr2 = this.f19233f;
            long j7 = jArr2[i7];
            int i10 = (int) j7;
            int i11 = (int) (j7 >>> 32);
            long j8 = jArr2[i11];
            jArr2[i11] = j8 ^ ((j8 ^ (j7 & 4294967295L)) & 4294967295L);
            long j9 = jArr2[i10];
            jArr2[i10] = ((-4294967296L) & ((j7 & (-4294967296L)) ^ j9)) ^ j9;
        }
        long[] jArr3 = this.f19233f;
        long j10 = jArr3[i8];
        jArr3[i8] = j10 ^ (((((long) i7) & 4294967295L) ^ j10) & 4294967295L);
        jArr3[i7] = ((((long) i8) & 4294967295L) << 32) | 4294967295L;
        this.f19232e = i7;
    }

    private final void I(long j7) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil(j7 / this.f19238k))));
        if (iMin > this.f19234g) {
            C(iMin);
        }
    }

    private final void J(int i7) {
        this.f19237j--;
        A(i7);
        D(i7);
        int i8 = this.f19234g;
        if (i8 <= this.f19236i || this.f19237j >= this.f19235h / 4 || i8 <= 16) {
            return;
        }
        C(i8 >> 1);
    }

    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int iE;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19237j, this.f19238k);
        this.f19234g = iA;
        this.f19235h = com.google.android.libraries.navigation.internal.aew.e.d(iA, this.f19238k);
        this.f19229b = iA - 1;
        ?? r6 = 1;
        int i7 = iA + 1;
        int[] iArr = new int[i7];
        this.f19228a = iArr;
        long[] jArr = new long[i7];
        this.f19233f = jArr;
        this.f19232e = -1;
        this.f19231d = -1;
        int i8 = this.f19237j;
        int i9 = -1;
        while (true) {
            int i10 = i8 - 1;
            if (i8 == 0) {
                break;
            }
            int i11 = objectInputStream.readInt();
            if (i11 == 0) {
                iE = this.f19234g;
                this.f19230c = r6;
            } else {
                iE = this.f19229b & com.google.android.libraries.navigation.internal.aew.e.e(i11);
                if (iArr[iE] != 0) {
                    do {
                        iE = (iE + r6) & this.f19229b;
                    } while (iArr[iE] != 0);
                }
            }
            iArr[iE] = i11;
            if (this.f19231d != -1) {
                long j7 = jArr[i9];
                jArr[i9] = (((((long) iE) & 4294967295L) ^ j7) & 4294967295L) ^ j7;
                long j8 = jArr[iE];
                jArr[iE] = j8 ^ ((((4294967295L & ((long) i9)) << 32) ^ j8) & (-4294967296L));
            } else {
                this.f19231d = iE;
                jArr[iE] = jArr[iE] | (-4294967296L);
            }
            i8 = i10;
            i9 = iE;
            iArr = iArr;
            r6 = 1;
        }
        this.f19232e = i9;
        if (i9 != -1) {
            jArr[i9] = jArr[i9] | 4294967295L;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        eo eoVar = new eo(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19237j; i7 != 0; i7--) {
            objectOutputStream.writeInt(eoVar.nextInt());
        }
    }

    protected final void A(int i7) {
        if (this.f19237j == 0) {
            this.f19232e = -1;
            this.f19231d = -1;
            return;
        }
        if (this.f19231d == i7) {
            long[] jArr = this.f19233f;
            int i8 = (int) jArr[i7];
            this.f19231d = i8;
            if (i8 >= 0) {
                jArr[i8] = (-4294967296L) | jArr[i8];
                return;
            }
            return;
        }
        if (this.f19232e == i7) {
            long[] jArr2 = this.f19233f;
            int i9 = (int) (jArr2[i7] >>> 32);
            this.f19232e = i9;
            if (i9 >= 0) {
                jArr2[i9] = jArr2[i9] | 4294967295L;
                return;
            }
            return;
        }
        long[] jArr3 = this.f19233f;
        long j7 = jArr3[i7];
        int i10 = (int) j7;
        int i11 = (int) (j7 >>> 32);
        long j8 = jArr3[i11];
        jArr3[i11] = (4294967295L & ((j7 & 4294967295L) ^ j8)) ^ j8;
        long j9 = jArr3[i10];
        jArr3[i10] = ((-4294967296L) & ((j7 & (-4294967296L)) ^ j9)) ^ j9;
    }

    protected final void B(int i7, int i8) {
        if (this.f19237j == 1) {
            this.f19232e = i8;
            this.f19231d = i8;
            this.f19233f[i8] = -1;
            return;
        }
        long j7 = i8;
        if (this.f19231d == i7) {
            this.f19231d = i8;
            long[] jArr = this.f19233f;
            int i9 = (int) jArr[i7];
            long j8 = jArr[i9];
            jArr[i9] = ((((j7 & 4294967295L) << 32) ^ j8) & (-4294967296L)) ^ j8;
            jArr[i8] = jArr[i7];
            return;
        }
        if (this.f19232e == i7) {
            this.f19232e = i8;
            long[] jArr2 = this.f19233f;
            int i10 = (int) (jArr2[i7] >>> 32);
            long j9 = jArr2[i10];
            jArr2[i10] = (((j7 & 4294967295L) ^ j9) & 4294967295L) ^ j9;
            jArr2[i8] = jArr2[i7];
            return;
        }
        long[] jArr3 = this.f19233f;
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

    protected final void C(int i7) {
        int i8;
        int i9;
        int i10 = i7 + 1;
        int[] iArr = this.f19228a;
        int[] iArr2 = new int[i10];
        int i11 = this.f19231d;
        long[] jArr = this.f19233f;
        long[] jArr2 = new long[i10];
        this.f19231d = -1;
        int i12 = this.f19237j;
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
            if (i14 != -1) {
                long j7 = jArr2[i13];
                jArr2[i13] = (((((long) i9) & 4294967295L) ^ j7) & 4294967295L) ^ j7;
                long j8 = jArr2[i9];
                jArr2[i9] = j8 ^ ((((((long) i13) & 4294967295L) << 32) ^ j8) & (-4294967296L));
            } else {
                this.f19231d = i9;
                jArr2[i9] = -1;
            }
            i14 = i11;
            i13 = i9;
            i12 = i15;
            iArr2 = iArr2;
            i11 = (int) jArr[i11];
            iArr = iArr;
        }
        int[] iArr3 = iArr2;
        this.f19233f = jArr2;
        this.f19232e = i13;
        if (i13 != -1) {
            jArr2[i13] = jArr2[i13] | 4294967295L;
        }
        this.f19234g = i7;
        this.f19229b = i8;
        this.f19235h = com.google.android.libraries.navigation.internal.aew.e.d(i7, this.f19238k);
        this.f19228a = iArr3;
    }

    protected final void D(int i7) {
        int i8;
        int[] iArr = this.f19228a;
        while (true) {
            int i9 = (i7 + 1) & this.f19229b;
            while (true) {
                i8 = iArr[i9];
                if (i8 != 0) {
                    int i10 = this.f19229b;
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(i8) & i10;
                    if (i7 > i9) {
                        if (i7 >= iE && iE > i9) {
                            break;
                        } else {
                            i9 = (i9 + 1) & i10;
                        }
                    } else if (i7 >= iE || iE > i9) {
                        break;
                    } else {
                        i9 = (i9 + 1) & i10;
                    }
                } else {
                    iArr[i7] = 0;
                    return;
                }
            }
            iArr[i7] = i8;
            B(i9, i7);
            i7 = i9;
        }
    }

    public final void E(int i7) {
        int i8;
        if (i7 != 0) {
            int[] iArr = this.f19228a;
            int i9 = this.f19229b;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(i7);
            while (true) {
                int i10 = i9 & iE;
                int i11 = iArr[i10];
                if (i11 == 0) {
                    i8 = i10;
                    break;
                } else if (i7 == i11) {
                    H(i10);
                    return;
                } else {
                    i9 = i10 + 1;
                    iE = this.f19229b;
                }
            }
        } else if (this.f19230c) {
            H(this.f19234g);
            return;
        } else {
            this.f19230c = true;
            i8 = this.f19234g;
        }
        this.f19228a[i8] = i7;
        int i12 = this.f19237j;
        if (i12 == 0) {
            this.f19232e = i8;
            this.f19231d = i8;
            this.f19233f[i8] = -1;
        } else {
            long[] jArr = this.f19233f;
            int i13 = this.f19232e;
            long j7 = jArr[i13];
            jArr[i13] = j7 ^ (((((long) i8) & 4294967295L) ^ j7) & 4294967295L);
            jArr[i8] = ((((long) i13) & 4294967295L) << 32) | 4294967295L;
            this.f19232e = i8;
        }
        int i14 = i12 + 1;
        this.f19237j = i14;
        if (i12 >= this.f19235h) {
            C(com.google.android.libraries.navigation.internal.aew.e.a(i14, this.f19238k));
        }
    }

    public final void F() {
        int i7 = this.f19237j;
        if (i7 == 0) {
            throw new NoSuchElementException();
        }
        int i8 = this.f19231d;
        if (i7 == 1) {
            this.f19232e = -1;
            this.f19231d = -1;
        } else {
            long[] jArr = this.f19233f;
            int i9 = (int) jArr[i8];
            this.f19231d = i9;
            if (i9 >= 0) {
                jArr[i9] = jArr[i9] | (-4294967296L);
            }
        }
        int[] iArr = this.f19228a;
        int i10 = iArr[i8];
        this.f19237j = i7 - 1;
        if (i10 == 0) {
            this.f19230c = false;
            iArr[this.f19234g] = 0;
        } else {
            D(i8);
        }
        int i11 = this.f19234g;
        if (i11 <= this.f19236i || this.f19237j >= this.f19235h / 4 || i11 <= 16) {
            return;
        }
        C(i11 >> 1);
    }

    public final void G(int i7) {
        float f7 = this.f19238k;
        int iF = com.google.android.libraries.navigation.internal.aew.e.f((int) Math.ceil(i7 / f7));
        if (iF >= this.f19234g || this.f19237j > com.google.android.libraries.navigation.internal.aew.e.d(iF, f7)) {
            return;
        }
        try {
            C(iF);
        } catch (OutOfMemoryError unused) {
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.q, com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ eh listIterator() {
        return new eo(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (this.f19238k <= 0.5d) {
            z(collection.size());
        } else {
            I(this.f19237j + collection.size());
        }
        return super.addAll(collection);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.q, com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: b */
    public final fg spliterator() {
        return new fn(new eo(this), com.google.android.libraries.navigation.internal.aew.g.a(this), 337);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo, com.google.android.libraries.navigation.internal.afa.er
    public final boolean c(int i7) {
        int i8;
        int i9;
        if (i7 != 0) {
            int[] iArr = this.f19228a;
            int iE = this.f19229b & com.google.android.libraries.navigation.internal.aew.e.e(i7);
            int i10 = iArr[iE];
            if (i10 != 0) {
                if (i10 != i7) {
                    do {
                        iE = (iE + 1) & this.f19229b;
                        i9 = iArr[iE];
                        if (i9 != 0) {
                        }
                    } while (i9 != i7);
                }
                return false;
            }
            iArr[iE] = i7;
            i8 = iE;
        } else {
            if (this.f19230c) {
                return false;
            }
            i8 = this.f19234g;
            this.f19230c = true;
        }
        int i11 = this.f19237j;
        if (i11 == 0) {
            this.f19232e = i8;
            this.f19231d = i8;
            this.f19233f[i8] = -1;
        } else {
            long[] jArr = this.f19233f;
            int i12 = this.f19232e;
            long j7 = jArr[i12];
            jArr[i12] = j7 ^ (((((long) i8) & 4294967295L) ^ j7) & 4294967295L);
            jArr[i8] = ((((long) i12) & 4294967295L) << 32) | 4294967295L;
            this.f19232e = i8;
        }
        this.f19237j = i11 + 1;
        if (i11 >= this.f19235h) {
            C(com.google.android.libraries.navigation.internal.aew.e.a(i11 + 2, this.f19238k));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f19237j == 0) {
            return;
        }
        this.f19237j = 0;
        this.f19230c = false;
        Arrays.fill(this.f19228a, 0);
        this.f19232e = -1;
        this.f19231d = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.q, java.util.SortedSet
    public final /* bridge */ /* synthetic */ Comparator comparator() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public final boolean e(Cdo cdo) {
        if (this.f19238k <= 0.5d) {
            z(cdo.size());
        } else {
            I(this.f19237j + cdo.size());
        }
        return super.e(cdo);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public final boolean f(int i7) {
        int i8;
        if (i7 == 0) {
            return this.f19230c;
        }
        int[] iArr = this.f19228a;
        int iE = this.f19229b & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i9 = iArr[iE];
        if (i9 == 0) {
            return false;
        }
        if (i7 != i9) {
            do {
                iE = (iE + 1) & this.f19229b;
                i8 = iArr[iE];
                if (i8 == 0) {
                    return false;
                }
            } while (i7 != i8);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i7;
        int i8 = this.f19230c ? this.f19237j - 1 : this.f19237j;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int i11 = i8 - 1;
            if (i8 == 0) {
                return i9;
            }
            do {
                i7 = this.f19228a[i10];
                i10++;
            } while (i7 == 0);
            i9 += i7;
            i8 = i11;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f19237j == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.q, com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: iterator */
    public final /* synthetic */ Iterator listIterator() {
        return new eo(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p
    public final boolean m(int i7) {
        int i8;
        if (i7 == 0) {
            if (!this.f19230c) {
                return false;
            }
            this.f19230c = false;
            int[] iArr = this.f19228a;
            int i9 = this.f19234g;
            iArr[i9] = 0;
            this.f19237j--;
            A(i9);
            int i10 = this.f19234g;
            if (i10 > this.f19236i && this.f19237j < this.f19235h / 4 && i10 > 16) {
                C(i10 >> 1);
            }
            return true;
        }
        int[] iArr2 = this.f19228a;
        int iE = this.f19229b & com.google.android.libraries.navigation.internal.aew.e.e(i7);
        int i11 = iArr2[iE];
        if (i11 == 0) {
            return false;
        }
        if (i7 == i11) {
            J(iE);
            return true;
        }
        do {
            iE = (iE + 1) & this.f19229b;
            i8 = iArr2[iE];
            if (i8 == 0) {
                return false;
            }
        } while (i7 != i8);
        J(iE);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.q
    /* JADX INFO: renamed from: n */
    public final /* synthetic */ dk iterator() {
        return new eo(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19237j;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.q, com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fd
    public final int t() {
        if (this.f19237j != 0) {
            return this.f19228a[this.f19231d];
        }
        throw new NoSuchElementException();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fd
    public final int u() {
        if (this.f19237j != 0) {
            return this.f19228a[this.f19232e];
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final ep clone() {
        try {
            ep epVar = (ep) super.clone();
            epVar.f19228a = (int[]) this.f19228a.clone();
            epVar.f19230c = this.f19230c;
            epVar.f19233f = (long[]) this.f19233f.clone();
            return epVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fd
    public final fd w() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fd
    public final fd x() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fd
    public final fd y() {
        throw new UnsupportedOperationException();
    }

    public final void z(int i7) {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(i7, this.f19238k);
        if (iA > this.f19234g) {
            C(iA);
        }
    }

    public ep(int i7) {
        this.f19231d = -1;
        this.f19232e = -1;
        this.f19238k = 0.75f;
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(i7, 0.75f);
        this.f19234g = iA;
        this.f19236i = iA;
        this.f19229b = iA - 1;
        this.f19235h = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i8 = iA + 1;
        this.f19228a = new int[i8];
        this.f19233f = new long[i8];
    }
}
