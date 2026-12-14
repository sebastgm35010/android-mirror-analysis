package com.google.android.libraries.navigation.internal.afc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiFunction;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class fo extends k implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient Object[] f19856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient Object[] f19857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient int f19858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient boolean f19859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient int f19861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final transient int f19862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected transient ex f19864i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient hd f19865j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient gf f19866k;

    public fo() {
        this(16);
    }

    private final int j(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.f19859d ? this.f19860e : -(this.f19860e + 1);
        }
        Object[] objArr = this.f19856a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19858c;
        Object obj3 = objArr[iE];
        if (obj3 != null) {
            if (!obj.equals(obj3)) {
                do {
                    iE = (iE + 1) & this.f19858c;
                    obj2 = objArr[iE];
                    if (obj2 == null) {
                    }
                } while (!obj.equals(obj2));
            }
            return iE;
        }
        return -(iE + 1);
    }

    private final void k(int i7, Object obj, Object obj2) {
        if (i7 == this.f19860e) {
            this.f19859d = true;
        }
        this.f19856a[i7] = obj;
        this.f19857b[i7] = obj2;
        int i8 = this.f19863h;
        this.f19863h = i8 + 1;
        if (i8 >= this.f19861f) {
            i(com.google.android.libraries.navigation.internal.aew.e.a(i8 + 2, 0.75f));
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19863h, 0.75f);
        this.f19860e = iA;
        this.f19861f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19858c = iA - 1;
        int i8 = iA + 1;
        Object[] objArr = new Object[i8];
        this.f19856a = objArr;
        Object[] objArr2 = new Object[i8];
        this.f19857b = objArr2;
        int i9 = this.f19863h;
        while (true) {
            int i10 = i9 - 1;
            if (i9 == 0) {
                return;
            }
            Object object = objectInputStream.readObject();
            Object object2 = objectInputStream.readObject();
            if (object == null) {
                i7 = this.f19860e;
                this.f19859d = true;
            } else {
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(object.hashCode());
                int i11 = this.f19858c;
                while (true) {
                    i7 = iE & i11;
                    if (objArr[i7] != null) {
                        iE = i7 + 1;
                        i11 = this.f19858c;
                    }
                }
            }
            objArr[i7] = object;
            objArr2[i7] = object2;
            i9 = i10;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object[] objArr = this.f19856a;
        Object[] objArr2 = this.f19857b;
        fc fcVar = new fc(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19863h; i7 != 0; i7--) {
            int iB = fcVar.b();
            objectOutputStream.writeObject(objArr[iB]);
            objectOutputStream.writeObject(objArr2[iB]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k
    /* JADX INFO: renamed from: a */
    public final gf values() {
        if (this.f19866k == null) {
            this.f19866k = new fb(this);
        }
        return this.f19866k;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k
    /* JADX INFO: renamed from: c */
    public final hd keySet() {
        if (this.f19865j == null) {
            this.f19865j = new fg(this);
        }
        return this.f19865j;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, com.google.android.libraries.navigation.internal.afc.ey, java.util.Map
    public final void clear() {
        if (this.f19863h == 0) {
            return;
        }
        this.f19863h = 0;
        this.f19859d = false;
        Arrays.fill(this.f19856a, (Object) null);
        Arrays.fill(this.f19857b, (Object) null);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        Objects.requireNonNull(biFunction);
        int iJ = j(obj);
        Object objApply = biFunction.apply(obj, iJ >= 0 ? this.f19857b[iJ] : null);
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
        this.f19857b[iJ] = objApply;
        return objApply;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        Object obj2;
        Objects.requireNonNull(biFunction);
        int iJ = j(obj);
        if (iJ < 0 || (obj2 = this.f19857b[iJ]) == null) {
            return null;
        }
        Object objApply = biFunction.apply(obj, obj2);
        if (objApply != null) {
            this.f19857b[iJ] = objApply;
            return objApply;
        }
        if (obj == null) {
            h();
            return null;
        }
        g(iJ);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, com.google.android.libraries.navigation.internal.afc.i, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.f19859d;
        }
        Object[] objArr = this.f19856a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19858c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (!obj.equals(obj3)) {
            do {
                iE = (iE + 1) & this.f19858c;
                obj2 = objArr[iE];
                if (obj2 == null) {
                    return false;
                }
            } while (!obj.equals(obj2));
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final boolean containsValue(Object obj) {
        Object[] objArr = this.f19857b;
        Object[] objArr2 = this.f19856a;
        if (this.f19859d && Objects.equals(objArr[this.f19860e], obj)) {
            return true;
        }
        int i7 = this.f19860e;
        while (i7 != 0) {
            i7--;
            if (objArr2[i7] != null && Objects.equals(objArr[i7], obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ey
    public final /* bridge */ /* synthetic */ hd d() {
        if (this.f19864i == null) {
            this.f19864i = new fj(this);
        }
        return this.f19864i;
    }

    public final int e() {
        return this.f19859d ? this.f19863h - 1 : this.f19863h;
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final fo clone() {
        try {
            fo foVar = (fo) super.clone();
            foVar.f19865j = null;
            foVar.f19866k = null;
            foVar.f19864i = null;
            foVar.f19859d = this.f19859d;
            foVar.f19856a = (Object[]) this.f19856a.clone();
            foVar.f19857b = (Object[]) this.f19857b.clone();
            return foVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public final Object g(int i7) {
        Object obj;
        Object[] objArr = this.f19857b;
        Object obj2 = objArr[i7];
        objArr[i7] = null;
        this.f19863h--;
        Object[] objArr2 = this.f19856a;
        loop0: while (true) {
            int i8 = (i7 + 1) & this.f19858c;
            while (true) {
                obj = objArr2[i8];
                if (obj != null) {
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                    int i9 = this.f19858c;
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
            Object[] objArr3 = this.f19857b;
            objArr3[i7] = objArr3[i8];
            i7 = i8;
        }
        objArr2[i7] = null;
        this.f19857b[i7] = null;
        int i11 = this.f19860e;
        if (i11 > this.f19862g && this.f19863h < this.f19861f / 4 && i11 > 16) {
            i(i11 >> 1);
        }
        return obj2;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.eh, com.google.android.libraries.navigation.internal.aew.d
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            if (this.f19859d) {
                return this.f19857b[this.f19860e];
            }
            return null;
        }
        Object[] objArr = this.f19856a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19858c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return null;
        }
        if (obj.equals(obj3)) {
            return this.f19857b[iE];
        }
        do {
            iE = (iE + 1) & this.f19858c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return null;
            }
        } while (!obj.equals(obj2));
        return this.f19857b[iE];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3;
        if (obj != null) {
            Object[] objArr = this.f19856a;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19858c;
            Object obj4 = objArr[iE];
            if (obj4 != null) {
                if (obj.equals(obj4)) {
                    return this.f19857b[iE];
                }
                do {
                    iE = (iE + 1) & this.f19858c;
                    obj3 = objArr[iE];
                    if (obj3 != null) {
                    }
                } while (!obj.equals(obj3));
                return this.f19857b[iE];
            }
        } else if (this.f19859d) {
            return this.f19857b[this.f19860e];
        }
        return obj2;
    }

    public final Object h() {
        this.f19859d = false;
        Object[] objArr = this.f19856a;
        int i7 = this.f19860e;
        objArr[i7] = null;
        Object[] objArr2 = this.f19857b;
        Object obj = objArr2[i7];
        objArr2[i7] = null;
        int i8 = this.f19863h - 1;
        this.f19863h = i8;
        if (i7 > this.f19862g && i8 < this.f19861f / 4 && i7 > 16) {
            i(i7 >> 1);
        }
        return obj;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final int hashCode() {
        Object obj;
        int i7;
        int iE = e();
        int i8 = 0;
        int i9 = 0;
        int iHashCode = 0;
        while (iE != 0) {
            while (true) {
                obj = this.f19856a[i8];
                i7 = i8 + 1;
                if (obj != null) {
                    break;
                }
                i8 = i7;
            }
            if (this != obj) {
                iHashCode = obj.hashCode();
            }
            Object obj2 = this.f19857b[i8];
            if (this != obj2) {
                iHashCode = (obj2 == null ? 0 : obj2.hashCode()) ^ iHashCode;
            }
            i9 += iHashCode;
            iE--;
            i8 = i7;
        }
        if (!this.f19859d) {
            return i9;
        }
        Object obj3 = this.f19857b[this.f19860e];
        return i9 + (obj3 != null ? obj3.hashCode() : 0);
    }

    protected final void i(int i7) {
        Object obj;
        int i8 = i7 + 1;
        Object[] objArr = this.f19856a;
        Object[] objArr2 = this.f19857b;
        Object[] objArr3 = new Object[i8];
        Object[] objArr4 = new Object[i8];
        int i9 = this.f19860e;
        int iE = e();
        while (true) {
            int i10 = i7 - 1;
            if (iE == 0) {
                objArr4[i7] = objArr2[this.f19860e];
                this.f19860e = i7;
                this.f19858c = i10;
                this.f19861f = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
                this.f19856a = objArr3;
                this.f19857b = objArr4;
                return;
            }
            do {
                i9--;
                obj = objArr[i9];
            } while (obj == null);
            int iE2 = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & i10;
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

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final boolean isEmpty() {
        return this.f19863h == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        Object obj3;
        Objects.requireNonNull(biFunction);
        Objects.requireNonNull(obj2);
        int iJ = j(obj);
        if (iJ < 0 || (obj3 = this.f19857b[iJ]) == null) {
            if (iJ < 0) {
                k((-iJ) - 1, obj, obj2);
            } else {
                this.f19857b[iJ] = obj2;
            }
            return obj2;
        }
        Object objApply = biFunction.apply(obj3, obj2);
        if (objApply != null) {
            this.f19857b[iJ] = objApply;
            return objApply;
        }
        if (obj == null) {
            h();
            return null;
        }
        g(iJ);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, com.google.android.libraries.navigation.internal.afc.ey, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int iJ = j(obj);
        if (iJ < 0) {
            k((-iJ) - 1, obj, obj2);
            return null;
        }
        Object[] objArr = this.f19857b;
        Object obj3 = objArr[iJ];
        objArr[iJ] = obj2;
        return obj3;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19863h + map.size()) / 0.75f))));
        if (iMin > this.f19860e) {
            i(iMin);
        }
        super.putAll(map);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        int iJ = j(obj);
        if (iJ >= 0) {
            return this.f19857b[iJ];
        }
        k((-iJ) - 1, obj, obj2);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, com.google.android.libraries.navigation.internal.afc.ey, java.util.Map
    public final Object remove(Object obj) {
        Object obj2;
        if (obj == null) {
            if (this.f19859d) {
                return h();
            }
            return null;
        }
        Object[] objArr = this.f19856a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19858c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return null;
        }
        if (obj.equals(obj3)) {
            return g(iE);
        }
        do {
            iE = (iE + 1) & this.f19858c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return null;
            }
        } while (!obj.equals(obj2));
        return g(iE);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final Object replace(Object obj, Object obj2) {
        int iJ = j(obj);
        if (iJ < 0) {
            return null;
        }
        Object[] objArr = this.f19857b;
        Object obj3 = objArr[iJ];
        objArr[iJ] = obj2;
        return obj3;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.i, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19863h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    public fo(int i7) {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(i7, 0.75f);
        this.f19860e = iA;
        this.f19862g = iA;
        this.f19858c = iA - 1;
        this.f19861f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i8 = iA + 1;
        this.f19856a = new Object[i8];
        this.f19857b = new Object[i8];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iJ = j(obj);
        if (iJ < 0 || !Objects.equals(obj2, this.f19857b[iJ])) {
            return false;
        }
        this.f19857b[iJ] = obj3;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.k, java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        if (obj == null) {
            if (!this.f19859d || !Objects.equals(obj2, this.f19857b[this.f19860e])) {
                return false;
            }
            h();
            return true;
        }
        Object[] objArr = this.f19856a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19858c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (obj.equals(obj3) && Objects.equals(obj2, this.f19857b[iE])) {
            g(iE);
            return true;
        }
        while (true) {
            iE = (iE + 1) & this.f19858c;
            Object obj4 = objArr[iE];
            if (obj4 == null) {
                return false;
            }
            if (obj.equals(obj4) && Objects.equals(obj2, this.f19857b[iE])) {
                g(iE);
                return true;
            }
        }
    }
}
