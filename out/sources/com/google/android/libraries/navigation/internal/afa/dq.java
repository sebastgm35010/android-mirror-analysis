package com.google.android.libraries.navigation.internal.afa;

import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
class dq implements Serializable, Cdo {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Cdo f19192a;

    protected dq(Cdo cdo) {
        Objects.requireNonNull(cdo);
        this.f19192a = cdo;
    }

    @Deprecated
    public static boolean d() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public final eh iterator() {
        return new em(this.f19192a.iterator());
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
    public final fg spliterator() {
        return this.f19192a.spliterator();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.Cdo, com.google.android.libraries.navigation.internal.afa.er
    public boolean c(int i7) {
        throw null;
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.Cdo, java.util.Collection
    @Deprecated
    public final boolean contains(Object obj) {
        return this.f19192a.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f19192a.containsAll(collection);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.Cdo
    public boolean e(Cdo cdo) {
        throw null;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return this.f19192a.equals(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.Cdo
    public final boolean f(int i7) {
        return this.f19192a.f(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.Cdo
    public boolean h(int i7) {
        throw null;
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.f19192a.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f19192a.isEmpty();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.Cdo
    public final boolean j(IntPredicate intPredicate) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.Cdo
    public final int[] l() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.Cdo, java.util.Collection
    @Deprecated
    public Stream parallelStream() {
        this.f19192a.parallelStream();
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
        return dn.a(this, predicate);
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f19192a.size();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.Cdo, java.util.Collection
    @Deprecated
    public Stream stream() {
        this.f19192a.stream();
        return null;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return this.f19192a.toArray();
    }

    public final String toString() {
        return this.f19192a.toString();
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f19192a.toArray(objArr);
    }
}
