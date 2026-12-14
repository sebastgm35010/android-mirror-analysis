package com.google.android.libraries.navigation.internal.afc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class du extends h implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient Object[] f19762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient long[] f19763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient int f19764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient boolean f19765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient int f19766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected transient int f19767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final transient int f19768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f19769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient dd f19770j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient hd f19771k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected transient com.google.android.libraries.navigation.internal.afb.gf f19772l;

    public du() {
        this(16);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19769i, 0.75f);
        this.f19766f = iA;
        this.f19767g = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19764d = iA - 1;
        int i8 = iA + 1;
        Object[] objArr = new Object[i8];
        this.f19762b = objArr;
        long[] jArr = new long[i8];
        this.f19763c = jArr;
        int i9 = this.f19769i;
        while (true) {
            int i10 = i9 - 1;
            if (i9 == 0) {
                return;
            }
            Object object = objectInputStream.readObject();
            long j7 = objectInputStream.readLong();
            if (object == null) {
                i7 = this.f19766f;
                this.f19765e = true;
            } else {
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(object.hashCode());
                int i11 = this.f19764d;
                while (true) {
                    i7 = iE & i11;
                    if (objArr[i7] != null) {
                        iE = i7 + 1;
                        i11 = this.f19764d;
                    }
                }
            }
            objArr[i7] = object;
            jArr[i7] = j7;
            i9 = i10;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object[] objArr = this.f19762b;
        long[] jArr = this.f19763c;
        di diVar = new di(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19769i; i7 != 0; i7--) {
            int iB = diVar.b();
            objectOutputStream.writeObject(objArr[iB]);
            objectOutputStream.writeLong(jArr[iB]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.f, com.google.android.libraries.navigation.internal.afc.cw
    public final long b(Object obj, long j7) {
        int i7;
        if (obj == null) {
            i7 = this.f19765e ? this.f19766f : -(this.f19766f + 1);
        } else {
            Object[] objArr = this.f19762b;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19764d;
            Object obj2 = objArr[iE];
            if (obj2 != null) {
                if (!obj.equals(obj2)) {
                    while (true) {
                        iE = (iE + 1) & this.f19764d;
                        Object obj3 = objArr[iE];
                        if (obj3 == null) {
                            i7 = -(iE + 1);
                        } else if (obj.equals(obj3)) {
                        }
                    }
                }
                i7 = iE;
            } else {
                i7 = -(iE + 1);
            }
        }
        if (i7 >= 0) {
            long[] jArr = this.f19763c;
            long j8 = jArr[i7];
            jArr[i7] = j7;
            return j8;
        }
        int i8 = (-i7) - 1;
        if (i8 == this.f19766f) {
            this.f19765e = true;
        }
        this.f19762b[i8] = obj;
        this.f19763c[i8] = j7;
        int i9 = this.f19769i;
        this.f19769i = i9 + 1;
        if (i9 >= this.f19767g) {
            v(com.google.android.libraries.navigation.internal.aew.e.a(i9 + 2, 0.75f));
        }
        return this.f19828a;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.f, com.google.android.libraries.navigation.internal.afc.cw
    public final long c(Object obj) {
        Object obj2;
        if (obj != null) {
            Object[] objArr = this.f19762b;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19764d;
            Object obj3 = objArr[iE];
            if (obj3 != null) {
                if (obj.equals(obj3)) {
                    return r(iE);
                }
                do {
                    iE = (iE + 1) & this.f19764d;
                    obj2 = objArr[iE];
                    if (obj2 != null) {
                    }
                } while (!obj.equals(obj2));
                return r(iE);
            }
        } else if (this.f19765e) {
            return s();
        }
        return this.f19828a;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h, java.util.Map
    public final void clear() {
        if (this.f19769i == 0) {
            return;
        }
        this.f19769i = 0;
        this.f19765e = false;
        Arrays.fill(this.f19762b, (Object) null);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h, com.google.android.libraries.navigation.internal.afc.f, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.f19765e;
        }
        Object[] objArr = this.f19762b;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19764d;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (!obj.equals(obj3)) {
            do {
                iE = (iE + 1) & this.f19764d;
                obj2 = objArr[iE];
                if (obj2 == null) {
                    return false;
                }
            } while (!obj.equals(obj2));
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h
    /* JADX INFO: renamed from: e */
    public final com.google.android.libraries.navigation.internal.afb.gf values() {
        if (this.f19772l == null) {
            this.f19772l = new dh(this);
        }
        return this.f19772l;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h
    /* JADX INFO: renamed from: g */
    public final hd keySet() {
        if (this.f19771k == null) {
            this.f19771k = new dm(this);
        }
        return this.f19771k;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h, java.util.Map
    public final int hashCode() {
        Object obj;
        int i7;
        int iP = p();
        int i8 = 0;
        int i9 = 0;
        int iC = 0;
        while (iP != 0) {
            while (true) {
                obj = this.f19762b[i8];
                i7 = i8 + 1;
                if (obj != null) {
                    break;
                }
                i8 = i7;
            }
            if (this != obj) {
                iC = obj.hashCode();
            }
            iP--;
            iC ^= com.google.android.libraries.navigation.internal.aew.e.c(this.f19763c[i8]);
            i9 += iC;
            i8 = i7;
        }
        return this.f19765e ? i9 + com.google.android.libraries.navigation.internal.aew.e.c(this.f19763c[this.f19766f]) : i9;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h, java.util.Map
    public final boolean isEmpty() {
        return this.f19769i == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h, com.google.android.libraries.navigation.internal.afc.de
    public final boolean m(long j7) {
        long[] jArr = this.f19763c;
        Object[] objArr = this.f19762b;
        if (this.f19765e && jArr[this.f19766f] == j7) {
            return true;
        }
        int i7 = this.f19766f;
        while (i7 != 0) {
            i7--;
            if (objArr[i7] != null && jArr[i7] == j7) {
                return true;
            }
        }
        return false;
    }

    public final int p() {
        return this.f19765e ? this.f19769i - 1 : this.f19769i;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19769i + map.size()) / 0.75f))));
        if (iMin > this.f19766f) {
            v(iMin);
        }
        super.putAll(map);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.cw
    public final long q(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.f19765e ? this.f19763c[this.f19766f] : this.f19828a;
        }
        Object[] objArr = this.f19762b;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19764d;
        Object obj3 = objArr[iE];
        if (obj3 != null) {
            if (obj.equals(obj3)) {
                return this.f19763c[iE];
            }
            do {
                iE = (iE + 1) & this.f19764d;
                obj2 = objArr[iE];
                if (obj2 != null) {
                }
            } while (!obj.equals(obj2));
            return this.f19763c[iE];
        }
        return this.f19828a;
    }

    public final long r(int i7) {
        Object obj;
        long j7 = this.f19763c[i7];
        this.f19769i--;
        Object[] objArr = this.f19762b;
        loop0: while (true) {
            int i8 = (i7 + 1) & this.f19764d;
            while (true) {
                obj = objArr[i8];
                if (obj != null) {
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                    int i9 = this.f19764d;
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
            objArr[i7] = obj;
            long[] jArr = this.f19763c;
            jArr[i7] = jArr[i8];
            i7 = i8;
        }
        objArr[i7] = null;
        int i11 = this.f19766f;
        if (i11 > this.f19768h && this.f19769i < this.f19767g / 4 && i11 > 16) {
            v(i11 >> 1);
        }
        return j7;
    }

    public final long s() {
        this.f19765e = false;
        Object[] objArr = this.f19762b;
        int i7 = this.f19766f;
        objArr[i7] = null;
        long j7 = this.f19763c[i7];
        int i8 = this.f19769i - 1;
        this.f19769i = i8;
        if (i7 > this.f19768h && i8 < this.f19767g / 4 && i7 > 16) {
            v(i7 >> 1);
        }
        return j7;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.f, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19769i;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.de
    public final /* bridge */ /* synthetic */ hd t() {
        if (this.f19770j == null) {
            this.f19770j = new dp(this);
        }
        return this.f19770j;
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final du clone() {
        try {
            du duVar = (du) super.clone();
            duVar.f19771k = null;
            duVar.f19772l = null;
            duVar.f19770j = null;
            duVar.f19765e = this.f19765e;
            duVar.f19762b = (Object[]) this.f19762b.clone();
            duVar.f19763c = (long[]) this.f19763c.clone();
            return duVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    protected final void v(int i7) {
        Object obj;
        int i8 = i7 + 1;
        Object[] objArr = this.f19762b;
        long[] jArr = this.f19763c;
        Object[] objArr2 = new Object[i8];
        long[] jArr2 = new long[i8];
        int i9 = this.f19766f;
        int iP = p();
        while (true) {
            int i10 = i7 - 1;
            if (iP == 0) {
                jArr2[i7] = jArr[this.f19766f];
                this.f19766f = i7;
                this.f19764d = i10;
                this.f19767g = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
                this.f19762b = objArr2;
                this.f19763c = jArr2;
                return;
            }
            do {
                i9--;
                obj = objArr[i9];
            } while (obj == null);
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & i10;
            if (objArr2[iE] != null) {
                do {
                    iE = (iE + 1) & i10;
                } while (objArr2[iE] != null);
            }
            objArr2[iE] = objArr[i9];
            jArr2[iE] = jArr[i9];
            iP--;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.h, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    public du(int i7) {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(i7, 0.75f);
        this.f19766f = iA;
        this.f19768h = iA;
        this.f19764d = iA - 1;
        this.f19767g = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i8 = iA + 1;
        this.f19762b = new Object[i8];
        this.f19763c = new long[i8];
    }

    public du(Object[] objArr, long[] jArr) {
        this(4);
        for (int i7 = 0; i7 < 4; i7++) {
            b(objArr[i7], jArr[i7]);
        }
    }
}
