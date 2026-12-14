package com.google.android.libraries.navigation.internal.aey;

import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;
import java.util.function.DoublePredicate;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
class m implements Serializable, k {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final k f18974a;

    protected m(k kVar) {
        Objects.requireNonNull(kVar);
        this.f18974a = kVar;
    }

    @Deprecated
    public static boolean d() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public final q iterator() {
        return new s(this.f18974a.iterator());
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
    public final aa spliterator() {
        return this.f18974a.spliterator();
    }

    @Override // com.google.android.libraries.navigation.internal.aey.k
    public boolean c(double d7) {
        throw null;
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.aey.k, java.util.Collection
    @Deprecated
    public final boolean contains(Object obj) {
        return this.f18974a.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f18974a.containsAll(collection);
    }

    @Override // com.google.android.libraries.navigation.internal.aey.k
    public final boolean e(double d7) {
        return this.f18974a.e(d7);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return this.f18974a.equals(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.aey.k
    public boolean g(double d7) {
        throw null;
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.f18974a.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.aey.k
    public final boolean i(DoublePredicate doublePredicate) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f18974a.isEmpty();
    }

    @Override // com.google.android.libraries.navigation.internal.aey.k
    @Deprecated
    public Stream parallelStream() {
        this.f18974a.parallelStream();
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
        return j.a(this, predicate);
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f18974a.size();
    }

    @Override // com.google.android.libraries.navigation.internal.aey.k
    @Deprecated
    public Stream stream() {
        this.f18974a.stream();
        return null;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return this.f18974a.toArray();
    }

    public final String toString() {
        return this.f18974a.toString();
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f18974a.toArray(objArr);
    }
}
