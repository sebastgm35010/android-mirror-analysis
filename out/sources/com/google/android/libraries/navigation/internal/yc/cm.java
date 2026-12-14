package com.google.android.libraries.navigation.internal.yc;

import com.mapbox.search.result.SearchAddress;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class cm<E> extends aq<E> implements Serializable {
    private static final long serialVersionUID = 1;
    public final transient ConcurrentMap<E, AtomicInteger> countMap;

    public cm(ConcurrentMap concurrentMap) {
        com.google.android.libraries.navigation.internal.ya.ar.f(concurrentMap.isEmpty(), "the backing map (%s) must be empty", concurrentMap);
        this.countMap = concurrentMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List g() {
        ArrayList arrayListF = ht.f(size());
        for (kp kpVar : m()) {
            Object objB = kpVar.b();
            for (int iA = kpVar.a(); iA > 0; iA--) {
                arrayListF.add(objB);
            }
        }
        return arrayListF;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        cl.f39801a.b(this, (ConcurrentMap) object);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.countMap);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq, com.google.android.libraries.navigation.internal.yc.kq
    public final int a(Object obj, int i7) {
        AtomicInteger atomicIntegerPutIfAbsent;
        int i8;
        AtomicInteger atomicInteger;
        int i9;
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        if (i7 == 0) {
            return b(obj);
        }
        bo.b(i7, "occurrences");
        do {
            atomicIntegerPutIfAbsent = (AtomicInteger) jy.e(this.countMap, obj);
            if (atomicIntegerPutIfAbsent == null && (atomicIntegerPutIfAbsent = this.countMap.putIfAbsent(obj, new AtomicInteger(i7))) == null) {
                return 0;
            }
            do {
                i8 = atomicIntegerPutIfAbsent.get();
                if (i8 == 0) {
                    atomicInteger = new AtomicInteger(i7);
                    if (this.countMap.putIfAbsent(obj, atomicInteger) == null) {
                        break;
                    }
                } else {
                    long j7 = ((long) i8) + ((long) i7);
                    try {
                        i9 = (int) j7;
                        if (j7 != i9) {
                            throw new ArithmeticException("overflow: checkedAdd(" + i8 + SearchAddress.SEPARATOR + i7 + ")");
                        }
                    } catch (ArithmeticException unused) {
                        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.l(i8, i7, "Overflow adding ", " occurrences to a count of "));
                    }
                }
            } while (!atomicIntegerPutIfAbsent.compareAndSet(i8, i9));
            return i8;
        } while (!this.countMap.replace(obj, atomicIntegerPutIfAbsent, atomicInteger));
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq, java.util.AbstractCollection, java.util.Collection, com.google.android.libraries.navigation.internal.yc.kq
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.kq
    public final int b(Object obj) {
        AtomicInteger atomicInteger = (AtomicInteger) jy.e(this.countMap, obj);
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq
    public final int c() {
        return this.countMap.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.countMap.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq, com.google.android.libraries.navigation.internal.yc.kq
    public final int d(Object obj, int i7) {
        int i8;
        int iMax;
        bo.b(i7, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) jy.e(this.countMap, obj);
        if (atomicInteger != null) {
            do {
                i8 = atomicInteger.get();
                if (i8 != 0) {
                    iMax = Math.max(0, i8 - i7);
                }
            } while (!atomicInteger.compareAndSet(i8, iMax));
            if (iMax == 0) {
                this.countMap.remove(obj, atomicInteger);
            }
            return i8;
        }
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq
    public final Iterator e() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq
    public final Iterator f() {
        return new cj(this, new ci(this));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq, com.google.android.libraries.navigation.internal.yc.kq
    public final boolean i(Object obj, int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        bo.d(i7, "oldCount");
        bo.d(0, "newCount");
        AtomicInteger atomicInteger = (AtomicInteger) jy.e(this.countMap, obj);
        if (atomicInteger == null) {
            return i7 == 0;
        }
        int i8 = atomicInteger.get();
        if (i8 == i7) {
            if (i8 == 0) {
                this.countMap.remove(obj, atomicInteger);
                return true;
            }
            if (atomicInteger.compareAndSet(i8, 0)) {
                this.countMap.remove(obj, atomicInteger);
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq, java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.countMap.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return kw.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq
    public final Set j() {
        return new ch(this.countMap.keySet());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq
    @Deprecated
    public final Set k() {
        return new ck(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.android.libraries.navigation.internal.yc.kq
    public final int size() {
        Iterator<AtomicInteger> it = this.countMap.values().iterator();
        long j7 = 0;
        while (it.hasNext()) {
            j7 += (long) it.next().get();
        }
        return com.google.android.libraries.navigation.internal.za.i.e(j7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return g().toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return g().toArray(objArr);
    }
}
