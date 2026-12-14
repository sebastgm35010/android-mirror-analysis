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
public final class jn extends aa implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient Object[] f20027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient Object[] f20028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient int f20029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient boolean f20030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f20031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient int f20032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final transient int f20033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f20034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected transient lb f20035i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient gf f20036j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient ji f20037k;

    public jn() {
        this(16);
    }

    private final int k(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.f20030d ? this.f20031e : -(this.f20031e + 1);
        }
        Object[] objArr = this.f20027a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f20029c;
        Object obj3 = objArr[iE];
        if (obj3 != null) {
            if (obj != obj3) {
                do {
                    iE = (iE + 1) & this.f20029c;
                    obj2 = objArr[iE];
                    if (obj2 == null) {
                    }
                } while (obj != obj2);
            }
            return iE;
        }
        return -(iE + 1);
    }

    private final void l(int i7, Object obj, Object obj2) {
        if (i7 == this.f20031e) {
            this.f20030d = true;
        }
        this.f20027a[i7] = obj;
        this.f20028b[i7] = obj2;
        int i8 = this.f20034h;
        this.f20034h = i8 + 1;
        if (i8 >= this.f20032f) {
            i(com.google.android.libraries.navigation.internal.aew.e.a(i8 + 2, 0.75f));
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f20034h, 0.75f);
        this.f20031e = iA;
        this.f20032f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f20029c = iA - 1;
        int i8 = iA + 1;
        Object[] objArr = new Object[i8];
        this.f20027a = objArr;
        Object[] objArr2 = new Object[i8];
        this.f20028b = objArr2;
        int i9 = this.f20034h;
        while (true) {
            int i10 = i9 - 1;
            if (i9 == 0) {
                return;
            }
            Object object = objectInputStream.readObject();
            Object object2 = objectInputStream.readObject();
            if (object == null) {
                i7 = this.f20031e;
                this.f20030d = true;
            } else {
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(object));
                int i11 = this.f20029c;
                while (true) {
                    i7 = iE & i11;
                    if (objArr[i7] != null) {
                        iE = i7 + 1;
                        i11 = this.f20029c;
                    }
                }
            }
            objArr[i7] = object;
            objArr2[i7] = object2;
            i9 = i10;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object[] objArr = this.f20027a;
        Object[] objArr2 = this.f20028b;
        jb jbVar = new jb(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f20034h; i7 != 0; i7--) {
            int iC = jbVar.c();
            objectOutputStream.writeObject(objArr[iC]);
            objectOutputStream.writeObject(objArr2[iC]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa
    /* JADX INFO: renamed from: a */
    public final gf values() {
        if (this.f20036j == null) {
            this.f20036j = new ja(this);
        }
        return this.f20036j;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa
    /* JADX INFO: renamed from: c */
    public final lb keySet() {
        if (this.f20035i == null) {
            this.f20035i = new jf(this);
        }
        return this.f20035i;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, java.util.Map
    public final void clear() {
        if (this.f20034h == 0) {
            return;
        }
        this.f20034h = 0;
        this.f20030d = false;
        Arrays.fill(this.f20027a, (Object) null);
        Arrays.fill(this.f20028b, (Object) null);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        Objects.requireNonNull(biFunction);
        int iK = k(obj);
        Object objApply = biFunction.apply(obj, iK >= 0 ? this.f20028b[iK] : null);
        if (objApply == null) {
            if (iK >= 0) {
                if (obj == null) {
                    h();
                } else {
                    g(iK);
                }
            }
            return null;
        }
        if (iK < 0) {
            l((-iK) - 1, obj, objApply);
            return objApply;
        }
        this.f20028b[iK] = objApply;
        return objApply;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        Object obj2;
        Objects.requireNonNull(biFunction);
        int iK = k(obj);
        if (iK < 0 || (obj2 = this.f20028b[iK]) == null) {
            return null;
        }
        Object objApply = biFunction.apply(obj, obj2);
        if (objApply != null) {
            this.f20028b[iK] = objApply;
            return objApply;
        }
        if (obj == null) {
            h();
            return null;
        }
        g(iK);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, com.google.android.libraries.navigation.internal.afc.z, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.f20030d;
        }
        Object[] objArr = this.f20027a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f20029c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (obj != obj3) {
            do {
                iE = (iE + 1) & this.f20029c;
                obj2 = objArr[iE];
                if (obj2 == null) {
                    return false;
                }
            } while (obj != obj2);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, java.util.Map
    public final boolean containsValue(Object obj) {
        Object[] objArr = this.f20028b;
        Object[] objArr2 = this.f20027a;
        if (this.f20030d && Objects.equals(objArr[this.f20031e], obj)) {
            return true;
        }
        int i7 = this.f20031e;
        while (i7 != 0) {
            i7--;
            if (objArr2[i7] != null && Objects.equals(objArr[i7], obj)) {
                return true;
            }
        }
        return false;
    }

    public final int e() {
        return this.f20030d ? this.f20034h - 1 : this.f20034h;
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final jn clone() {
        try {
            jn jnVar = (jn) super.clone();
            jnVar.f20035i = null;
            jnVar.f20036j = null;
            jnVar.f20037k = null;
            jnVar.f20030d = this.f20030d;
            jnVar.f20027a = (Object[]) this.f20027a.clone();
            jnVar.f20028b = (Object[]) this.f20028b.clone();
            return jnVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public final Object g(int i7) {
        Object obj;
        Object[] objArr = this.f20028b;
        Object obj2 = objArr[i7];
        objArr[i7] = null;
        this.f20034h--;
        Object[] objArr2 = this.f20027a;
        loop0: while (true) {
            int i8 = (i7 + 1) & this.f20029c;
            while (true) {
                obj = objArr2[i8];
                if (obj != null) {
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj));
                    int i9 = this.f20029c;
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
            Object[] objArr3 = this.f20028b;
            objArr3[i7] = objArr3[i8];
            i7 = i8;
        }
        objArr2[i7] = null;
        this.f20028b[i7] = null;
        int i11 = this.f20031e;
        if (i11 > this.f20033g && this.f20034h < this.f20032f / 4 && i11 > 16) {
            i(i11 >> 1);
        }
        return obj2;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.is, com.google.android.libraries.navigation.internal.aew.d
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            if (this.f20030d) {
                return this.f20028b[this.f20031e];
            }
            return null;
        }
        Object[] objArr = this.f20027a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f20029c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return null;
        }
        if (obj == obj3) {
            return this.f20028b[iE];
        }
        do {
            iE = (iE + 1) & this.f20029c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return null;
            }
        } while (obj != obj2);
        return this.f20028b[iE];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3;
        if (obj != null) {
            Object[] objArr = this.f20027a;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f20029c;
            Object obj4 = objArr[iE];
            if (obj4 != null) {
                if (obj == obj4) {
                    return this.f20028b[iE];
                }
                do {
                    iE = (iE + 1) & this.f20029c;
                    obj3 = objArr[iE];
                    if (obj3 != null) {
                    }
                } while (obj != obj3);
                return this.f20028b[iE];
            }
        } else if (this.f20030d) {
            return this.f20028b[this.f20031e];
        }
        return obj2;
    }

    public final Object h() {
        this.f20030d = false;
        Object[] objArr = this.f20027a;
        int i7 = this.f20031e;
        objArr[i7] = null;
        Object[] objArr2 = this.f20028b;
        Object obj = objArr2[i7];
        objArr2[i7] = null;
        int i8 = this.f20034h - 1;
        this.f20034h = i8;
        if (i7 > this.f20033g && i8 < this.f20032f / 4 && i7 > 16) {
            i(i7 >> 1);
        }
        return obj;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, java.util.Map
    public final int hashCode() {
        Object obj;
        int i7;
        int iE = e();
        int i8 = 0;
        int i9 = 0;
        int iHashCode = 0;
        while (iE != 0) {
            while (true) {
                obj = this.f20027a[i8];
                i7 = i8 + 1;
                if (obj != null) {
                    break;
                }
                i8 = i7;
            }
            if (this != obj) {
                iHashCode = System.identityHashCode(obj);
            }
            Object obj2 = this.f20028b[i8];
            if (this != obj2) {
                iHashCode = (obj2 == null ? 0 : obj2.hashCode()) ^ iHashCode;
            }
            i9 += iHashCode;
            iE--;
            i8 = i7;
        }
        if (!this.f20030d) {
            return i9;
        }
        Object obj3 = this.f20028b[this.f20031e];
        return i9 + (obj3 != null ? obj3.hashCode() : 0);
    }

    protected final void i(int i7) {
        Object obj;
        int i8 = i7 + 1;
        Object[] objArr = this.f20027a;
        Object[] objArr2 = this.f20028b;
        Object[] objArr3 = new Object[i8];
        Object[] objArr4 = new Object[i8];
        int i9 = this.f20031e;
        int iE = e();
        while (true) {
            int i10 = i7 - 1;
            if (iE == 0) {
                objArr4[i7] = objArr2[this.f20031e];
                this.f20031e = i7;
                this.f20029c = i10;
                this.f20032f = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
                this.f20027a = objArr3;
                this.f20028b = objArr4;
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

    @Override // com.google.android.libraries.navigation.internal.afc.aa, java.util.Map
    public final boolean isEmpty() {
        return this.f20034h == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ix
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final ji d() {
        if (this.f20037k == null) {
            this.f20037k = new ji(this);
        }
        return this.f20037k;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        Object obj3;
        Objects.requireNonNull(biFunction);
        Objects.requireNonNull(obj2);
        int iK = k(obj);
        if (iK < 0 || (obj3 = this.f20028b[iK]) == null) {
            if (iK < 0) {
                l((-iK) - 1, obj, obj2);
            } else {
                this.f20028b[iK] = obj2;
            }
            return obj2;
        }
        Object objApply = biFunction.apply(obj3, obj2);
        if (objApply != null) {
            this.f20028b[iK] = objApply;
            return objApply;
        }
        if (obj == null) {
            h();
            return null;
        }
        g(iK);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, com.google.android.libraries.navigation.internal.afc.ix, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int iK = k(obj);
        if (iK < 0) {
            l((-iK) - 1, obj, obj2);
            return null;
        }
        Object[] objArr = this.f20028b;
        Object obj3 = objArr[iK];
        objArr[iK] = obj2;
        return obj3;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f20034h + map.size()) / 0.75f))));
        if (iMin > this.f20031e) {
            i(iMin);
        }
        if (map instanceof ix) {
            gi giVarA = iz.a((ix) map);
            while (giVarA.hasNext()) {
                jh jhVar = (jh) giVarA.next();
                put(jhVar.getKey(), jhVar.getValue());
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

    @Override // com.google.android.libraries.navigation.internal.afc.aa, java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        int iK = k(obj);
        if (iK >= 0) {
            return this.f20028b[iK];
        }
        l((-iK) - 1, obj, obj2);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, com.google.android.libraries.navigation.internal.afc.ix, java.util.Map
    public final Object remove(Object obj) {
        Object obj2;
        if (obj == null) {
            if (this.f20030d) {
                return h();
            }
            return null;
        }
        Object[] objArr = this.f20027a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f20029c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return null;
        }
        if (obj == obj3) {
            return g(iE);
        }
        do {
            iE = (iE + 1) & this.f20029c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return null;
            }
        } while (obj != obj2);
        return g(iE);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, java.util.Map
    public final Object replace(Object obj, Object obj2) {
        int iK = k(obj);
        if (iK < 0) {
            return null;
        }
        Object[] objArr = this.f20028b;
        Object obj3 = objArr[iK];
        objArr[iK] = obj2;
        return obj3;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.z, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f20034h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    public jn(int i7) {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(i7, 0.75f);
        this.f20031e = iA;
        this.f20033g = iA;
        this.f20029c = iA - 1;
        this.f20032f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i8 = iA + 1;
        this.f20027a = new Object[i8];
        this.f20028b = new Object[i8];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iK = k(obj);
        if (iK < 0 || !Objects.equals(obj2, this.f20028b[iK])) {
            return false;
        }
        this.f20028b[iK] = obj3;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aa, java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        if (obj == null) {
            if (!this.f20030d || !Objects.equals(obj2, this.f20028b[this.f20031e])) {
                return false;
            }
            h();
            return true;
        }
        Object[] objArr = this.f20027a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj)) & this.f20029c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (obj == obj3 && Objects.equals(obj2, this.f20028b[iE])) {
            g(iE);
            return true;
        }
        while (true) {
            iE = (iE + 1) & this.f20029c;
            Object obj4 = objArr[iE];
            if (obj4 == null) {
                return false;
            }
            if (obj == obj4 && Objects.equals(obj2, this.f20028b[iE])) {
                g(iE);
                return true;
            }
        }
    }
}
