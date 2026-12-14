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
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes4.dex */
public final class fz extends t implements RandomAccess, Cloneable, Serializable {
    private static final long serialVersionUID = -7046029254386353131L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient Object[] f19878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f19879b;

    static {
        Collector.of(new Supplier() { // from class: com.google.android.libraries.navigation.internal.afc.ft
            @Override // java.util.function.Supplier
            public final Object get() {
                return new fz();
            }
        }, new BiConsumer() { // from class: com.google.android.libraries.navigation.internal.afc.fr
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((fz) obj).add(obj2);
            }
        }, new BinaryOperator() { // from class: com.google.android.libraries.navigation.internal.afc.fs
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                fz fzVar = (fz) obj;
                fzVar.n(fzVar.size(), (fz) obj2);
                return fzVar;
            }
        }, new Collector.Characteristics[0]);
    }

    public fz() {
        this.f19878a = gd.f19891b;
    }

    private final void q(int i7) {
        Object[] objArr = this.f19878a;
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
        System.arraycopy(objArr, 0, objArr2, 0, this.f19879b);
        this.f19878a = objArr2;
    }

    private static final Object[] r(Object[] objArr, int i7) {
        return i7 == 0 ? gd.f19890a : Arrays.copyOf(objArr, i7, Object[].class);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f19878a = new Object[this.f19879b];
        for (int i7 = 0; i7 < this.f19879b; i7++) {
            this.f19878a[i7] = objectInputStream.readObject();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        for (int i7 = 0; i7 < this.f19879b; i7++) {
            objectOutputStream.writeObject(this.f19878a[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t
    /* JADX INFO: renamed from: a */
    public final gu subList(int i7, int i8) {
        if (i7 == 0) {
            if (i8 == this.f19879b) {
                return this;
            }
            i7 = 0;
        }
        k(i7);
        k(i8);
        if (i7 <= i8) {
            return new fy(this, i7, i8);
        }
        throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public final void add(int i7, Object obj) {
        k(i7);
        q(this.f19879b + 1);
        int i8 = this.f19879b;
        if (i7 != i8) {
            Object[] objArr = this.f19878a;
            System.arraycopy(objArr, i7, objArr, i7 + 1, i8 - i7);
        }
        this.f19878a[i7] = obj;
        this.f19879b++;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public final boolean addAll(int i7, Collection collection) {
        if (collection instanceof gu) {
            return n(i7, (gu) collection);
        }
        k(i7);
        int size = collection.size();
        if (size == 0) {
            return false;
        }
        q(this.f19879b + size);
        Object[] objArr = this.f19878a;
        System.arraycopy(objArr, i7, objArr, i7 + size, this.f19879b - i7);
        Iterator it = collection.iterator();
        this.f19879b += size;
        while (size != 0) {
            size--;
            this.f19878a[i7] = it.next();
            i7++;
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new fv(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        Arrays.fill(this.f19878a, 0, this.f19879b, (Object) null);
        this.f19879b = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((List) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.gu
    /* JADX INFO: renamed from: d */
    public final gw listIterator(int i7) {
        k(i7);
        return new fu(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.gu
    public final void e(int i7, Object[] objArr, int i8, int i9) {
        gd.a(objArr, i8, i9);
        System.arraycopy(this.f19878a, i7, objArr, i8, i9);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof fz)) {
            return obj instanceof fy ? ((fy) obj).equals(this) : super.equals(obj);
        }
        fz fzVar = (fz) obj;
        if (fzVar == this) {
            return true;
        }
        int i7 = this.f19879b;
        int i8 = fzVar.f19879b;
        if (i7 == i8) {
            Object[] objArr = this.f19878a;
            Object[] objArr2 = fzVar.f19878a;
            if (objArr == objArr2 && i7 == i8) {
                return true;
            }
            while (i7 != 0) {
                i7--;
                if (!Objects.equals(objArr[i7], objArr2[i7])) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.gu
    public final void f(int i7, int i8) {
        com.google.android.libraries.navigation.internal.aew.a.a(this.f19879b, i7, i8);
        Object[] objArr = this.f19878a;
        System.arraycopy(objArr, i8, objArr, i7, this.f19879b - i8);
        int i9 = i8 - i7;
        this.f19879b -= i9;
        while (i9 != 0) {
            i9--;
            this.f19878a[this.f19879b + i9] = null;
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        for (int i7 = 0; i7 < this.f19879b; i7++) {
            consumer.accept(this.f19878a[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.gu
    public final void g(int i7, Object[] objArr, int i8) {
        k(i7);
        gd.a(objArr, 0, i8);
        int i9 = i7 + i8;
        int i10 = this.f19879b;
        if (i9 > i10) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i10, i9, "End index (", ") is greater than list size (", ")"));
        }
        System.arraycopy(objArr, 0, this.f19878a, i7, i8);
    }

    @Override // java.util.List
    public final Object get(int i7) {
        int i8 = this.f19879b;
        if (i7 < i8) {
            return this.f19878a[i7];
        }
        throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t
    /* JADX INFO: renamed from: h */
    public final int compareTo(List list) {
        if (!(list instanceof fz)) {
            return list instanceof fy ? -((fy) list).compareTo(this) : super.compareTo(list);
        }
        fz fzVar = (fz) list;
        int i7 = this.f19879b;
        int i8 = fzVar.f19879b;
        Object[] objArr = this.f19878a;
        Object[] objArr2 = fzVar.f19878a;
        int i9 = 0;
        while (i9 < i7 && i9 < i8) {
            int iCompareTo = ((Comparable) objArr[i9]).compareTo(objArr2[i9]);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            i9++;
        }
        if (i9 < i8) {
            return -1;
        }
        return i9 < i7 ? 1 : 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public final int indexOf(Object obj) {
        for (int i7 = 0; i7 < this.f19879b; i7++) {
            if (Objects.equals(obj, this.f19878a[i7])) {
                return i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f19879b == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public final int lastIndexOf(Object obj) {
        int i7 = this.f19879b;
        while (i7 != 0) {
            i7--;
            if (Objects.equals(obj, this.f19878a[i7])) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.gu
    public final boolean n(int i7, gu guVar) {
        k(i7);
        int size = guVar.size();
        if (size == 0) {
            return false;
        }
        q(this.f19879b + size);
        Object[] objArr = this.f19878a;
        System.arraycopy(objArr, i7, objArr, i7 + size, this.f19879b - i7);
        guVar.e(0, this.f19878a, i7, size);
        this.f19879b += size;
        return true;
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final fz clone() {
        fz fzVar = new fz(r(this.f19878a, this.f19879b));
        fzVar.f19879b = this.f19879b;
        return fzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public final Object remove(int i7) {
        int i8 = this.f19879b;
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
        }
        Object[] objArr = this.f19878a;
        Object obj = objArr[i7];
        int i9 = i8 - 1;
        this.f19879b = i9;
        if (i7 != i9) {
            System.arraycopy(objArr, i7 + 1, objArr, i7, i9 - i7);
        }
        this.f19878a[this.f19879b] = null;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int i7;
        Object[] objArr = this.f19878a;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i7 = this.f19879b;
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
        boolean z6 = this.f19879b != i9;
        this.f19879b = i9;
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public final Object set(int i7, Object obj) {
        int i8 = this.f19879b;
        if (i7 >= i8) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Index (", ") is greater than or equal to list size (", ")"));
        }
        Object[] objArr = this.f19878a;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19879b;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public final void sort(Comparator comparator) {
        if (comparator == null) {
            gd.d(this.f19878a, this.f19879b);
        } else {
            gd.e(this.f19878a, this.f19879b, comparator);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Spliterator spliterator() {
        return new fv(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        int i7 = this.f19879b;
        return i7 == 0 ? gd.f19890a : Arrays.copyOf(this.f19878a, i7, Object[].class);
    }

    public fz(byte[] bArr) {
        this.f19878a = new Object[2];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        if (objArr == null) {
            objArr = new Object[this.f19879b];
        } else {
            if (objArr.length < this.f19879b) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f19879b);
            }
        }
        System.arraycopy(this.f19878a, 0, objArr, 0, this.f19879b);
        int length = objArr.length;
        int i7 = this.f19879b;
        if (length > i7) {
            objArr[i7] = null;
        }
        return objArr;
    }

    protected fz(Object[] objArr) {
        this.f19878a = objArr;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        q(this.f19879b + 1);
        Object[] objArr = this.f19878a;
        int i7 = this.f19879b;
        this.f19879b = i7 + 1;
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
