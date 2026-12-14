package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
class kz implements Serializable, kx {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final kx f20099a;

    protected kz(kx kxVar) {
        Objects.requireNonNull(kxVar);
        this.f20099a = kxVar;
    }

    @Override // java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public final gi iterator() {
        return new gn(this.f20099a.iterator());
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final hj spliterator() {
        return this.f20099a.spliterator();
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f20099a.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f20099a.containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return this.f20099a.equals(obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        this.f20099a.forEach(consumer);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.f20099a.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f20099a.isEmpty();
    }

    @Override // java.util.Collection
    public final Stream parallelStream() {
        return this.f20099a.parallelStream();
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f20099a.size();
    }

    @Override // java.util.Collection
    public final Stream stream() {
        return this.f20099a.stream();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return this.f20099a.toArray();
    }

    public final String toString() {
        return this.f20099a.toString();
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f20099a.toArray(objArr);
    }
}
