package com.google.android.libraries.navigation.internal.aez;

import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
class n implements Serializable, l {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final l f19000a;

    protected n(l lVar) {
        Objects.requireNonNull(lVar);
        this.f19000a = lVar;
    }

    @Deprecated
    public static boolean d() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final v iterator() {
        return new x(this.f19000a.iterator());
    }

    @Override // java.util.Collection
    @Deprecated
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        return d();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ao spliterator() {
        return this.f19000a.spliterator();
    }

    public boolean c(float f7) {
        throw null;
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.aez.l, java.util.Collection
    @Deprecated
    public final boolean contains(Object obj) {
        return this.f19000a.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f19000a.containsAll(collection);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.l
    public final boolean e(float f7) {
        return this.f19000a.e(f7);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return this.f19000a.equals(obj);
    }

    public boolean g(float f7) {
        throw null;
    }

    public int hashCode() {
        return this.f19000a.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.aez.l
    public final boolean i(ah ahVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f19000a.isEmpty();
    }

    @Deprecated
    public Stream parallelStream() {
        this.f19000a.parallelStream();
        return null;
    }

    @Override // java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final /* synthetic */ boolean removeIf(Predicate predicate) {
        return k.a(this, predicate);
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f19000a.size();
    }

    @Deprecated
    public Stream stream() {
        this.f19000a.stream();
        return null;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return this.f19000a.toArray();
    }

    public final String toString() {
        return this.f19000a.toString();
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f19000a.toArray(objArr);
    }
}
