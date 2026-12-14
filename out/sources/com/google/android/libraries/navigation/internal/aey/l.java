package com.google.android.libraries.navigation.internal.aey;

import com.google.android.libraries.navigation.internal.afc.gd;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.DoublePredicate;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public class l extends a {
    protected l() {
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, com.google.android.libraries.navigation.internal.aey.k
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ q iterator() {
        return t.f18977a;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, com.google.android.libraries.navigation.internal.aey.k
    /* JADX INFO: renamed from: b */
    public final aa spliterator() {
        return ae.f18963a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return collection.isEmpty();
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a
    public final boolean d(k kVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, com.google.android.libraries.navigation.internal.aey.k
    public final boolean e(double d7) {
        return false;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).isEmpty();
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a
    public final boolean f(k kVar) {
        return kVar.isEmpty();
    }

    @Override // java.lang.Iterable
    @Deprecated
    public final void forEach(Consumer consumer) {
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a
    public final boolean h(k kVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, com.google.android.libraries.navigation.internal.aey.k
    public final boolean i(DoublePredicate doublePredicate) {
        Objects.requireNonNull(doublePredicate);
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return t.f18977a;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a
    public final boolean j(k kVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, java.util.Collection
    @Deprecated
    public final boolean removeIf(Predicate predicate) {
        Objects.requireNonNull(predicate);
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return ae.f18963a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return gd.f19890a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        if (objArr.length > 0) {
            objArr[0] = null;
        }
        return objArr;
    }
}
