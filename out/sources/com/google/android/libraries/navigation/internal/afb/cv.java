package com.google.android.libraries.navigation.internal.afb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class cv extends g implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient long[] f19384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient long[] f19385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient int f19386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient boolean f19387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient int f19388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected transient int f19389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final transient int f19390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f19391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient he f19392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient gf f19393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected transient cq f19394l;

    public cv() {
        this(16);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19391i, 0.75f);
        this.f19388f = iA;
        this.f19389g = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19386d = iA - 1;
        int i8 = iA + 1;
        long[] jArr = new long[i8];
        this.f19384b = jArr;
        long[] jArr2 = new long[i8];
        this.f19385c = jArr2;
        int i9 = this.f19391i;
        while (true) {
            int i10 = i9 - 1;
            if (i9 == 0) {
                return;
            }
            long j7 = objectInputStream.readLong();
            long j8 = objectInputStream.readLong();
            if (j7 == 0) {
                i7 = this.f19388f;
                this.f19387e = true;
            } else {
                int i11 = this.f19386d;
                int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(j7);
                while (true) {
                    i7 = i11 & iG;
                    if (jArr[i7] != 0) {
                        i11 = i7 + 1;
                        iG = this.f19386d;
                    }
                }
            }
            jArr[i7] = j7;
            jArr2[i7] = j8;
            i9 = i10;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        long[] jArr = this.f19384b;
        long[] jArr2 = this.f19385c;
        cj cjVar = new cj(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19391i; i7 != 0; i7--) {
            int iB = cjVar.b();
            objectOutputStream.writeLong(jArr[iB]);
            objectOutputStream.writeLong(jArr2[iB]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ce
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final cq u() {
        if (this.f19394l == null) {
            this.f19394l = new cq(this);
        }
        return this.f19394l;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.f, com.google.android.libraries.navigation.internal.afb.bx
    public final long b(long j7, long j8) {
        int i7;
        if (j7 == 0) {
            i7 = this.f19387e ? this.f19388f : -(this.f19388f + 1);
        } else {
            long[] jArr = this.f19384b;
            int iG = this.f19386d & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
            long j9 = jArr[iG];
            if (j9 != 0) {
                if (j7 != j9) {
                    while (true) {
                        iG = (iG + 1) & this.f19386d;
                        long j10 = jArr[iG];
                        if (j10 == 0) {
                            i7 = -(iG + 1);
                        } else if (j7 == j10) {
                        }
                    }
                }
                i7 = iG;
            } else {
                i7 = -(iG + 1);
            }
        }
        if (i7 >= 0) {
            long[] jArr2 = this.f19385c;
            long j11 = jArr2[i7];
            jArr2[i7] = j8;
            return j11;
        }
        int i8 = (-i7) - 1;
        if (i8 == this.f19388f) {
            this.f19387e = true;
        }
        this.f19384b[i8] = j7;
        this.f19385c[i8] = j8;
        int i9 = this.f19391i;
        this.f19391i = i9 + 1;
        if (i9 >= this.f19389g) {
            z(com.google.android.libraries.navigation.internal.aew.e.a(i9 + 2, 0.75f));
        }
        return this.f19490a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.f, com.google.android.libraries.navigation.internal.afb.bx
    public final long c(long j7) {
        long j8;
        if (j7 != 0) {
            long[] jArr = this.f19384b;
            int iG = this.f19386d & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
            long j9 = jArr[iG];
            if (j9 != 0) {
                if (j7 == j9) {
                    return w(iG);
                }
                do {
                    iG = (iG + 1) & this.f19386d;
                    j8 = jArr[iG];
                    if (j8 != 0) {
                    }
                } while (j7 != j8);
                return w(iG);
            }
        } else if (this.f19387e) {
            return x();
        }
        return this.f19490a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.g, java.util.Map
    public final void clear() {
        if (this.f19391i == 0) {
            return;
        }
        this.f19391i = 0;
        this.f19387e = false;
        Arrays.fill(this.f19384b, 0L);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.g, com.google.android.libraries.navigation.internal.afb.f, com.google.android.libraries.navigation.internal.afb.bx
    public final boolean e(long j7) {
        long j8;
        if (j7 == 0) {
            return this.f19387e;
        }
        long[] jArr = this.f19384b;
        int iG = this.f19386d & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr[iG];
        if (j9 == 0) {
            return false;
        }
        if (j7 != j9) {
            do {
                iG = (iG + 1) & this.f19386d;
                j8 = jArr[iG];
                if (j8 == 0) {
                    return false;
                }
            } while (j7 != j8);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.g, com.google.android.libraries.navigation.internal.afb.ce
    /* JADX INFO: renamed from: f */
    public final gf values() {
        if (this.f19393k == null) {
            this.f19393k = new ci(this);
        }
        return this.f19393k;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.g, com.google.android.libraries.navigation.internal.afb.ce
    /* JADX INFO: renamed from: g */
    public final he keySet() {
        if (this.f19392j == null) {
            this.f19392j = new cn(this);
        }
        return this.f19392j;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.g, java.util.Map
    public final int hashCode() {
        long j7;
        int i7;
        int iV = v();
        int iC = 0;
        int i8 = 0;
        while (iV != 0) {
            while (true) {
                j7 = this.f19384b[i8];
                i7 = i8 + 1;
                if (j7 == 0) {
                    i8 = i7;
                }
            }
            iV--;
            iC += com.google.android.libraries.navigation.internal.aew.e.c(this.f19385c[i8]) ^ com.google.android.libraries.navigation.internal.aew.e.c(j7);
            i8 = i7;
        }
        return this.f19387e ? iC + com.google.android.libraries.navigation.internal.aew.e.c(this.f19385c[this.f19388f]) : iC;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.g, java.util.Map
    public final boolean isEmpty() {
        return this.f19391i == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.g, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.g, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19391i + map.size()) / 0.75f))));
        if (iMin > this.f19388f) {
            z(iMin);
        }
        if (map instanceof ce) {
            com.google.android.libraries.navigation.internal.afc.gi giVarA = ch.a((ce) map);
            while (giVarA.hasNext()) {
                cp cpVar = (cp) giVarA.next();
                b(cpVar.a(), cpVar.b());
            }
            return;
        }
        int size = map.size();
        Iterator it = map.entrySet().iterator();
        while (size != 0) {
            size--;
            Map.Entry entry = (Map.Entry) it.next();
            bw.b(this, (Long) entry.getKey(), (Long) entry.getValue());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.g, com.google.android.libraries.navigation.internal.afb.ce
    public final boolean r(long j7) {
        long[] jArr = this.f19385c;
        long[] jArr2 = this.f19384b;
        if (this.f19387e && jArr[this.f19388f] == j7) {
            return true;
        }
        int i7 = this.f19388f;
        while (i7 != 0) {
            i7--;
            if (jArr2[i7] != 0 && jArr[i7] == j7) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.f, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19391i;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.bx
    public final long t(long j7) {
        long j8;
        if (j7 == 0) {
            return this.f19387e ? this.f19385c[this.f19388f] : this.f19490a;
        }
        long[] jArr = this.f19384b;
        int iG = this.f19386d & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr[iG];
        if (j9 != 0) {
            if (j7 == j9) {
                return this.f19385c[iG];
            }
            do {
                iG = (iG + 1) & this.f19386d;
                j8 = jArr[iG];
                if (j8 != 0) {
                }
            } while (j7 != j8);
            return this.f19385c[iG];
        }
        return this.f19490a;
    }

    public final int v() {
        return this.f19387e ? this.f19391i - 1 : this.f19391i;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.g, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    public final long w(int i7) {
        long j7;
        long j8 = this.f19385c[i7];
        this.f19391i--;
        long[] jArr = this.f19384b;
        loop0: while (true) {
            int i8 = (i7 + 1) & this.f19386d;
            while (true) {
                j7 = jArr[i8];
                if (j7 != 0) {
                    int i9 = this.f19386d;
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
            long[] jArr2 = this.f19385c;
            jArr2[i7] = jArr2[i8];
            i7 = i8;
        }
        jArr[i7] = 0;
        int i10 = this.f19388f;
        if (i10 > this.f19390h && this.f19391i < this.f19389g / 4 && i10 > 16) {
            z(i10 >> 1);
        }
        return j8;
    }

    public final long x() {
        this.f19387e = false;
        long[] jArr = this.f19385c;
        int i7 = this.f19388f;
        long j7 = jArr[i7];
        int i8 = this.f19391i - 1;
        this.f19391i = i8;
        if (i7 > this.f19390h && i8 < this.f19389g / 4 && i7 > 16) {
            z(i7 >> 1);
        }
        return j7;
    }

    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final cv clone() {
        try {
            cv cvVar = (cv) super.clone();
            cvVar.f19392j = null;
            cvVar.f19393k = null;
            cvVar.f19394l = null;
            cvVar.f19387e = this.f19387e;
            cvVar.f19384b = (long[]) this.f19384b.clone();
            cvVar.f19385c = (long[]) this.f19385c.clone();
            return cvVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    protected final void z(int i7) {
        long j7;
        int i8 = i7 + 1;
        long[] jArr = this.f19384b;
        long[] jArr2 = this.f19385c;
        long[] jArr3 = new long[i8];
        long[] jArr4 = new long[i8];
        int i9 = this.f19388f;
        int iV = v();
        while (true) {
            int i10 = i7 - 1;
            if (iV == 0) {
                jArr4[i7] = jArr2[this.f19388f];
                this.f19388f = i7;
                this.f19386d = i10;
                this.f19389g = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
                this.f19384b = jArr3;
                this.f19385c = jArr4;
                return;
            }
            do {
                i9--;
                j7 = jArr[i9];
            } while (j7 == 0);
            int iG = ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7)) & i10;
            if (jArr3[iG] != 0) {
                do {
                    iG = (iG + 1) & i10;
                } while (jArr3[iG] != 0);
            }
            jArr3[iG] = jArr[i9];
            jArr4[iG] = jArr2[i9];
            iV--;
        }
    }

    public cv(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("The expected number of elements must be nonnegative");
        }
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(i7, 0.75f);
        this.f19388f = iA;
        this.f19390h = iA;
        this.f19386d = iA - 1;
        this.f19389g = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i8 = iA + 1;
        this.f19384b = new long[i8];
        this.f19385c = new long[i8];
    }
}
