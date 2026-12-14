package com.google.android.libraries.navigation.internal.yc;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
class by extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f39765a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int[] f39766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Object[] f39767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient Object[] f39768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f39769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f39770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient Object f39771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient Set f39772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient Set f39773i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private transient Collection f39774j;

    public by() {
        p(3);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i7 = objectInputStream.readInt();
        if (i7 < 0) {
            throw new InvalidObjectException(com.google.android.libraries.navigation.internal.b.b.b(i7, "Invalid size: "));
        }
        p(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator itK = k();
        while (itK.hasNext()) {
            Map.Entry entry = (Map.Entry) itK.next();
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    private final int y(int i7, int i8, int i9, int i10) {
        int i11 = i8 - 1;
        Object objG = cb.g(i8);
        if (i10 != 0) {
            cb.i(objG, i9 & i11, i10 + 1);
        }
        Object objI = i();
        int[] iArrV = v();
        for (int i12 = 0; i12 <= i7; i12++) {
            int iE = cb.e(objI, i12);
            while (iE != 0) {
                int i13 = iE - 1;
                int i14 = iArrV[i13];
                int iA = cb.a(i14, i7) | i12;
                int i15 = iA & i11;
                int iE2 = cb.e(objG, i15);
                cb.i(objG, i15, iE);
                iArrV[i13] = cb.b(iA, iE2, i11);
                iE = i14 & i7;
            }
        }
        this.f39771g = objG;
        z(i11);
        return i11;
    }

    private final void z(int i7) {
        this.f39769e = cb.b(this.f39769e, 32 - Integer.numberOfLeadingZeros(i7), 31);
    }

    public int a(int i7, int i8) {
        return i7 - 1;
    }

    public int b() {
        com.google.android.libraries.navigation.internal.ya.ar.l(u(), "Arrays already allocated");
        int i7 = this.f39769e;
        int iF = cb.f(i7);
        this.f39771g = cb.g(iF);
        z(iF - 1);
        this.f39766b = new int[i7];
        this.f39767c = new Object[i7];
        this.f39768d = new Object[i7];
        return i7;
    }

    public int c() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (u()) {
            return;
        }
        o();
        Map mapN = n();
        if (mapN != null) {
            this.f39769e = com.google.android.libraries.navigation.internal.za.i.a(size(), 3, 1073741823);
            mapN.clear();
            this.f39771g = null;
            this.f39770f = 0;
            return;
        }
        Arrays.fill(w(), 0, this.f39770f, (Object) null);
        Arrays.fill(x(), 0, this.f39770f, (Object) null);
        cb.h(i());
        Arrays.fill(v(), 0, this.f39770f, 0);
        this.f39770f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapN = n();
        if (mapN != null) {
            return mapN.containsKey(obj);
        }
        return f(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapN = n();
        if (mapN != null) {
            return mapN.containsValue(obj);
        }
        for (int i7 = 0; i7 < this.f39770f; i7++) {
            if (com.google.android.libraries.navigation.internal.ya.am.a(obj, j(i7))) {
                return true;
            }
        }
        return false;
    }

    public int d(int i7) {
        int i8 = i7 + 1;
        if (i8 < this.f39770f) {
            return i8;
        }
        return -1;
    }

    public final int e() {
        return (1 << (this.f39769e & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f39773i;
        if (set != null) {
            return set;
        }
        bt btVar = new bt(this);
        this.f39773i = btVar;
        return btVar;
    }

    public final int f(Object obj) {
        if (u()) {
            return -1;
        }
        int iB = ed.b(obj);
        int iE = e();
        int iE2 = cb.e(i(), iB & iE);
        if (iE2 == 0) {
            return -1;
        }
        int iA = cb.a(iB, iE);
        do {
            int i7 = iE2 - 1;
            int i8 = v()[i7];
            if (cb.a(i8, iE) == iA && com.google.android.libraries.navigation.internal.ya.am.a(obj, g(i7))) {
                return i7;
            }
            iE2 = i8 & iE;
        } while (iE2 != 0);
        return -1;
    }

    public final Object g(int i7) {
        return w()[i7];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapN = n();
        if (mapN != null) {
            return mapN.get(obj);
        }
        int iF = f(obj);
        if (iF == -1) {
            return null;
        }
        return j(iF);
    }

    public final Object h(Object obj) {
        if (!u()) {
            int iE = e();
            int iD = cb.d(obj, null, iE, i(), v(), w(), null);
            if (iD != -1) {
                Object objJ = j(iD);
                r(iD, iE);
                this.f39770f--;
                o();
                return objJ;
            }
        }
        return f39765a;
    }

    public final Object i() {
        Object obj = this.f39771g;
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object j(int i7) {
        return x()[i7];
    }

    final Iterator k() {
        Map mapN = n();
        return mapN != null ? mapN.entrySet().iterator() : new br(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.f39772h;
        if (set != null) {
            return set;
        }
        bv bvVar = new bv(this);
        this.f39772h = bvVar;
        return bvVar;
    }

    public Map l() {
        Map mapM = m(e() + 1);
        int iC = c();
        while (iC >= 0) {
            mapM.put(g(iC), j(iC));
            iC = d(iC);
        }
        this.f39771g = mapM;
        this.f39766b = null;
        this.f39767c = null;
        this.f39768d = null;
        o();
        return mapM;
    }

    public Map m(int i7) {
        return new LinkedHashMap(i7, 1.0f);
    }

    final Map n() {
        Object obj = this.f39771g;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    final void o() {
        this.f39769e += 32;
    }

    public void p(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.b(i7 >= 0, "Expected size must be >= 0");
        this.f39769e = com.google.android.libraries.navigation.internal.za.i.a(i7, 1, 1073741823);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int iY;
        int iMin;
        if (u()) {
            b();
        }
        Map mapN = n();
        if (mapN != null) {
            return mapN.put(obj, obj2);
        }
        int[] iArrV = v();
        Object[] objArrW = w();
        Object[] objArrX = x();
        int i7 = this.f39770f;
        int i8 = i7 + 1;
        int iB = ed.b(obj);
        int iE = e();
        int i9 = iB & iE;
        int iE2 = cb.e(i(), i9);
        if (iE2 != 0) {
            int iA = cb.a(iB, iE);
            int i10 = 0;
            while (true) {
                int i11 = iE2 - 1;
                int i12 = iArrV[i11];
                if (cb.a(i12, iE) == iA && com.google.android.libraries.navigation.internal.ya.am.a(obj, objArrW[i11])) {
                    Object obj3 = objArrX[i11];
                    objArrX[i11] = obj2;
                    return obj3;
                }
                int i13 = i12 & iE;
                i10++;
                if (i13 == 0) {
                    if (i10 < 9) {
                        if (i8 <= iE) {
                            iArrV[i11] = cb.b(i12, i8, iE);
                            iY = iE;
                            break;
                        }
                        iY = y(iE, cb.c(iE), iB, i7);
                        break;
                    }
                    return l().put(obj, obj2);
                }
                iE2 = i13;
            }
        } else {
            if (i8 <= iE) {
                cb.i(i(), i9, i8);
                iY = iE;
                break;
            }
            iY = y(iE, cb.c(iE), iB, i7);
        }
        int length = v().length;
        if (i8 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            s(iMin);
        }
        q(i7, obj, obj2, iB, iY);
        this.f39770f = i8;
        o();
        return null;
    }

    public void q(int i7, Object obj, Object obj2, int i8, int i9) {
        v()[i7] = cb.b(i8, 0, i9);
        w()[i7] = obj;
        t(i7, obj2);
    }

    public void r(int i7, int i8) {
        Object objI = i();
        int[] iArrV = v();
        Object[] objArrW = w();
        Object[] objArrX = x();
        int size = size();
        int i9 = size - 1;
        if (i7 >= i9) {
            objArrW[i7] = null;
            objArrX[i7] = null;
            iArrV[i7] = 0;
            return;
        }
        int i10 = i7 + 1;
        Object obj = objArrW[i9];
        objArrW[i7] = obj;
        objArrX[i7] = objArrX[i9];
        objArrW[i9] = null;
        objArrX[i9] = null;
        iArrV[i7] = iArrV[i9];
        iArrV[i9] = 0;
        int iB = ed.b(obj) & i8;
        int iE = cb.e(objI, iB);
        if (iE == size) {
            cb.i(objI, iB, i10);
            return;
        }
        while (true) {
            int i11 = iE - 1;
            int i12 = iArrV[i11];
            int i13 = i12 & i8;
            if (i13 == size) {
                iArrV[i11] = cb.b(i12, i10, i8);
                return;
            }
            iE = i13;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapN = n();
        if (mapN != null) {
            return mapN.remove(obj);
        }
        Object objH = h(obj);
        if (objH == f39765a) {
            return null;
        }
        return objH;
    }

    public void s(int i7) {
        this.f39766b = Arrays.copyOf(v(), i7);
        this.f39767c = Arrays.copyOf(w(), i7);
        this.f39768d = Arrays.copyOf(x(), i7);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapN = n();
        return mapN != null ? mapN.size() : this.f39770f;
    }

    public final void t(int i7, Object obj) {
        x()[i7] = obj;
    }

    final boolean u() {
        return this.f39771g == null;
    }

    public final int[] v() {
        int[] iArr = this.f39766b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f39774j;
        if (collection != null) {
            return collection;
        }
        bx bxVar = new bx(this);
        this.f39774j = bxVar;
        return bxVar;
    }

    public final Object[] w() {
        Object[] objArr = this.f39767c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] x() {
        Object[] objArr = this.f39768d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public by(int i7) {
        p(i7);
    }
}
