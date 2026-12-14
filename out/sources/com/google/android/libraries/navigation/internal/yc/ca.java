package com.google.android.libraries.navigation.internal.yc;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class ca extends AbstractSet implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient Object[] f39781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int f39782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Object f39783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient int[] f39784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int f39785e;

    ca() {
        f(3);
    }

    private final int h() {
        return (1 << (this.f39782b & 31)) - 1;
    }

    private final int i(int i7, int i8, int i9, int i10) {
        int i11 = i8 - 1;
        Object objG = cb.g(i8);
        if (i10 != 0) {
            cb.i(objG, i9 & i11, i10 + 1);
        }
        Object objJ = j();
        int[] iArrL = l();
        for (int i12 = 0; i12 <= i7; i12++) {
            int iE = cb.e(objJ, i12);
            while (iE != 0) {
                int i13 = iE - 1;
                int i14 = iArrL[i13];
                int iA = cb.a(i14, i7) | i12;
                int i15 = iA & i11;
                int iE2 = cb.e(objG, i15);
                cb.i(objG, i15, iE);
                iArrL[i13] = cb.b(iA, iE2, i11);
                iE = i14 & i7;
            }
        }
        this.f39783c = objG;
        k(i11);
        return i11;
    }

    private final Object j() {
        Object obj = this.f39783c;
        Objects.requireNonNull(obj);
        return obj;
    }

    private final void k(int i7) {
        this.f39782b = cb.b(this.f39782b, 32 - Integer.numberOfLeadingZeros(i7), 31);
    }

    private final int[] l() {
        int[] iArr = this.f39784d;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private final Object[] m() {
        Object[] objArr = this.f39781a;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i7 = objectInputStream.readInt();
        if (i7 < 0) {
            throw new InvalidObjectException(com.google.android.libraries.navigation.internal.b.b.b(i7, "Invalid size: "));
        }
        f(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            add(objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    final int a() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int iMin;
        if (g()) {
            com.google.android.libraries.navigation.internal.ya.ar.l(g(), "Arrays already allocated");
            int i7 = this.f39782b;
            int iF = cb.f(i7);
            this.f39783c = cb.g(iF);
            k(iF - 1);
            this.f39784d = new int[i7];
            this.f39781a = new Object[i7];
        }
        Set setD = d();
        if (setD != null) {
            return setD.add(obj);
        }
        int[] iArrL = l();
        Object[] objArrM = m();
        int i8 = this.f39785e;
        int i9 = i8 + 1;
        int iB = ed.b(obj);
        int iH = h();
        int i10 = iB & iH;
        int iE = cb.e(j(), i10);
        if (iE != 0) {
            int iA = cb.a(iB, iH);
            int i11 = 0;
            while (true) {
                int i12 = iE - 1;
                int i13 = iArrL[i12];
                if (cb.a(i13, iH) == iA && com.google.android.libraries.navigation.internal.ya.am.a(obj, objArrM[i12])) {
                    return false;
                }
                int i14 = i13 & iH;
                i11++;
                if (i14 == 0) {
                    if (i11 < 9) {
                        if (i9 <= iH) {
                            iArrL[i12] = cb.b(i13, i9, iH);
                            break;
                        }
                        iH = i(iH, cb.c(iH), iB, i8);
                        break;
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet(h() + 1, 1.0f);
                    int iA2 = a();
                    while (iA2 >= 0) {
                        linkedHashSet.add(c(iA2));
                        iA2 = b(iA2);
                    }
                    this.f39783c = linkedHashSet;
                    this.f39784d = null;
                    this.f39781a = null;
                    e();
                    return linkedHashSet.add(obj);
                }
                iE = i14;
            }
        } else if (i9 > iH) {
            iH = i(iH, cb.c(iH), iB, i8);
        } else {
            cb.i(j(), i10, i9);
        }
        int length = l().length;
        if (i9 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.f39784d = Arrays.copyOf(l(), iMin);
            this.f39781a = Arrays.copyOf(m(), iMin);
        }
        l()[i8] = cb.b(iB, 0, iH);
        m()[i8] = obj;
        this.f39785e = i9;
        e();
        return true;
    }

    final int b(int i7) {
        int i8 = i7 + 1;
        if (i8 < this.f39785e) {
            return i8;
        }
        return -1;
    }

    public final Object c(int i7) {
        return m()[i7];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        if (g()) {
            return;
        }
        e();
        Set setD = d();
        if (setD != null) {
            this.f39782b = com.google.android.libraries.navigation.internal.za.i.a(size(), 3, 1073741823);
            setD.clear();
            this.f39783c = null;
            this.f39785e = 0;
            return;
        }
        Arrays.fill(m(), 0, this.f39785e, (Object) null);
        cb.h(j());
        Arrays.fill(l(), 0, this.f39785e, 0);
        this.f39785e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (g()) {
            return false;
        }
        Set setD = d();
        if (setD != null) {
            return setD.contains(obj);
        }
        int iB = ed.b(obj);
        int iH = h();
        int iE = cb.e(j(), iB & iH);
        if (iE == 0) {
            return false;
        }
        int iA = cb.a(iB, iH);
        do {
            int i7 = iE - 1;
            int i8 = l()[i7];
            if (cb.a(i8, iH) == iA && com.google.android.libraries.navigation.internal.ya.am.a(obj, c(i7))) {
                return true;
            }
            iE = i8 & iH;
        } while (iE != 0);
        return false;
    }

    final Set d() {
        Object obj = this.f39783c;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    final void e() {
        this.f39782b += 32;
    }

    final void f(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.b(true, "Expected size must be >= 0");
        this.f39782b = com.google.android.libraries.navigation.internal.za.i.a(i7, 1, 1073741823);
    }

    final boolean g() {
        return this.f39783c == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        Set setD = d();
        return setD != null ? setD.iterator() : new bz(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i7;
        int i8;
        if (!g()) {
            Set setD = d();
            if (setD != null) {
                return setD.remove(obj);
            }
            int iH = h();
            int iD = cb.d(obj, null, iH, j(), l(), m(), null);
            if (iD != -1) {
                Object objJ = j();
                int[] iArrL = l();
                Object[] objArrM = m();
                int size = size();
                int i9 = size - 1;
                if (iD < i9) {
                    int i10 = iD + 1;
                    Object obj2 = objArrM[i9];
                    objArrM[iD] = obj2;
                    objArrM[i9] = null;
                    iArrL[iD] = iArrL[i9];
                    iArrL[i9] = 0;
                    int iB = ed.b(obj2) & iH;
                    int iE = cb.e(objJ, iB);
                    if (iE == size) {
                        cb.i(objJ, iB, i10);
                    } else {
                        while (true) {
                            i7 = iE - 1;
                            i8 = iArrL[i7];
                            int i11 = i8 & iH;
                            if (i11 == size) {
                                break;
                            }
                            iE = i11;
                        }
                        iArrL[i7] = cb.b(i8, i10, iH);
                    }
                } else {
                    objArrM[iD] = null;
                    iArrL[iD] = 0;
                }
                this.f39785e--;
                e();
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Set setD = d();
        return setD != null ? setD.size() : this.f39785e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        if (g()) {
            return new Object[0];
        }
        Set setD = d();
        return setD != null ? setD.toArray() : Arrays.copyOf(m(), this.f39785e);
    }

    public ca(int i7) {
        f(i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (g()) {
            if (objArr.length > 0) {
                objArr[0] = null;
            }
            return objArr;
        }
        Set setD = d();
        if (setD != null) {
            return setD.toArray(objArr);
        }
        Object[] objArrM = m();
        int i7 = this.f39785e;
        com.google.android.libraries.navigation.internal.ya.ar.j(0, i7, objArrM.length);
        int length = objArr.length;
        if (length < i7) {
            objArr = ll.a(objArr, i7);
        } else if (length > i7) {
            objArr[i7] = null;
        }
        System.arraycopy(objArrM, 0, objArr, 0, i7);
        return objArr;
    }
}
