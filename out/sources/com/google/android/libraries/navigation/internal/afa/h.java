package com.google.android.libraries.navigation.internal.afa;

import com.mapbox.search.result.SearchAddress;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h extends AbstractCollection implements Cdo {
    protected h() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public abstract eh iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        return collection instanceof Cdo ? e((Cdo) collection) : super.addAll(collection);
    }

    public /* synthetic */ fg b() {
        throw null;
    }

    public boolean c(int i7) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.android.libraries.navigation.internal.afa.Cdo
    @Deprecated
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        return f(((Integer) obj).intValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean containsAll(Collection collection) {
        return collection instanceof Cdo ? g((Cdo) collection) : super.containsAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        return c(num.intValue());
    }

    public boolean e(Cdo cdo) {
        eh it = cdo.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (c(it.nextInt())) {
                z6 = true;
            }
        }
        return z6;
    }

    public boolean f(int i7) {
        throw null;
    }

    public boolean g(Cdo cdo) {
        eh it = cdo.iterator();
        while (it.hasNext()) {
            if (!f(it.nextInt())) {
                return false;
            }
        }
        return true;
    }

    public boolean h(int i7) {
        eh it = iterator();
        while (it.hasNext()) {
            if (i7 == it.nextInt()) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public boolean i(Cdo cdo) {
        eh it = cdo.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (h(it.nextInt())) {
                z6 = true;
            }
        }
        return z6;
    }

    public /* synthetic */ boolean j(IntPredicate intPredicate) {
        Objects.requireNonNull(intPredicate);
        eh it = iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (intPredicate.test(it.nextInt())) {
                it.remove();
                z6 = true;
            }
        }
        return z6;
    }

    public boolean k(Cdo cdo) {
        eh it = iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (!cdo.f(it.nextInt())) {
                it.remove();
                z6 = true;
            }
        }
        return z6;
    }

    public int[] l() {
        throw null;
    }

    @Override // java.util.Collection, com.google.android.libraries.navigation.internal.afa.Cdo
    public final /* synthetic */ Stream parallelStream() {
        dm.a();
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public boolean remove(Object obj) {
        if (obj == null) {
            return false;
        }
        return h(((Integer) obj).intValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        return collection instanceof Cdo ? i((Cdo) collection) : super.removeAll(collection);
    }

    @Override // java.util.Collection
    public /* synthetic */ boolean removeIf(Predicate predicate) {
        return dn.a(this, predicate);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        return collection instanceof Cdo ? k((Cdo) collection) : super.retainAll(collection);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return b();
    }

    @Override // java.util.Collection, com.google.android.libraries.navigation.internal.afa.Cdo
    public final /* synthetic */ Stream stream() {
        dm.a();
        return null;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb = new StringBuilder();
        eh it = iterator();
        int size = size();
        sb.append("{");
        boolean z6 = true;
        while (size != 0) {
            if (!z6) {
                sb.append(SearchAddress.SEPARATOR);
            }
            sb.append(String.valueOf(it.nextInt()));
            size--;
            z6 = false;
        }
        sb.append("}");
        return sb.toString();
    }
}
