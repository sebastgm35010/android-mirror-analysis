package com.google.android.libraries.navigation.internal.aez;

import com.mapbox.search.result.SearchAddress;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends AbstractCollection implements l {
    protected a() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public abstract v iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final /* synthetic */ boolean add(Object obj) {
        return c(((Float) obj).floatValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        return collection instanceof l ? d((l) collection) : super.addAll(collection);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.l
    /* JADX INFO: renamed from: b */
    public /* synthetic */ ao spliterator() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.l
    public boolean c(float f7) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.android.libraries.navigation.internal.aez.l
    @Deprecated
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        return e(((Float) obj).floatValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean containsAll(Collection collection) {
        return collection instanceof l ? f((l) collection) : super.containsAll(collection);
    }

    public boolean d(l lVar) {
        v it = lVar.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (c(it.a())) {
                z6 = true;
            }
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.l
    public boolean e(float f7) {
        throw null;
    }

    public boolean f(l lVar) {
        v it = lVar.iterator();
        while (it.hasNext()) {
            if (!e(it.a())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.l
    public boolean g(float f7) {
        v it = iterator();
        while (it.hasNext()) {
            if (f7 == it.a()) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public boolean h(l lVar) {
        v it = lVar.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (g(it.a())) {
                z6 = true;
            }
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.l
    public /* synthetic */ boolean i(ah ahVar) {
        Objects.requireNonNull(ahVar);
        v it = iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (ahVar.f(it.a())) {
                it.remove();
                z6 = true;
            }
        }
        return z6;
    }

    public boolean j(l lVar) {
        v it = iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (!lVar.e(it.a())) {
                it.remove();
                z6 = true;
            }
        }
        return z6;
    }

    @Override // java.util.Collection, com.google.android.libraries.navigation.internal.aez.l
    public final /* synthetic */ Stream parallelStream() {
        j.a();
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        if (obj == null) {
            return false;
        }
        return g(((Float) obj).floatValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        return collection instanceof l ? h((l) collection) : super.removeAll(collection);
    }

    @Override // java.util.Collection
    public /* synthetic */ boolean removeIf(Predicate predicate) {
        return k.a(this, predicate);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        return collection instanceof l ? j((l) collection) : super.retainAll(collection);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    @Override // java.util.Collection, com.google.android.libraries.navigation.internal.aez.l
    public final /* synthetic */ Stream stream() {
        j.a();
        return null;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb = new StringBuilder();
        v it = iterator();
        int size = size();
        sb.append("{");
        boolean z6 = true;
        while (size != 0) {
            if (!z6) {
                sb.append(SearchAddress.SEPARATOR);
            }
            sb.append(String.valueOf(it.a()));
            size--;
            z6 = false;
        }
        sb.append("}");
        return sb.toString();
    }
}
