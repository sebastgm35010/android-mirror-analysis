package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
class gh implements Serializable, gf {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final gf f19892a;

    protected gh(gf gfVar) {
        Objects.requireNonNull(gfVar);
        this.f19892a = gfVar;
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
    /* JADX INFO: renamed from: b */
    public final gi iterator() {
        return new gn(this.f19892a.iterator());
    }

    @Override // java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final hj spliterator() {
        return this.f19892a.spliterator();
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f19892a.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f19892a.containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return this.f19892a.equals(obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        this.f19892a.forEach(consumer);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.f19892a.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f19892a.isEmpty();
    }

    @Override // java.util.Collection
    public final Stream parallelStream() {
        return this.f19892a.parallelStream();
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
        return this.f19892a.size();
    }

    @Override // java.util.Collection
    public final Stream stream() {
        return this.f19892a.stream();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return this.f19892a.toArray();
    }

    public final String toString() {
        return this.f19892a.toString();
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f19892a.toArray(objArr);
    }
}
