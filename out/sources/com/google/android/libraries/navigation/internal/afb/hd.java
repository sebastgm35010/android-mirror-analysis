package com.google.android.libraries.navigation.internal.afb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class hd extends v implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient long[] f19577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient int f19578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient boolean f19579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient int f19580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final transient int f19582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f19583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final float f19584h;

    public hd() {
        this(16, null);
    }

    private final void q(long j7) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil(j7 / this.f19584h))));
        if (iMin > this.f19580d) {
            p(iMin);
        }
    }

    private final void r(int i7) {
        long j7;
        this.f19583g--;
        long[] jArr = this.f19577a;
        loop0: while (true) {
            int i8 = (i7 + 1) & this.f19578b;
            while (true) {
                j7 = jArr[i8];
                if (j7 != 0) {
                    int i9 = this.f19578b;
                    int iG = ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7)) & i9;
                    if (i7 > i8) {
                        if (i7 >= iG && iG > i8) {
                            break;
                        } else {
                            i8 = (i8 + 1) & i9;
                        }
                    } else if (i7 >= iG || iG > i8) {
                        break;
                    } else {
                        i8 = (i8 + 1) & i9;
                    }
                } else {
                    break loop0;
                }
            }
            jArr[i7] = j7;
            i7 = i8;
        }
        jArr[i7] = 0;
        int i10 = this.f19580d;
        if (i10 <= this.f19582f || this.f19583g >= this.f19581e / 4 || i10 <= 16) {
            return;
        }
        p(i10 >> 1);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int iG;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19583g, this.f19584h);
        this.f19580d = iA;
        this.f19581e = com.google.android.libraries.navigation.internal.aew.e.d(iA, this.f19584h);
        this.f19578b = iA - 1;
        long[] jArr = new long[iA + 1];
        this.f19577a = jArr;
        int i7 = this.f19583g;
        while (true) {
            int i8 = i7 - 1;
            if (i7 == 0) {
                return;
            }
            long j7 = objectInputStream.readLong();
            if (j7 == 0) {
                iG = this.f19580d;
                this.f19579c = true;
            } else {
                iG = this.f19578b & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
                if (jArr[iG] != 0) {
                    do {
                        iG = (iG + 1) & this.f19578b;
                    } while (jArr[iG] != 0);
                }
            }
            jArr[iG] = j7;
            i7 = i8;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        hb hbVar = new hb(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19583g; i7 != 0; i7--) {
            objectOutputStream.writeLong(hbVar.nextLong());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: a */
    public final gs iterator() {
        return new hb(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (this.f19584h <= 0.5d) {
            o(collection.size());
        } else {
            q(this.f19583g + collection.size());
        }
        return super.addAll(collection);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: b */
    public final hl spliterator() {
        return new hc(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean c(long j7) {
        long j8;
        if (j7 != 0) {
            long[] jArr = this.f19577a;
            int iG = this.f19578b & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
            long j9 = jArr[iG];
            if (j9 != 0) {
                if (j9 != j7) {
                    do {
                        iG = (iG + 1) & this.f19578b;
                        j8 = jArr[iG];
                        if (j8 != 0) {
                        }
                    } while (j8 != j7);
                }
                return false;
            }
            jArr[iG] = j7;
        } else {
            if (this.f19579c) {
                return false;
            }
            this.f19579c = true;
        }
        int i7 = this.f19583g;
        this.f19583g = i7 + 1;
        if (i7 >= this.f19581e) {
            p(com.google.android.libraries.navigation.internal.aew.e.a(i7 + 2, this.f19584h));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f19583g == 0) {
            return;
        }
        this.f19583g = 0;
        this.f19579c = false;
        Arrays.fill(this.f19577a, 0L);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean d(gf gfVar) {
        if (this.f19584h <= 0.5d) {
            o(gfVar.size());
        } else {
            q(this.f19583g + gfVar.size());
        }
        return super.d(gfVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean e(long j7) {
        long j8;
        if (j7 == 0) {
            return this.f19579c;
        }
        long[] jArr = this.f19577a;
        int iG = this.f19578b & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr[iG];
        if (j9 == 0) {
            return false;
        }
        if (j7 != j9) {
            do {
                iG = (iG + 1) & this.f19578b;
                j8 = jArr[iG];
                if (j8 == 0) {
                    return false;
                }
            } while (j7 != j8);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, java.util.Collection, java.util.Set
    public final int hashCode() {
        long j7;
        int iC = 0;
        int i7 = 0;
        for (int iM = m(); iM != 0; iM--) {
            do {
                j7 = this.f19577a[i7];
                i7++;
            } while (j7 == 0);
            iC += com.google.android.libraries.navigation.internal.aew.e.c(j7);
        }
        return iC;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f19583g == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new hb(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v
    public final boolean l(long j7) {
        long j8;
        if (j7 == 0) {
            if (!this.f19579c) {
                return false;
            }
            this.f19579c = false;
            long[] jArr = this.f19577a;
            int i7 = this.f19580d;
            jArr[i7] = 0;
            int i8 = this.f19583g - 1;
            this.f19583g = i8;
            if (i7 > this.f19582f && i8 < this.f19581e / 4 && i7 > 16) {
                p(i7 >> 1);
            }
            return true;
        }
        long[] jArr2 = this.f19577a;
        int iG = this.f19578b & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr2[iG];
        if (j9 == 0) {
            return false;
        }
        if (j7 == j9) {
            r(iG);
            return true;
        }
        do {
            iG = (iG + 1) & this.f19578b;
            j8 = jArr2[iG];
            if (j8 == 0) {
                return false;
            }
        } while (j7 != j8);
        r(iG);
        return true;
    }

    public final int m() {
        return this.f19579c ? this.f19583g - 1 : this.f19583g;
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final hd clone() {
        try {
            hd hdVar = (hd) super.clone();
            hdVar.f19577a = (long[]) this.f19577a.clone();
            hdVar.f19579c = this.f19579c;
            return hdVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public final void o(int i7) {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(i7, this.f19584h);
        if (iA > this.f19580d) {
            p(iA);
        }
    }

    protected final void p(int i7) {
        long j7;
        long[] jArr = this.f19577a;
        long[] jArr2 = new long[i7 + 1];
        int i8 = this.f19580d;
        int iM = m();
        while (true) {
            int i9 = i7 - 1;
            if (iM == 0) {
                this.f19580d = i7;
                this.f19578b = i9;
                this.f19581e = com.google.android.libraries.navigation.internal.aew.e.d(i7, this.f19584h);
                this.f19577a = jArr2;
                return;
            }
            do {
                i8--;
                j7 = jArr[i8];
            } while (j7 == 0);
            int iG = ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7)) & i9;
            if (jArr2[iG] != 0) {
                do {
                    iG = (iG + 1) & i9;
                } while (jArr2[iG] != 0);
            }
            jArr2[iG] = jArr[i8];
            iM--;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19583g;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Spliterator spliterator() {
        return new hc(this);
    }

    public hd(int i7) {
        this(i7, null);
    }

    public hd(int i7, byte[] bArr) {
        if (i7 >= 0) {
            this.f19584h = 0.75f;
            int iA = com.google.android.libraries.navigation.internal.aew.e.a(i7, 0.75f);
            this.f19580d = iA;
            this.f19582f = iA;
            this.f19578b = iA - 1;
            this.f19581e = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
            this.f19577a = new long[iA + 1];
            return;
        }
        throw new IllegalArgumentException("The expected number of elements must be nonnegative");
    }
}
