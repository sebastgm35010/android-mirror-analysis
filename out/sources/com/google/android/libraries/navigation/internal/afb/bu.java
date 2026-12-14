package com.google.android.libraries.navigation.internal.afb;

import com.google.android.libraries.navigation.internal.afa.Cdo;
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
public final class bu extends e implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient long[] f19339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient int[] f19340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient int f19341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient boolean f19342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient int f19344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final transient int f19345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected transient bd f19347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient he f19348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient Cdo f19349k;

    public bu() {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(16, 0.75f);
        this.f19343e = iA;
        this.f19345g = iA;
        this.f19341c = iA - 1;
        this.f19344f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i7 = iA + 1;
        this.f19339a = new long[i7];
        this.f19340b = new int[i7];
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        int i8;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19346h, 0.75f);
        this.f19343e = iA;
        this.f19344f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19341c = iA - 1;
        int i9 = iA + 1;
        long[] jArr = new long[i9];
        this.f19339a = jArr;
        int[] iArr = new int[i9];
        this.f19340b = iArr;
        int i10 = this.f19346h;
        while (true) {
            int i11 = i10 - 1;
            if (i10 == 0) {
                return;
            }
            long j7 = objectInputStream.readLong();
            int i12 = objectInputStream.readInt();
            if (j7 == 0) {
                i8 = this.f19343e;
                this.f19342d = true;
            } else {
                int i13 = this.f19341c;
                int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(j7);
                while (true) {
                    i7 = i13 & iG;
                    if (jArr[i7] == 0) {
                        break;
                    }
                    i13 = i7 + 1;
                    iG = this.f19341c;
                }
                i8 = i7;
            }
            jArr[i8] = j7;
            iArr[i8] = i12;
            i10 = i11;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        long[] jArr = this.f19339a;
        int[] iArr = this.f19340b;
        bi biVar = new bi(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19346h; i7 != 0; i7--) {
            int iB = biVar.b();
            objectOutputStream.writeLong(jArr[iB]);
            objectOutputStream.writeInt(iArr[iB]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.d, com.google.android.libraries.navigation.internal.afb.ax
    public final int a(long j7, int i7) {
        int i8;
        if (j7 == 0) {
            i8 = this.f19342d ? this.f19343e : -(this.f19343e + 1);
        } else {
            long[] jArr = this.f19339a;
            int iG = this.f19341c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
            long j8 = jArr[iG];
            if (j8 != 0) {
                if (j7 != j8) {
                    while (true) {
                        iG = (iG + 1) & this.f19341c;
                        long j9 = jArr[iG];
                        if (j9 == 0) {
                            i8 = -(iG + 1);
                        } else if (j7 == j9) {
                        }
                    }
                }
                i8 = iG;
            } else {
                i8 = -(iG + 1);
            }
        }
        if (i8 >= 0) {
            int[] iArr = this.f19340b;
            int i9 = iArr[i8];
            iArr[i8] = i7;
            return i9;
        }
        int i10 = (-i8) - 1;
        if (i10 == this.f19343e) {
            this.f19342d = true;
        }
        this.f19339a[i10] = j7;
        this.f19340b[i10] = i7;
        int i11 = this.f19346h;
        this.f19346h = i11 + 1;
        if (i11 < this.f19344f) {
            return 0;
        }
        y(com.google.android.libraries.navigation.internal.aew.e.a(i11 + 2, 0.75f));
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.d, com.google.android.libraries.navigation.internal.afb.ax
    public final int b(long j7) {
        long j8;
        if (j7 == 0) {
            if (this.f19342d) {
                return w();
            }
            return 0;
        }
        long[] jArr = this.f19339a;
        int iG = this.f19341c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr[iG];
        if (j9 == 0) {
            return 0;
        }
        if (j7 == j9) {
            return v(iG);
        }
        do {
            iG = (iG + 1) & this.f19341c;
            j8 = jArr[iG];
            if (j8 == 0) {
                return 0;
            }
        } while (j7 != j8);
        return v(iG);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.e, java.util.Map
    public final void clear() {
        if (this.f19346h == 0) {
            return;
        }
        this.f19346h = 0;
        this.f19342d = false;
        Arrays.fill(this.f19339a, 0L);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.e, com.google.android.libraries.navigation.internal.afb.d, com.google.android.libraries.navigation.internal.afb.ax
    public final boolean d(long j7) {
        long j8;
        if (j7 == 0) {
            return this.f19342d;
        }
        long[] jArr = this.f19339a;
        int iG = this.f19341c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr[iG];
        if (j9 == 0) {
            return false;
        }
        if (j7 != j9) {
            do {
                iG = (iG + 1) & this.f19341c;
                j8 = jArr[iG];
                if (j8 == 0) {
                    return false;
                }
            } while (j7 != j8);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.e
    /* JADX INFO: renamed from: e */
    public final Cdo values() {
        if (this.f19349k == null) {
            this.f19349k = new bh(this);
        }
        return this.f19349k;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.e
    /* JADX INFO: renamed from: f */
    public final he keySet() {
        if (this.f19348j == null) {
            this.f19348j = new bm(this);
        }
        return this.f19348j;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.e, java.util.Map
    public final int hashCode() {
        long j7;
        int i7;
        int iU = u();
        int iC = 0;
        int i8 = 0;
        while (iU != 0) {
            while (true) {
                j7 = this.f19339a[i8];
                i7 = i8 + 1;
                if (j7 == 0) {
                    i8 = i7;
                }
            }
            iU--;
            iC += this.f19340b[i8] ^ com.google.android.libraries.navigation.internal.aew.e.c(j7);
            i8 = i7;
        }
        return this.f19342d ? iC + this.f19340b[this.f19343e] : iC;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.e, java.util.Map
    public final boolean isEmpty() {
        return this.f19346h == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.e, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.e, com.google.android.libraries.navigation.internal.afb.be
    public final boolean p(int i7) {
        int[] iArr = this.f19340b;
        long[] jArr = this.f19339a;
        if (this.f19342d && iArr[this.f19343e] == i7) {
            return true;
        }
        int i8 = this.f19343e;
        while (i8 != 0) {
            i8--;
            if (jArr[i8] != 0 && iArr[i8] == i7) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.e, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19346h + map.size()) / 0.75f))));
        if (iMin > this.f19343e) {
            y(iMin);
        }
        if (map instanceof be) {
            com.google.android.libraries.navigation.internal.afc.gi giVarA = bg.a((be) map);
            while (giVarA.hasNext()) {
                bo boVar = (bo) giVarA.next();
                a(boVar.b(), boVar.a());
            }
            return;
        }
        int size = map.size();
        Iterator it = map.entrySet().iterator();
        while (size != 0) {
            size--;
            Map.Entry entry = (Map.Entry) it.next();
            aw.b(this, (Long) entry.getKey(), (Integer) entry.getValue());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ax
    public final int s(long j7) {
        long j8;
        if (j7 == 0) {
            if (this.f19342d) {
                return this.f19340b[this.f19343e];
            }
            return 0;
        }
        long[] jArr = this.f19339a;
        int iG = this.f19341c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr[iG];
        if (j9 == 0) {
            return 0;
        }
        if (j7 == j9) {
            return this.f19340b[iG];
        }
        do {
            iG = (iG + 1) & this.f19341c;
            j8 = jArr[iG];
            if (j8 == 0) {
                return 0;
            }
        } while (j7 != j8);
        return this.f19340b[iG];
    }

    @Override // com.google.android.libraries.navigation.internal.afb.d, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19346h;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.be
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afc.hd t() {
        if (this.f19347i == null) {
            this.f19347i = new bp(this);
        }
        return this.f19347i;
    }

    public final int u() {
        return this.f19342d ? this.f19346h - 1 : this.f19346h;
    }

    public final int v(int i7) {
        long j7;
        int i8 = this.f19340b[i7];
        this.f19346h--;
        long[] jArr = this.f19339a;
        loop0: while (true) {
            int i9 = (i7 + 1) & this.f19341c;
            while (true) {
                j7 = jArr[i9];
                if (j7 != 0) {
                    int i10 = this.f19341c;
                    int iG = ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7)) & i10;
                    if (i7 > i9) {
                        if (i7 >= iG && iG > i9) {
                            break;
                        }
                        i9 = (i9 + 1) & i10;
                    } else {
                        if (i7 >= iG || iG > i9) {
                            break;
                        }
                        i9 = (i9 + 1) & i10;
                    }
                } else {
                    break loop0;
                }
            }
            jArr[i7] = j7;
            int[] iArr = this.f19340b;
            iArr[i7] = iArr[i9];
            i7 = i9;
        }
        jArr[i7] = 0;
        int i11 = this.f19343e;
        if (i11 > this.f19345g && this.f19346h < this.f19344f / 4 && i11 > 16) {
            y(i11 >> 1);
        }
        return i8;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.e, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    public final int w() {
        this.f19342d = false;
        int[] iArr = this.f19340b;
        int i7 = this.f19343e;
        int i8 = iArr[i7];
        int i9 = this.f19346h - 1;
        this.f19346h = i9;
        if (i7 > this.f19345g && i9 < this.f19344f / 4 && i7 > 16) {
            y(i7 >> 1);
        }
        return i8;
    }

    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final bu clone() {
        try {
            bu buVar = (bu) super.clone();
            buVar.f19348j = null;
            buVar.f19349k = null;
            buVar.f19347i = null;
            buVar.f19342d = this.f19342d;
            buVar.f19339a = (long[]) this.f19339a.clone();
            buVar.f19340b = (int[]) this.f19340b.clone();
            return buVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    protected final void y(int i7) {
        long j7;
        int i8 = i7 + 1;
        long[] jArr = this.f19339a;
        int[] iArr = this.f19340b;
        long[] jArr2 = new long[i8];
        int[] iArr2 = new int[i8];
        int i9 = this.f19343e;
        int iU = u();
        while (true) {
            int i10 = i7 - 1;
            if (iU == 0) {
                iArr2[i7] = iArr[this.f19343e];
                this.f19343e = i7;
                this.f19341c = i10;
                this.f19344f = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
                this.f19339a = jArr2;
                this.f19340b = iArr2;
                return;
            }
            do {
                i9--;
                j7 = jArr[i9];
            } while (j7 == 0);
            int iG = ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7)) & i10;
            if (jArr2[iG] != 0) {
                do {
                    iG = (iG + 1) & i10;
                } while (jArr2[iG] != 0);
            }
            jArr2[iG] = jArr[i9];
            iArr2[iG] = iArr[i9];
            iU--;
        }
    }

    public final void z(int i7) {
        int iF = com.google.android.libraries.navigation.internal.aew.e.f((int) Math.ceil(i7 / 0.75f));
        if (iF >= this.f19343e || this.f19346h > com.google.android.libraries.navigation.internal.aew.e.d(iF, 0.75f)) {
            return;
        }
        try {
            y(iF);
        } catch (OutOfMemoryError unused) {
        }
    }
}
