package com.google.android.libraries.navigation.internal.afc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes4.dex */
public final class kt extends aj implements RandomAccess, Cloneable, Serializable {
    private static final long serialVersionUID = -7046029254386353131L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient Object[] f20089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f20090b;

    static {
        Collector.of(new Supplier() { // from class: com.google.android.libraries.navigation.internal.afc.kl
            @Override // java.util.function.Supplier
            public final Object get() {
                return new kt();
            }
        }, new BiConsumer() { // from class: com.google.android.libraries.navigation.internal.afc.km
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((kt) obj).add(obj2);
            }
        }, new BinaryOperator() { // from class: com.google.android.libraries.navigation.internal.afc.kn
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                kt ktVar = (kt) obj;
                ktVar.m(ktVar.size(), (kt) obj2);
                return ktVar;
            }
        }, new Collector.Characteristics[0]);
    }

    public kt() {
        this.f20089a = gd.f19891b;
    }

    private final void p(int i7) {
        Object[] objArr = this.f20089a;
        int length = objArr.length;
        if (i7 <= length) {
            return;
        }
        if (objArr != gd.f19891b) {
            i7 = (int) Math.max(Math.min(((long) length) + ((long) (length >> 1)), 2147483639L), i7);
        } else if (i7 < 10) {
            i7 = 10;
        }
        Object[] objArr2 = new Object[i7];
        System.arraycopy(objArr, 0, objArr2, 0, this.f20090b);
        this.f20089a = objArr2;
    }

    private static final Object[] q(Object[] objArr, int i7) {
        return i7 == 0 ? gd.f19890a : Arrays.copyOf(objArr, i7, Object[].class);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f20089a = new Object[this.f20090b];
        for (int i7 = 0; i7 < this.f20090b; i7++) {
            this.f20089a[i7] = objectInputStream.readObject();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        for (int i7 = 0; i7 < this.f20090b; i7++) {
            objectOutputStream.writeObject(this.f20089a[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public final void add(int i7, Object obj) {
        j(i7);
        p(this.f20090b + 1);
        int i8 = this.f20090b;
        if (i7 != i8) {
            Object[] objArr = this.f20089a;
            System.arraycopy(objArr, i7, objArr, i7 + 1, i8 - i7);
        }
        this.f20089a[i7] = obj;
        this.f20090b++;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public final boolean addAll(int i7, Collection collection) {
        if (collection instanceof la) {
            return m(i7, (la) collection);
        }
        j(i7);
        int size = collection.size();
        if (size == 0) {
            return false;
        }
        p(this.f20090b + size);
        Object[] objArr = this.f20089a;
        System.arraycopy(objArr, i7, objArr, i7 + size, this.f20090b - i7);
        Iterator it = collection.iterator();
        this.f20090b += size;
        while (size != 0) {
            size--;
            this.f20089a[i7] = it.next();
            i7++;
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.ad, com.google.android.libraries.navigation.internal.afc.kx
    /* JADX INFO: renamed from: b */
    public final hj spliterator() {
        return new kp(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj
    /* JADX INFO: renamed from: c */
    public final la subList(int i7, int i8) {
        if (i7 == 0) {
            if (i8 == this.f20090b) {
                return this;
            }
            i7 = 0;
        }
        j(i7);
        j(i8);
        if (i7 <= i8) {
            return new ks(this, i7, i8);
        }
        throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        Arrays.fill(this.f20089a, 0, this.f20090b, (Object) null);
        this.f20090b = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.la
    /* JADX INFO: renamed from: d */
    public final gw listIterator(int i7) {
        j(i7);
        return new ko(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.la
    public final void e(int i7, Object[] objArr, int i8, int i9) {
        gd.a(objArr, i8, i9);
        System.arraycopy(this.f20089a, i7, objArr, i8, i9);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof kt)) {
            return obj instanceof ks ? ((ks) obj).equals(this) : super.equals(obj);
        }
        kt ktVar = (kt) obj;
        if (ktVar == this) {
            return true;
        }
        int i7 = this.f20090b;
        int i8 = ktVar.f20090b;
        if (i7 == i8) {
            Object[] objArr = this.f20089a;
            Object[] objArr2 = ktVar.f20089a;
            if (objArr == objArr2 && i7 == i8) {
                return true;
            }
            while (i7 != 0) {
                i7--;
                if (objArr[i7] != objArr2[i7]) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.la
    public final void f(int i7, int i8) {
        com.google.android.libraries.navigation.internal.aew.a.a(this.f20090b, i7, i8);
        Object[] objArr = this.f20089a;
        System.arraycopy(objArr, i8, objArr, i7, this.f20090b - i8);
        int i9 = i8 - i7;
        this.f20090b -= i9;
        while (i9 != 0) {
            i9--;
            this.f20089a[this.f20090b + i9] = null;
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        for (int i7 = 0; i7 < this.f20090b; i7++) {
            consumer.accept(this.f20089a[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.la
    public final void g(int i7, Object[] objArr, int i8) {
        j(i7);
        gd.a(objArr, 0, i8);
        int i9 = i7 + i8;
        int i10 = this.f20090b;
        if (i9 > i10) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i10, i9, "End index (", ") is greater than list size (", ")"));
        }
        System.arraycopy(objArr, 0, this.f20089a, i7, i8);
    }

    @Override // java.util.List
    public final Object get(int i7) {
        int i8 = this.f20090b;
        if (i7 < i8) {
            return this.f20089a[i7];
        }
        throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public final int indexOf(Object obj) {
        for (int i7 = 0; i7 < this.f20090b; i7++) {
            if (obj == this.f20089a[i7]) {
                return i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f20090b == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public final int lastIndexOf(Object obj) {
        int i7 = this.f20090b;
        while (i7 != 0) {
            i7--;
            if (obj == this.f20089a[i7]) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.la
    public final boolean m(int i7, la laVar) {
        j(i7);
        int size = laVar.size();
        if (size == 0) {
            return false;
        }
        p(this.f20090b + size);
        Object[] objArr = this.f20089a;
        System.arraycopy(objArr, i7, objArr, i7 + size, this.f20090b - i7);
        laVar.e(0, this.f20089a, i7, size);
        this.f20090b += size;
        return true;
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final kt clone() {
        kt ktVar = new kt(q(this.f20089a, this.f20090b));
        ktVar.f20090b = this.f20090b;
        return ktVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public final Object remove(int i7) {
        int i8 = this.f20090b;
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
        }
        Object[] objArr = this.f20089a;
        Object obj = objArr[i7];
        int i9 = i8 - 1;
        this.f20090b = i9;
        if (i7 != i9) {
            System.arraycopy(objArr, i7 + 1, objArr, i7, i9 - i7);
        }
        this.f20089a[this.f20090b] = null;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int i7;
        Object[] objArr = this.f20089a;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i7 = this.f20090b;
            if (i8 >= i7) {
                break;
            }
            if (!collection.contains(objArr[i8])) {
                objArr[i9] = objArr[i8];
                i9++;
            }
            i8++;
        }
        Arrays.fill(objArr, i9, i7, (Object) null);
        boolean z6 = this.f20090b != i9;
        this.f20090b = i9;
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public final Object set(int i7, Object obj) {
        int i8 = this.f20090b;
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
        }
        Object[] objArr = this.f20089a;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20090b;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public final void sort(Comparator comparator) {
        if (comparator == null) {
            gd.d(this.f20089a, this.f20090b);
        } else {
            gd.e(this.f20089a, this.f20090b, comparator);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.ad, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new kp(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        int i7 = this.f20090b;
        return i7 == 0 ? gd.f19890a : Arrays.copyOf(this.f20089a, i7, Object[].class);
    }

    public kt(byte[] bArr) {
        this.f20089a = new Object[2];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        if (objArr == null) {
            objArr = new Object[this.f20090b];
        } else {
            if (objArr.length < this.f20090b) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f20090b);
            }
        }
        System.arraycopy(this.f20089a, 0, objArr, 0, this.f20090b);
        int length = objArr.length;
        int i7 = this.f20090b;
        if (length > i7) {
            objArr[i7] = null;
        }
        return objArr;
    }

    protected kt(Object[] objArr) {
        this.f20089a = objArr;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        p(this.f20090b + 1);
        Object[] objArr = this.f20089a;
        int i7 = this.f20090b;
        this.f20090b = i7 + 1;
        objArr[i7] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }
}
