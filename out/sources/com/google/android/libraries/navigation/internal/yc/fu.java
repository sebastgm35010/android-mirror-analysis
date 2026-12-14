package com.google.android.libraries.navigation.internal.yc;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fu<E> extends eg<E> implements Set<E> {
    private static final long serialVersionUID = 912559;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient er f39912a;

    static int j(int i7) {
        int iMax = Math.max(i7, 2);
        if (iMax >= 751619276) {
            com.google.android.libraries.navigation.internal.ya.ar.b(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    public static fu l(int i7, Object... objArr) {
        if (i7 == 0) {
            return lx.f40159a;
        }
        if (i7 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new mm(obj);
        }
        int iJ = j(i7);
        Object[] objArr2 = new Object[iJ];
        int i8 = iJ - 1;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            Object obj2 = objArr[i11];
            lf.b(obj2, i11);
            int iHashCode = obj2.hashCode();
            int iA = ed.a(iHashCode);
            while (true) {
                int i12 = iA & i8;
                Object obj3 = objArr2[i12];
                if (obj3 == null) {
                    objArr[i10] = obj2;
                    objArr2[i12] = obj2;
                    i9 += iHashCode;
                    i10++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iA++;
            }
        }
        Arrays.fill(objArr, i10, i7, (Object) null);
        if (i10 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new mm(obj4);
        }
        if (j(i10) < iJ / 2) {
            return l(i10, objArr);
        }
        if (t(i10, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i10);
        }
        return new lx(objArr, i9, objArr2, i8, i10);
    }

    public static fu m(Iterable iterable) {
        if (iterable instanceof Collection) {
            return n((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return lx.f40159a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return new mm(next);
        }
        fs fsVar = new fs();
        fsVar.c(next);
        fsVar.l(it);
        return fsVar.i();
    }

    public static fu n(Collection collection) {
        if ((collection instanceof fu) && !(collection instanceof SortedSet)) {
            fu fuVar = (fu) collection;
            if (!fuVar.f()) {
                return fuVar;
            }
        }
        Object[] array = collection.toArray();
        return l(array.length, array);
    }

    public static fu o(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? l(length, (Object[]) objArr.clone()) : new mm(objArr[0]);
        }
        return lx.f40159a;
    }

    public static fu p(Object obj, Object obj2) {
        return l(2, obj, obj2);
    }

    public static fu q(Object obj, Object obj2, Object obj3) {
        return l(3, obj, obj2, obj3);
    }

    public static fu r(Object obj, Object obj2, Object obj3, Object obj4) {
        return l(4, obj, obj2, obj3, obj4);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @SafeVarargs
    public static fu s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        com.google.android.libraries.navigation.internal.ya.ar.b(true, "the total number of elements must fit in an int");
        int length = objArr.length;
        int i7 = length + 6;
        Object[] objArr2 = new Object[i7];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, length);
        return l(i7, objArr2);
    }

    public static boolean t(int i7, int i8) {
        return i7 < (i8 >> 1) + (i8 >> 2);
    }

    public static void u() {
        lx lxVar = lx.f40159a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public er d() {
        er erVar = this.f39912a;
        if (erVar != null) {
            return erVar;
        }
        er erVarK = k();
        this.f39912a = erVarK;
        return erVarK;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: e */
    public abstract nj listIterator();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof fu) && i() && ((fu) obj).i() && hashCode() != obj.hashCode()) {
            return false;
        }
        return ml.i(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return ml.a(this);
    }

    public boolean i() {
        return false;
    }

    public er k() {
        return er.k(toArray());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return new ft(toArray());
    }
}
