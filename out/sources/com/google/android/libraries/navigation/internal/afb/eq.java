package com.google.android.libraries.navigation.internal.afb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class eq extends j implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient long[] f19477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient Object[] f19478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient int f19479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient boolean f19480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient int f19482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final transient int f19483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f19484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected transient dz f19485i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient he f19486j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient com.google.android.libraries.navigation.internal.afc.gf f19487k;

    public eq() {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(16, 0.75f);
        this.f19481e = iA;
        this.f19483g = iA;
        this.f19479c = iA - 1;
        this.f19482f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i7 = iA + 1;
        this.f19477a = new long[i7];
        this.f19478b = new Object[i7];
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        int i8;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19484h, 0.75f);
        this.f19481e = iA;
        this.f19482f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19479c = iA - 1;
        int i9 = iA + 1;
        long[] jArr = new long[i9];
        this.f19477a = jArr;
        Object[] objArr = new Object[i9];
        this.f19478b = objArr;
        int i10 = this.f19484h;
        while (true) {
            int i11 = i10 - 1;
            if (i10 == 0) {
                return;
            }
            long j7 = objectInputStream.readLong();
            Object object = objectInputStream.readObject();
            if (j7 == 0) {
                i8 = this.f19481e;
                this.f19480d = true;
            } else {
                int i12 = this.f19479c;
                int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(j7);
                while (true) {
                    i7 = i12 & iG;
                    if (jArr[i7] == 0) {
                        break;
                    }
                    i12 = i7 + 1;
                    iG = this.f19479c;
                }
                i8 = i7;
            }
            jArr[i8] = j7;
            objArr[i8] = object;
            i10 = i11;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        long[] jArr = this.f19477a;
        Object[] objArr = this.f19478b;
        ee eeVar = new ee(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19484h; i7 != 0; i7--) {
            int iB = eeVar.b();
            objectOutputStream.writeLong(jArr[iB]);
            objectOutputStream.writeObject(objArr[iB]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.afb.di
    public final Object a(long j7, Object obj) {
        int i7;
        if (j7 == 0) {
            i7 = this.f19480d ? this.f19481e : -(this.f19481e + 1);
        } else {
            long[] jArr = this.f19477a;
            int iG = this.f19479c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
            long j8 = jArr[iG];
            if (j8 != 0) {
                if (j7 != j8) {
                    while (true) {
                        iG = (iG + 1) & this.f19479c;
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
            Object[] objArr = this.f19478b;
            Object obj2 = objArr[i7];
            objArr[i7] = obj;
            return obj2;
        }
        int i8 = (-i7) - 1;
        if (i8 == this.f19481e) {
            this.f19480d = true;
        }
        this.f19477a[i8] = j7;
        this.f19478b[i8] = obj;
        int i9 = this.f19484h;
        this.f19484h = i9 + 1;
        if (i9 < this.f19482f) {
            return null;
        }
        n(com.google.android.libraries.navigation.internal.aew.e.a(i9 + 2, 0.75f));
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.di
    public final Object aN(long j7) {
        long j8;
        if (j7 == 0) {
            if (this.f19480d) {
                return this.f19478b[this.f19481e];
            }
            return null;
        }
        long[] jArr = this.f19477a;
        int iG = this.f19479c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr[iG];
        if (j9 == 0) {
            return null;
        }
        if (j7 == j9) {
            return this.f19478b[iG];
        }
        do {
            iG = (iG + 1) & this.f19479c;
            j8 = jArr[iG];
            if (j8 == 0) {
                return null;
            }
        } while (j7 != j8);
        return this.f19478b[iG];
    }

    @Override // com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.afb.di
    public final Object b(long j7) {
        long j8;
        if (j7 == 0) {
            if (this.f19480d) {
                return m();
            }
            return null;
        }
        long[] jArr = this.f19477a;
        int iG = this.f19479c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr[iG];
        if (j9 == 0) {
            return null;
        }
        if (j7 == j9) {
            return j(iG);
        }
        do {
            iG = (iG + 1) & this.f19479c;
            j8 = jArr[iG];
            if (j8 == 0) {
                return null;
            }
        } while (j7 != j8);
        return j(iG);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.afb.di
    public final boolean c(long j7) {
        long j8;
        if (j7 == 0) {
            return this.f19480d;
        }
        long[] jArr = this.f19477a;
        int iG = this.f19479c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
        long j9 = jArr[iG];
        if (j9 == 0) {
            return false;
        }
        if (j7 != j9) {
            do {
                iG = (iG + 1) & this.f19479c;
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
        if (this.f19484h == 0) {
            return;
        }
        this.f19484h = 0;
        this.f19480d = false;
        Arrays.fill(this.f19477a, 0L);
        Arrays.fill(this.f19478b, (Object) null);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final boolean containsValue(Object obj) {
        Object[] objArr = this.f19478b;
        long[] jArr = this.f19477a;
        if (this.f19480d && Objects.equals(objArr[this.f19481e], obj)) {
            return true;
        }
        int i7 = this.f19481e;
        while (i7 != 0) {
            i7--;
            if (jArr[i7] != 0 && Objects.equals(objArr[i7], obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, com.google.android.libraries.navigation.internal.afb.ea
    /* JADX INFO: renamed from: d */
    public final he keySet() {
        if (this.f19486j == null) {
            this.f19486j = new ei(this);
        }
        return this.f19486j;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, com.google.android.libraries.navigation.internal.afb.ea
    /* JADX INFO: renamed from: e */
    public final com.google.android.libraries.navigation.internal.afc.gf values() {
        if (this.f19487k == null) {
            this.f19487k = new ed(this);
        }
        return this.f19487k;
    }

    public final int h() {
        return this.f19480d ? this.f19484h - 1 : this.f19484h;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final int hashCode() {
        long j7;
        int i7;
        int iH = h();
        int i8 = 0;
        int i9 = 0;
        while (iH != 0) {
            while (true) {
                j7 = this.f19477a[i8];
                i7 = i8 + 1;
                if (j7 != 0) {
                    break;
                }
                i8 = i7;
            }
            Object obj = this.f19478b[i8];
            int iC = com.google.android.libraries.navigation.internal.aew.e.c(j7);
            if (this != obj) {
                iC ^= obj == null ? 0 : obj.hashCode();
            }
            i9 += iC;
            iH--;
            i8 = i7;
        }
        if (!this.f19480d) {
            return i9;
        }
        Object obj2 = this.f19478b[this.f19481e];
        return i9 + (obj2 != null ? obj2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final eq clone() {
        try {
            eq eqVar = (eq) super.clone();
            eqVar.f19486j = null;
            eqVar.f19487k = null;
            eqVar.f19485i = null;
            eqVar.f19480d = this.f19480d;
            eqVar.f19477a = (long[]) this.f19477a.clone();
            eqVar.f19478b = (Object[]) this.f19478b.clone();
            return eqVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final boolean isEmpty() {
        return this.f19484h == 0;
    }

    public final Object j(int i7) {
        long j7;
        Object[] objArr = this.f19478b;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f19484h--;
        long[] jArr = this.f19477a;
        loop0: while (true) {
            int i8 = (i7 + 1) & this.f19479c;
            while (true) {
                j7 = jArr[i8];
                if (j7 != 0) {
                    int i9 = this.f19479c;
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
            Object[] objArr2 = this.f19478b;
            objArr2[i7] = objArr2[i8];
            i7 = i8;
        }
        jArr[i7] = 0;
        this.f19478b[i7] = null;
        int i10 = this.f19481e;
        if (i10 > this.f19483g && this.f19484h < this.f19482f / 4 && i10 > 16) {
            n(i10 >> 1);
        }
        return obj;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ea
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afc.hd l() {
        if (this.f19485i == null) {
            this.f19485i = new el(this);
        }
        return this.f19485i;
    }

    public final Object m() {
        this.f19480d = false;
        Object[] objArr = this.f19478b;
        int i7 = this.f19481e;
        Object obj = objArr[i7];
        objArr[i7] = null;
        int i8 = this.f19484h - 1;
        this.f19484h = i8;
        if (i7 > this.f19483g && i8 < this.f19482f / 4 && i7 > 16) {
            n(i7 >> 1);
        }
        return obj;
    }

    protected final void n(int i7) {
        long j7;
        int i8 = i7 + 1;
        long[] jArr = this.f19477a;
        Object[] objArr = this.f19478b;
        long[] jArr2 = new long[i8];
        Object[] objArr2 = new Object[i8];
        int i9 = this.f19481e;
        int iH = h();
        while (true) {
            int i10 = i7 - 1;
            if (iH == 0) {
                objArr2[i7] = objArr[this.f19481e];
                this.f19481e = i7;
                this.f19479c = i10;
                this.f19482f = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
                this.f19477a = jArr2;
                this.f19478b = objArr2;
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
            iH--;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19484h + map.size()) / 0.75f))));
        if (iMin > this.f19481e) {
            n(iMin);
        }
        super.putAll(map);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19484h;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.j, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }
}
