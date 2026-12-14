package com.google.android.libraries.navigation.internal.yc;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes4.dex */
final class jg extends AbstractMap implements ConcurrentMap, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final jd f40071a = new hv();
    private static final long serialVersionUID = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient int f40072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient int f40073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient ih[] f40074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f40075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.y f40076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final transient ie f40077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    transient Set f40078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    transient Collection f40079i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    transient Set f40080j;

    public jg(hu huVar, ie ieVar) {
        this.f40075e = Math.min(huVar.a(), 65536);
        this.f40076f = (com.google.android.libraries.navigation.internal.ya.y) com.google.android.libraries.navigation.internal.ya.al.c(huVar.f40020f, huVar.d().a());
        this.f40077g = ieVar;
        int iMin = Math.min(huVar.b(), 1073741824);
        int i7 = 1;
        int i8 = 0;
        int i9 = 1;
        int i10 = 0;
        while (i9 < this.f40075e) {
            i10++;
            i9 += i9;
        }
        this.f40073c = 32 - i10;
        this.f40072b = i9 - 1;
        this.f40074d = new ih[i9];
        int i11 = iMin / i9;
        while (i7 < (i9 * i11 < iMin ? i11 + 1 : i11)) {
            i7 += i7;
        }
        while (true) {
            ih[] ihVarArr = this.f40074d;
            if (i8 >= ihVarArr.length) {
                return;
            }
            ihVarArr[i8] = this.f40077g.c(this, i7);
            i8++;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    final int a(Object obj) {
        int iC = this.f40076f.c(obj);
        int i7 = iC + ((iC << 15) ^ (-12931));
        int i8 = i7 ^ (i7 >>> 10);
        int i9 = i8 + (i8 << 3);
        int i10 = i9 ^ (i9 >>> 6);
        int i11 = i10 + (i10 << 2) + (i10 << 14);
        return i11 ^ (i11 >>> 16);
    }

    final com.google.android.libraries.navigation.internal.ya.y b() {
        return this.f40077g.e().a();
    }

    final ih c(int i7) {
        return this.f40074d[(i7 >>> this.f40073c) & this.f40072b];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        for (ih ihVar : this.f40074d) {
            if (ihVar.f40042b != 0) {
                ihVar.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray = ihVar.f40045e;
                    for (int i7 = 0; i7 < atomicReferenceArray.length(); i7++) {
                        atomicReferenceArray.set(i7, null);
                    }
                    ihVar.h();
                    ihVar.f40046f.set(0);
                    ihVar.f40043c++;
                    ihVar.f40042b = 0;
                    ihVar.unlock();
                } catch (Throwable th) {
                    ihVar.unlock();
                    throw th;
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        id idVarB;
        boolean z6 = false;
        if (obj == null) {
            return false;
        }
        int iA = a(obj);
        ih ihVarC = c(iA);
        try {
            if (ihVarC.f40042b != 0 && (idVarB = ihVarC.b(obj, iA)) != null && idVarB.d() != null) {
                z6 = true;
            }
            return z6;
        } finally {
            ihVarC.j();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.concurrent.atomic.AtomicReferenceArray] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Object objD;
        boolean z6 = false;
        if (obj == null) {
            return false;
        }
        ih[] ihVarArr = this.f40074d;
        long j7 = -1;
        int i7 = 0;
        while (i7 < 3) {
            int length = ihVarArr.length;
            long j8 = 0;
            for (?? r10 = z6; r10 < length; r10++) {
                ih ihVar = ihVarArr[r10];
                int i8 = ihVar.f40042b;
                ?? r12 = ihVar.f40045e;
                for (?? r13 = z6; r13 < r12.length(); r13++) {
                    for (id idVarB = (id) r12.get(r13); idVarB != null; idVarB = idVarB.b()) {
                        if (idVarB.c() == null || (objD = idVarB.d()) == null) {
                            ihVar.m();
                            objD = null;
                        }
                        if (objD != null && b().d(obj, objD)) {
                            return true;
                        }
                    }
                }
                j8 += (long) ihVar.f40043c;
                z6 = false;
            }
            if (j8 == j7) {
                return false;
            }
            i7++;
            j7 = j8;
            z6 = false;
        }
        return z6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f40080j;
        if (set != null) {
            return set;
        }
        ib ibVar = new ib(this);
        this.f40080j = ibVar;
        return ibVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object objD = null;
        if (obj == null) {
            return null;
        }
        int iA = a(obj);
        ih ihVarC = c(iA);
        try {
            id idVarB = ihVarC.b(obj, iA);
            if (idVarB != null && (objD = idVarB.d()) == null) {
                ihVarC.m();
            }
            return objD;
        } finally {
            ihVarC.j();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        int i7 = 0;
        long j7 = 0;
        while (true) {
            ih[] ihVarArr = this.f40074d;
            if (i7 >= ihVarArr.length) {
                if (j7 == 0) {
                    return true;
                }
                for (int i8 = 0; i8 < ihVarArr.length; i8++) {
                    if (ihVarArr[i8].f40042b != 0) {
                        return false;
                    }
                    j7 -= (long) ihVarArr[i8].f40043c;
                }
                return j7 == 0;
            }
            if (ihVarArr[i7].f40042b != 0) {
                return false;
            }
            j7 += (long) ihVarArr[i7].f40043c;
            i7++;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.f40078h;
        if (set != null) {
            return set;
        }
        ig igVar = new ig(this);
        this.f40078h = igVar;
        return igVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        com.google.android.libraries.navigation.internal.ya.ar.q(obj2);
        int iA = a(obj);
        return c(iA).e(obj, iA, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object putIfAbsent(Object obj, Object obj2) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        com.google.android.libraries.navigation.internal.ya.ar.q(obj2);
        int iA = a(obj);
        return c(iA).e(obj, iA, obj2, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Object obj2 = null;
        if (obj == null) {
            return null;
        }
        int iA = a(obj);
        ih ihVarC = c(iA);
        ihVarC.lock();
        try {
            ihVarC.k();
            AtomicReferenceArray atomicReferenceArray = ihVarC.f40045e;
            int length = (atomicReferenceArray.length() - 1) & iA;
            id idVar = (id) atomicReferenceArray.get(length);
            for (id idVarB = idVar; idVarB != null; idVarB = idVarB.b()) {
                Object objC = idVarB.c();
                if (idVarB.a() == iA && objC != null && ihVarC.f40041a.f40076f.d(obj, objC)) {
                    Object objD = idVarB.d();
                    if (objD != null || ih.n(idVarB)) {
                        ihVarC.f40043c++;
                        id idVarC = ihVarC.c(idVar, idVarB);
                        int i7 = ihVarC.f40042b - 1;
                        atomicReferenceArray.set(length, idVarC);
                        ihVarC.f40042b = i7;
                        obj2 = objD;
                        break;
                    }
                    break;
                }
            }
            return obj2;
        } finally {
            ihVarC.unlock();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object replace(Object obj, Object obj2) {
        Object obj3;
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        com.google.android.libraries.navigation.internal.ya.ar.q(obj2);
        int iA = a(obj);
        ih ihVarC = c(iA);
        ihVarC.lock();
        try {
            ihVarC.k();
            AtomicReferenceArray atomicReferenceArray = ihVarC.f40045e;
            int length = (atomicReferenceArray.length() - 1) & iA;
            id idVar = (id) atomicReferenceArray.get(length);
            id idVarB = idVar;
            while (true) {
                obj3 = null;
                if (idVarB == null) {
                    break;
                }
                Object objC = idVarB.c();
                if (idVarB.a() == iA && objC != null && ihVarC.f40041a.f40076f.d(obj, objC)) {
                    Object objD = idVarB.d();
                    if (objD != null) {
                        ihVarC.f40043c++;
                        ihVarC.l(idVarB, obj2);
                        obj3 = objD;
                        break;
                    }
                    if (!ih.n(idVarB)) {
                        break;
                    }
                    ihVarC.f40043c++;
                    id idVarC = ihVarC.c(idVar, idVarB);
                    int i7 = ihVarC.f40042b - 1;
                    atomicReferenceArray.set(length, idVarC);
                    ihVarC.f40042b = i7;
                    break;
                }
                idVarB = idVarB.b();
            }
            return obj3;
        } finally {
            ihVarC.unlock();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        int i7 = 0;
        long j7 = 0;
        while (true) {
            ih[] ihVarArr = this.f40074d;
            if (i7 >= ihVarArr.length) {
                return com.google.android.libraries.navigation.internal.za.i.e(j7);
            }
            j7 += (long) ihVarArr[i7].f40042b;
            i7++;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f40079i;
        if (collection != null) {
            return collection;
        }
        it itVar = new it(this);
        this.f40079i = itVar;
        return itVar;
    }

    Object writeReplace() {
        ie ieVar = this.f40077g;
        return new ii(ieVar.d(), ieVar.e(), this.f40076f, ieVar.e().a(), this.f40075e, this);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean remove(Object obj, Object obj2) {
        boolean z6 = false;
        if (obj == null || obj2 == null) {
            return false;
        }
        int iA = a(obj);
        ih ihVarC = c(iA);
        ihVarC.lock();
        try {
            ihVarC.k();
            AtomicReferenceArray atomicReferenceArray = ihVarC.f40045e;
            int length = (atomicReferenceArray.length() - 1) & iA;
            id idVar = (id) atomicReferenceArray.get(length);
            for (id idVarB = idVar; idVarB != null; idVarB = idVarB.b()) {
                Object objC = idVarB.c();
                if (idVarB.a() == iA && objC != null && ihVarC.f40041a.f40076f.d(obj, objC)) {
                    if (!ihVarC.f40041a.b().d(obj2, idVarB.d())) {
                        if (!ih.n(idVarB)) {
                            break;
                        }
                        break;
                    }
                    z6 = true;
                    ihVarC.f40043c++;
                    id idVarC = ihVarC.c(idVar, idVarB);
                    int i7 = ihVarC.f40042b - 1;
                    atomicReferenceArray.set(length, idVarC);
                    ihVarC.f40042b = i7;
                    break;
                }
            }
            return z6;
        } finally {
            ihVarC.unlock();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        com.google.android.libraries.navigation.internal.ya.ar.q(obj3);
        boolean z6 = false;
        if (obj2 == null) {
            return false;
        }
        int iA = a(obj);
        ih ihVarC = c(iA);
        ihVarC.lock();
        try {
            ihVarC.k();
            AtomicReferenceArray atomicReferenceArray = ihVarC.f40045e;
            int length = (atomicReferenceArray.length() - 1) & iA;
            id idVar = (id) atomicReferenceArray.get(length);
            for (id idVarB = idVar; idVarB != null; idVarB = idVarB.b()) {
                Object objC = idVarB.c();
                if (idVarB.a() == iA && objC != null && ihVarC.f40041a.f40076f.d(obj, objC)) {
                    Object objD = idVarB.d();
                    if (objD == null) {
                        if (!ih.n(idVarB)) {
                            break;
                        }
                        ihVarC.f40043c++;
                        id idVarC = ihVarC.c(idVar, idVarB);
                        int i7 = ihVarC.f40042b - 1;
                        atomicReferenceArray.set(length, idVarC);
                        ihVarC.f40042b = i7;
                        break;
                    }
                    if (!ihVarC.f40041a.b().d(obj2, objD)) {
                        break;
                    }
                    ihVarC.f40043c++;
                    ihVarC.l(idVarB, obj3);
                    z6 = true;
                    break;
                }
            }
            return z6;
        } finally {
            ihVarC.unlock();
        }
    }
}
