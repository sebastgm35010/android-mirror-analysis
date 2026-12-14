package com.google.android.libraries.navigation.internal.afb;

import com.google.android.libraries.navigation.internal.afc.kx;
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
public final class fp extends m implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient long[] f19518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient Object[] f19519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient int f19520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient boolean f19521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient int f19523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final transient int f19524g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f19525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected transient he f19526i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient kx f19527j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient fk f19528k;

    public fp() {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(16, 0.75f);
        this.f19522e = iA;
        this.f19524g = iA;
        this.f19520c = iA - 1;
        this.f19523f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i7 = iA + 1;
        this.f19518a = new long[i7];
        this.f19519b = new Object[i7];
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        int i8;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19525h, 0.75f);
        this.f19522e = iA;
        this.f19523f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19520c = iA - 1;
        int i9 = iA + 1;
        long[] jArr = new long[i9];
        this.f19518a = jArr;
        Object[] objArr = new Object[i9];
        this.f19519b = objArr;
        int i10 = this.f19525h;
        while (true) {
            int i11 = i10 - 1;
            if (i10 == 0) {
                return;
            }
            long j7 = objectInputStream.readLong();
            Object object = objectInputStream.readObject();
            if (j7 == 0) {
                i8 = this.f19522e;
                this.f19521d = true;
            } else {
                int i12 = this.f19520c;
                int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(j7);
                while (true) {
                    i7 = i12 & iG;
                    if (jArr[i7] == 0) {
                        break;
                    }
                    i12 = i7 + 1;
                    iG = this.f19520c;
                }
                i8 = i7;
            }
            jArr[i8] = j7;
            objArr[i8] = object;
            i10 = i11;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        long[] jArr = this.f19518a;
        Object[] objArr = this.f19519b;
        fd fdVar = new fd(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19525h; i7 != 0; i7--) {
            int iB = fdVar.b();
            objectOutputStream.writeLong(jArr[iB]);
            objectOutputStream.writeObject(objArr[iB]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.l, com.google.android.libraries.navigation.internal.afb.eu
    public final Object a(long j7, Object obj) {
        int i7;
        if (j7 == 0) {
            i7 = this.f19521d ? this.f19522e : -(this.f19522e + 1);
        } else {
            long[] jArr = this.f19518a;
            int iG = this.f19520c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
            long j8 = jArr[iG];
            if (j8 != 0) {
                if (j7 != j8) {
                    while (true) {
                        iG = (iG + 1) & this.f19520c;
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
            Object[] objArr = this.f19519b;
            Object obj2 = objArr[i7];
            objArr[i7] = obj;
            return obj2;
        }
        int i8 = (-i7) - 1;
        if (i8 == this.f19522e) {
            this.f19521d = true;
        }
        this.f19518a[i8] = j7;
        this.f19519b[i8] = obj;
        int i9 = this.f19525h;
        this.f19525h = i9 + 1;
        if (i9 < this.f19523f) {
            return null;
        }
        n(com.google.android.libraries.navigation.internal.aew.e.a(i9 + 2, 0.75f));
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.l, com.google.android.libraries.navigation.internal.afb.eu
    public final Object b(long j7) {
        long j8;
        if (j7 == 0) {
            if (this.f19521d) {
                return m();
            }
            return null;
        }
        long[] jArr = this.f19518a;
        int iG = this.f19520c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr[iG];
        if (j9 == 0) {
            return null;
        }
        if (j7 == j9) {
            return l(iG);
        }
        do {
            iG = (iG + 1) & this.f19520c;
            j8 = jArr[iG];
            if (j8 == 0) {
                return null;
            }
        } while (j7 != j8);
        return l(iG);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.m, com.google.android.libraries.navigation.internal.afb.l, com.google.android.libraries.navigation.internal.afb.eu
    public final boolean c(long j7) {
        long j8;
        if (j7 == 0) {
            return this.f19521d;
        }
        long[] jArr = this.f19518a;
        int iG = this.f19520c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr[iG];
        if (j9 == 0) {
            return false;
        }
        if (j7 != j9) {
            do {
                iG = (iG + 1) & this.f19520c;
                j8 = jArr[iG];
                if (j8 == 0) {
                    return false;
                }
            } while (j7 != j8);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.m, com.google.android.libraries.navigation.internal.afb.ez, java.util.Map
    public final void clear() {
        if (this.f19525h == 0) {
            return;
        }
        this.f19525h = 0;
        this.f19521d = false;
        Arrays.fill(this.f19518a, 0L);
        Arrays.fill(this.f19519b, (Object) null);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.m, java.util.Map
    public final boolean containsValue(Object obj) {
        Object[] objArr = this.f19519b;
        long[] jArr = this.f19518a;
        if (this.f19521d && objArr[this.f19522e] == obj) {
            return true;
        }
        int i7 = this.f19522e;
        while (i7 != 0) {
            i7--;
            if (jArr[i7] != 0 && objArr[i7] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.m
    /* JADX INFO: renamed from: d */
    public final he keySet() {
        if (this.f19526i == null) {
            this.f19526i = new fh(this);
        }
        return this.f19526i;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.m, com.google.android.libraries.navigation.internal.afb.ez
    /* JADX INFO: renamed from: f */
    public final kx values() {
        if (this.f19527j == null) {
            this.f19527j = new fc(this);
        }
        return this.f19527j;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.eu
    public final Object h(long j7) {
        long j8;
        if (j7 == 0) {
            if (this.f19521d) {
                return this.f19519b[this.f19522e];
            }
            return null;
        }
        long[] jArr = this.f19518a;
        int iG = this.f19520c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr[iG];
        if (j9 == 0) {
            return null;
        }
        if (j7 == j9) {
            return this.f19519b[iG];
        }
        do {
            iG = (iG + 1) & this.f19520c;
            j8 = jArr[iG];
            if (j8 == 0) {
                return null;
            }
        } while (j7 != j8);
        return this.f19519b[iG];
    }

    @Override // com.google.android.libraries.navigation.internal.afb.m, java.util.Map
    public final int hashCode() {
        long j7;
        int i7;
        int iJ = j();
        int i8 = 0;
        int i9 = 0;
        while (iJ != 0) {
            while (true) {
                j7 = this.f19518a[i8];
                i7 = i8 + 1;
                if (j7 != 0) {
                    break;
                }
                i8 = i7;
            }
            Object obj = this.f19519b[i8];
            int iC = com.google.android.libraries.navigation.internal.aew.e.c(j7);
            if (this != obj) {
                iC ^= obj == null ? 0 : System.identityHashCode(obj);
            }
            i9 += iC;
            iJ--;
            i8 = i7;
        }
        if (!this.f19521d) {
            return i9;
        }
        Object obj2 = this.f19519b[this.f19522e];
        return i9 + (obj2 != null ? System.identityHashCode(obj2) : 0);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ez
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afc.hd i() {
        if (this.f19528k == null) {
            this.f19528k = new fk(this);
        }
        return this.f19528k;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.m, java.util.Map
    public final boolean isEmpty() {
        return this.f19525h == 0;
    }

    public final int j() {
        return this.f19521d ? this.f19525h - 1 : this.f19525h;
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final fp clone() {
        try {
            fp fpVar = (fp) super.clone();
            fpVar.f19526i = null;
            fpVar.f19527j = null;
            fpVar.f19528k = null;
            fpVar.f19521d = this.f19521d;
            fpVar.f19518a = (long[]) this.f19518a.clone();
            fpVar.f19519b = (Object[]) this.f19519b.clone();
            return fpVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.m, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    public final Object l(int i7) {
        long j7;
        Object[] objArr = this.f19519b;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f19525h--;
        long[] jArr = this.f19518a;
        loop0: while (true) {
            int i8 = (i7 + 1) & this.f19520c;
            while (true) {
                j7 = jArr[i8];
                if (j7 != 0) {
                    int i9 = this.f19520c;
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
            Object[] objArr2 = this.f19519b;
            objArr2[i7] = objArr2[i8];
            i7 = i8;
        }
        jArr[i7] = 0;
        this.f19519b[i7] = null;
        int i10 = this.f19522e;
        if (i10 > this.f19524g && this.f19525h < this.f19523f / 4 && i10 > 16) {
            n(i10 >> 1);
        }
        return obj;
    }

    public final Object m() {
        this.f19521d = false;
        Object[] objArr = this.f19519b;
        int i7 = this.f19522e;
        Object obj = objArr[i7];
        objArr[i7] = null;
        int i8 = this.f19525h - 1;
        this.f19525h = i8;
        if (i7 > this.f19524g && i8 < this.f19523f / 4 && i7 > 16) {
            n(i7 >> 1);
        }
        return obj;
    }

    protected final void n(int i7) {
        long j7;
        int i8 = i7 + 1;
        long[] jArr = this.f19518a;
        Object[] objArr = this.f19519b;
        long[] jArr2 = new long[i8];
        Object[] objArr2 = new Object[i8];
        int i9 = this.f19522e;
        int iJ = j();
        while (true) {
            int i10 = i7 - 1;
            if (iJ == 0) {
                objArr2[i7] = objArr[this.f19522e];
                this.f19522e = i7;
                this.f19520c = i10;
                this.f19523f = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
                this.f19518a = jArr2;
                this.f19519b = objArr2;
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
            objArr2[iG] = objArr[i9];
            iJ--;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.m, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19525h + map.size()) / 0.75f))));
        if (iMin > this.f19522e) {
            n(iMin);
        }
        if (map instanceof ez) {
            com.google.android.libraries.navigation.internal.afc.gi giVarA = fb.a((ez) map);
            while (giVarA.hasNext()) {
                fj fjVar = (fj) giVarA.next();
                a(fjVar.a(), fjVar.getValue());
            }
            return;
        }
        int size = map.size();
        Iterator it = map.entrySet().iterator();
        while (size != 0) {
            size--;
            Map.Entry entry = (Map.Entry) it.next();
            et.b(this, (Long) entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.l, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19525h;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.m, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }
}
