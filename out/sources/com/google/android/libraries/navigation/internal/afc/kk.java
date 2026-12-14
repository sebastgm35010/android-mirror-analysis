package com.google.android.libraries.navigation.internal.afc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiFunction;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class kk extends ac implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient Object[] f20067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient Object[] f20068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient int f20069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient boolean f20070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f20071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient int f20072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final transient int f20073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f20074h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected transient lb f20075i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient kx f20076j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient kf f20077k;

    public kk() {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(16, 0.75f);
        this.f20071e = iA;
        this.f20073g = iA;
        this.f20069c = iA - 1;
        this.f20072f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i7 = iA + 1;
        this.f20067a = new Object[i7];
        this.f20068b = new Object[i7];
    }

    private final int j(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.f20070d ? this.f20071e : -(this.f20071e + 1);
        }
        Object[] objArr = this.f20067a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f20069c;
        Object obj3 = objArr[iE];
        if (obj3 != null) {
            if (obj != obj3) {
                do {
                    iE = (iE + 1) & this.f20069c;
                    obj2 = objArr[iE];
                    if (obj2 == null) {
                    }
                } while (obj != obj2);
            }
            return iE;
        }
        return -(iE + 1);
    }

    private final void k(int i7, Object obj, Object obj2) {
        if (i7 == this.f20071e) {
            this.f20070d = true;
        }
        this.f20067a[i7] = obj;
        this.f20068b[i7] = obj2;
        int i8 = this.f20074h;
        this.f20074h = i8 + 1;
        if (i8 >= this.f20072f) {
            i(com.google.android.libraries.navigation.internal.aew.e.a(i8 + 2, 0.75f));
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f20074h, 0.75f);
        this.f20071e = iA;
        this.f20072f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f20069c = iA - 1;
        int i8 = iA + 1;
        Object[] objArr = new Object[i8];
        this.f20067a = objArr;
        Object[] objArr2 = new Object[i8];
        this.f20068b = objArr2;
        int i9 = this.f20074h;
        while (true) {
            int i10 = i9 - 1;
            if (i9 == 0) {
                return;
            }
            Object object = objectInputStream.readObject();
            Object object2 = objectInputStream.readObject();
            if (object == null) {
                i7 = this.f20071e;
                this.f20070d = true;
            } else {
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(object));
                int i11 = this.f20069c;
                while (true) {
                    i7 = iE & i11;
                    if (objArr[i7] != null) {
                        iE = i7 + 1;
                        i11 = this.f20069c;
                    }
                }
            }
            objArr[i7] = object;
            objArr2[i7] = object2;
            i9 = i10;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object[] objArr = this.f20067a;
        Object[] objArr2 = this.f20068b;
        jy jyVar = new jy(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f20074h; i7 != 0; i7--) {
            int iB = jyVar.b();
            objectOutputStream.writeObject(objArr[iB]);
            objectOutputStream.writeObject(objArr2[iB]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac
    /* JADX INFO: renamed from: b */
    public final kx values() {
        if (this.f20076j == null) {
            this.f20076j = new jx(this);
        }
        return this.f20076j;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac
    /* JADX INFO: renamed from: c */
    public final lb keySet() {
        if (this.f20075i == null) {
            this.f20075i = new kc(this);
        }
        return this.f20075i;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, java.util.Map
    public final void clear() {
        if (this.f20074h == 0) {
            return;
        }
        this.f20074h = 0;
        this.f20070d = false;
        Arrays.fill(this.f20067a, (Object) null);
        Arrays.fill(this.f20068b, (Object) null);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        Objects.requireNonNull(biFunction);
        int iJ = j(obj);
        Object objApply = biFunction.apply(obj, iJ >= 0 ? this.f20068b[iJ] : null);
        if (objApply == null) {
            if (iJ >= 0) {
                if (obj == null) {
                    h();
                } else {
                    g(iJ);
                }
            }
            return null;
        }
        if (iJ < 0) {
            k((-iJ) - 1, obj, objApply);
            return objApply;
        }
        this.f20068b[iJ] = objApply;
        return objApply;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        Object obj2;
        Objects.requireNonNull(biFunction);
        int iJ = j(obj);
        if (iJ < 0 || (obj2 = this.f20068b[iJ]) == null) {
            return null;
        }
        Object objApply = biFunction.apply(obj, obj2);
        if (objApply != null) {
            this.f20068b[iJ] = objApply;
            return objApply;
        }
        if (obj == null) {
            h();
            return null;
        }
        g(iJ);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, com.google.android.libraries.navigation.internal.afc.ab, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.f20070d;
        }
        Object[] objArr = this.f20067a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f20069c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (obj != obj3) {
            do {
                iE = (iE + 1) & this.f20069c;
                obj2 = objArr[iE];
                if (obj2 == null) {
                    return false;
                }
            } while (obj != obj2);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, java.util.Map
    public final boolean containsValue(Object obj) {
        Object[] objArr = this.f20068b;
        Object[] objArr2 = this.f20067a;
        if (this.f20070d && objArr[this.f20071e] == obj) {
            return true;
        }
        int i7 = this.f20071e;
        while (i7 != 0) {
            i7--;
            if (objArr2[i7] != null && objArr[i7] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ju
    public final /* bridge */ /* synthetic */ hd d() {
        if (this.f20077k == null) {
            this.f20077k = new kf(this);
        }
        return this.f20077k;
    }

    public final int e() {
        return this.f20070d ? this.f20074h - 1 : this.f20074h;
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final kk clone() {
        try {
            kk kkVar = (kk) super.clone();
            kkVar.f20075i = null;
            kkVar.f20076j = null;
            kkVar.f20077k = null;
            kkVar.f20070d = this.f20070d;
            kkVar.f20067a = (Object[]) this.f20067a.clone();
            kkVar.f20068b = (Object[]) this.f20068b.clone();
            return kkVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public final Object g(int i7) {
        Object obj;
        Object[] objArr = this.f20068b;
        Object obj2 = objArr[i7];
        objArr[i7] = null;
        this.f20074h--;
        Object[] objArr2 = this.f20067a;
        loop0: while (true) {
            int i8 = (i7 + 1) & this.f20069c;
            while (true) {
                obj = objArr2[i8];
                if (obj != null) {
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj));
                    int i9 = this.f20069c;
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
            objArr2[i7] = obj;
            Object[] objArr3 = this.f20068b;
            objArr3[i7] = objArr3[i8];
            i7 = i8;
        }
        objArr2[i7] = null;
        this.f20068b[i7] = null;
        int i11 = this.f20071e;
        if (i11 > this.f20073g && this.f20074h < this.f20072f / 4 && i11 > 16) {
            i(i11 >> 1);
        }
        return obj2;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.jp, com.google.android.libraries.navigation.internal.aew.d
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            if (this.f20070d) {
                return this.f20068b[this.f20071e];
            }
            return null;
        }
        Object[] objArr = this.f20067a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f20069c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return null;
        }
        if (obj == obj3) {
            return this.f20068b[iE];
        }
        do {
            iE = (iE + 1) & this.f20069c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return null;
            }
        } while (obj != obj2);
        return this.f20068b[iE];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3;
        if (obj != null) {
            Object[] objArr = this.f20067a;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f20069c;
            Object obj4 = objArr[iE];
            if (obj4 != null) {
                if (obj == obj4) {
                    return this.f20068b[iE];
                }
                do {
                    iE = (iE + 1) & this.f20069c;
                    obj3 = objArr[iE];
                    if (obj3 != null) {
                    }
                } while (obj != obj3);
                return this.f20068b[iE];
            }
        } else if (this.f20070d) {
            return this.f20068b[this.f20071e];
        }
        return obj2;
    }

    public final Object h() {
        this.f20070d = false;
        Object[] objArr = this.f20067a;
        int i7 = this.f20071e;
        objArr[i7] = null;
        Object[] objArr2 = this.f20068b;
        Object obj = objArr2[i7];
        objArr2[i7] = null;
        int i8 = this.f20074h - 1;
        this.f20074h = i8;
        if (i7 > this.f20073g && i8 < this.f20072f / 4 && i7 > 16) {
            i(i7 >> 1);
        }
        return obj;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, java.util.Map
    public final int hashCode() {
        Object obj;
        int i7;
        int iE = e();
        int i8 = 0;
        int i9 = 0;
        int iIdentityHashCode = 0;
        while (iE != 0) {
            while (true) {
                obj = this.f20067a[i8];
                i7 = i8 + 1;
                if (obj != null) {
                    break;
                }
                i8 = i7;
            }
            if (this != obj) {
                iIdentityHashCode = System.identityHashCode(obj);
            }
            Object obj2 = this.f20068b[i8];
            if (this != obj2) {
                iIdentityHashCode = (obj2 == null ? 0 : System.identityHashCode(obj2)) ^ iIdentityHashCode;
            }
            i9 += iIdentityHashCode;
            iE--;
            i8 = i7;
        }
        if (!this.f20070d) {
            return i9;
        }
        Object obj3 = this.f20068b[this.f20071e];
        return i9 + (obj3 != null ? System.identityHashCode(obj3) : 0);
    }

    protected final void i(int i7) {
        Object obj;
        int i8 = i7 + 1;
        Object[] objArr = this.f20067a;
        Object[] objArr2 = this.f20068b;
        Object[] objArr3 = new Object[i8];
        Object[] objArr4 = new Object[i8];
        int i9 = this.f20071e;
        int iE = e();
        while (true) {
            int i10 = i7 - 1;
            if (iE == 0) {
                objArr4[i7] = objArr2[this.f20071e];
                this.f20071e = i7;
                this.f20069c = i10;
                this.f20072f = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
                this.f20067a = objArr3;
                this.f20068b = objArr4;
                return;
            }
            do {
                i9--;
                obj = objArr[i9];
            } while (obj == null);
            int iE2 = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & i10;
            if (objArr3[iE2] != null) {
                do {
                    iE2 = (iE2 + 1) & i10;
                } while (objArr3[iE2] != null);
            }
            objArr3[iE2] = objArr[i9];
            objArr4[iE2] = objArr2[i9];
            iE--;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, java.util.Map
    public final boolean isEmpty() {
        return this.f20074h == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        Object obj3;
        Objects.requireNonNull(biFunction);
        Objects.requireNonNull(obj2);
        int iJ = j(obj);
        if (iJ < 0 || (obj3 = this.f20068b[iJ]) == null) {
            if (iJ < 0) {
                k((-iJ) - 1, obj, obj2);
            } else {
                this.f20068b[iJ] = obj2;
            }
            return obj2;
        }
        Object objApply = biFunction.apply(obj3, obj2);
        if (objApply != null) {
            this.f20068b[iJ] = objApply;
            return objApply;
        }
        if (obj == null) {
            h();
            return null;
        }
        g(iJ);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, com.google.android.libraries.navigation.internal.afc.ju, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int iJ = j(obj);
        if (iJ < 0) {
            k((-iJ) - 1, obj, obj2);
            return null;
        }
        Object[] objArr = this.f20068b;
        Object obj3 = objArr[iJ];
        objArr[iJ] = obj2;
        return obj3;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f20074h + map.size()) / 0.75f))));
        if (iMin > this.f20071e) {
            i(iMin);
        }
        if (map instanceof ju) {
            gi giVarA = jw.a((ju) map);
            while (giVarA.hasNext()) {
                ke keVar = (ke) giVarA.next();
                put(keVar.getKey(), keVar.getValue());
            }
            return;
        }
        int size = map.size();
        Iterator it = map.entrySet().iterator();
        while (size != 0) {
            size--;
            Map.Entry entry = (Map.Entry) it.next();
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        int iJ = j(obj);
        if (iJ >= 0) {
            return this.f20068b[iJ];
        }
        k((-iJ) - 1, obj, obj2);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, com.google.android.libraries.navigation.internal.afc.ju, java.util.Map
    public final Object remove(Object obj) {
        Object obj2;
        if (obj == null) {
            if (this.f20070d) {
                return h();
            }
            return null;
        }
        Object[] objArr = this.f20067a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f20069c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return null;
        }
        if (obj == obj3) {
            return g(iE);
        }
        do {
            iE = (iE + 1) & this.f20069c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return null;
            }
        } while (obj != obj2);
        return g(iE);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, java.util.Map
    public final Object replace(Object obj, Object obj2) {
        int iJ = j(obj);
        if (iJ < 0) {
            return null;
        }
        Object[] objArr = this.f20068b;
        Object obj3 = objArr[iJ];
        objArr[iJ] = obj2;
        return obj3;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ab, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f20074h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iJ = j(obj);
        if (iJ < 0) {
            return false;
        }
        Object[] objArr = this.f20068b;
        if (obj2 != objArr[iJ]) {
            return false;
        }
        objArr[iJ] = obj3;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ac, java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        if (obj == null) {
            if (!this.f20070d || obj2 != this.f20068b[this.f20071e]) {
                return false;
            }
            h();
            return true;
        }
        Object[] objArr = this.f20067a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f20069c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (obj == obj3 && obj2 == this.f20068b[iE]) {
            g(iE);
            return true;
        }
        while (true) {
            iE = (iE + 1) & this.f20069c;
            Object obj4 = objArr[iE];
            if (obj4 == null) {
                return false;
            }
            if (obj == obj4 && obj2 == this.f20068b[iE]) {
                g(iE);
                return true;
            }
        }
    }
}
