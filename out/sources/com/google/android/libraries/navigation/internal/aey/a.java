package com.google.android.libraries.navigation.internal.aey;

import com.mapbox.search.result.SearchAddress;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.DoublePredicate;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends AbstractCollection implements k {
    protected a() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public abstract q iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final /* synthetic */ boolean add(Object obj) {
        return c(((Double) obj).doubleValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        return collection instanceof k ? d((k) collection) : super.addAll(collection);
    }

    @Override // com.google.android.libraries.navigation.internal.aey.k
    public /* synthetic */ aa b() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.k
    public boolean c(double d7) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.android.libraries.navigation.internal.aey.k
    @Deprecated
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        return e(((Double) obj).doubleValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean containsAll(Collection collection) {
        return collection instanceof k ? f((k) collection) : super.containsAll(collection);
    }

    public boolean d(k kVar) {
        q it = kVar.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (c(it.nextDouble())) {
                z6 = true;
            }
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.k
    public boolean e(double d7) {
        throw null;
    }

    public boolean f(k kVar) {
        q it = kVar.iterator();
        while (it.hasNext()) {
            if (!e(it.nextDouble())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.k
    public boolean g(double d7) {
        q it = iterator();
        while (it.hasNext()) {
            if (d7 == it.nextDouble()) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public boolean h(k kVar) {
        q it = kVar.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (g(it.nextDouble())) {
                z6 = true;
            }
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.k
    public /* synthetic */ boolean i(DoublePredicate doublePredicate) {
        Objects.requireNonNull(doublePredicate);
        q it = iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (doublePredicate.test(it.nextDouble())) {
                it.remove();
                z6 = true;
            }
        }
        return z6;
    }

    public boolean j(k kVar) {
        q it = iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (!kVar.e(it.nextDouble())) {
                it.remove();
                z6 = true;
            }
        }
        return z6;
    }

    @Override // java.util.Collection, com.google.android.libraries.navigation.internal.aey.k
    public final /* synthetic */ Stream parallelStream() {
        i.a();
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        if (obj == null) {
            return false;
        }
        return g(((Double) obj).doubleValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        return collection instanceof k ? h((k) collection) : super.removeAll(collection);
    }

    @Override // java.util.Collection
    public /* synthetic */ boolean removeIf(Predicate predicate) {
        return j.a(this, predicate);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        return collection instanceof k ? j((k) collection) : super.retainAll(collection);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return b();
    }

    @Override // java.util.Collection, com.google.android.libraries.navigation.internal.aey.k
    public final /* synthetic */ Stream stream() {
        i.a();
        return null;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        q it = iterator();
        int size = size();
        sb.append("{");
        boolean z6 = true;
        while (size != 0) {
            if (!z6) {
                sb.append(SearchAddress.SEPARATOR);
            }
            sb.append(String.valueOf(it.nextDouble()));
            size--;
            z6 = false;
        }
        sb.append("}");
        return sb.toString();
    }
}
