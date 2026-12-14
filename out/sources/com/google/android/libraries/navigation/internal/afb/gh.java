package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;
import java.util.function.LongPredicate;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
class gh implements Serializable, gf {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final gf f19553a;

    protected gh(gf gfVar) {
        Objects.requireNonNull(gfVar);
        this.f19553a = gfVar;
    }

    @Deprecated
    public static boolean f() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public final gs iterator() {
        return new gw(this.f19553a.iterator());
    }

    @Override // java.util.Collection
    @Deprecated
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        return f();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final hl spliterator() {
        return this.f19553a.spliterator();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gf
    public boolean c(long j7) {
        throw null;
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gf, java.util.Collection
    @Deprecated
    public final boolean contains(Object obj) {
        return this.f19553a.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f19553a.containsAll(collection);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gf
    public boolean d(gf gfVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gf
    public final boolean e(long j7) {
        return this.f19553a.e(j7);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return this.f19553a.equals(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gf
    public boolean g(long j7) {
        throw null;
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.f19553a.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gf
    public final boolean i(LongPredicate longPredicate) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f19553a.isEmpty();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gf
    public long[] k() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gf, java.util.Collection
    @Deprecated
    public Stream parallelStream() {
        this.f19553a.parallelStream();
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
        return ge.a(this, predicate);
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f19553a.size();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gf, java.util.Collection
    @Deprecated
    public Stream stream() {
        this.f19553a.stream();
        return null;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return this.f19553a.toArray();
    }

    public final String toString() {
        return this.f19553a.toString();
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f19553a.toArray(objArr);
    }
}
