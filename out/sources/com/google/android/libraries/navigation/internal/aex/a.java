package com.google.android.libraries.navigation.internal.aex;

import com.mapbox.search.result.SearchAddress;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends AbstractCollection implements v {
    protected a() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public abstract ak iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final /* synthetic */ boolean add(Object obj) {
        return c(((Byte) obj).byteValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        return collection instanceof v ? d((v) collection) : super.addAll(collection);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.v
    public /* synthetic */ bd b() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.v
    public boolean c(byte b7) {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        return e(((Byte) obj).byteValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return collection instanceof v ? f((v) collection) : super.containsAll(collection);
    }

    public boolean d(v vVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.v
    public boolean e(byte b7) {
        throw null;
    }

    public final boolean f(v vVar) {
        ak it = vVar.iterator();
        while (it.hasNext()) {
            if (!e(it.c())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.v
    public boolean g(byte b7) {
        throw null;
    }

    public boolean h(v vVar) {
        ak it = vVar.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (g(it.c())) {
                z6 = true;
            }
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.v
    public final /* synthetic */ boolean i(az azVar) {
        Objects.requireNonNull(azVar);
        ak it = iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (azVar.f(it.c())) {
                it.remove();
                z6 = true;
            }
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.v
    public byte[] j() {
        throw null;
    }

    @Override // java.util.Collection
    public final /* synthetic */ Stream parallelStream() {
        u.a();
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        if (obj == null) {
            return false;
        }
        return g(((Byte) obj).byteValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return collection instanceof v ? h((v) collection) : super.removeAll(collection);
    }

    @Override // java.util.Collection
    public final /* synthetic */ boolean removeIf(final Predicate predicate) {
        return i(predicate instanceof az ? (az) predicate : new az() { // from class: com.google.android.libraries.navigation.internal.aex.t
            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ az a(az azVar) {
                return ay.a(this, azVar);
            }

            @Override // java.util.function.IntPredicate
            public final /* bridge */ /* synthetic */ IntPredicate and(IntPredicate intPredicate) {
                return b(intPredicate);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ az b(IntPredicate intPredicate) {
                return ay.b(this, intPredicate);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ az c() {
                return new au(this);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ az d(az azVar) {
                return ay.c(this, azVar);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ az e(IntPredicate intPredicate) {
                return ay.d(this, intPredicate);
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final boolean f(byte b7) {
                return predicate.test(Byte.valueOf(com.google.android.libraries.navigation.internal.aew.f.a(b7)));
            }

            @Override // com.google.android.libraries.navigation.internal.aex.az
            public final /* synthetic */ boolean g(Byte b7) {
                return ay.j(this, b7);
            }

            @Override // java.util.function.Predicate, java.util.function.IntPredicate
            public final /* bridge */ /* synthetic */ IntPredicate negate() {
                return c();
            }

            @Override // java.util.function.IntPredicate
            public final /* bridge */ /* synthetic */ IntPredicate or(IntPredicate intPredicate) {
                return e(intPredicate);
            }

            @Override // java.util.function.IntPredicate
            public final /* synthetic */ boolean test(int i7) {
                return ay.i(this, i7);
            }

            @Override // java.util.function.Predicate
            public final /* synthetic */ Predicate and(Predicate predicate2) {
                ay.l();
                return null;
            }

            @Override // java.util.function.Predicate, java.util.function.IntPredicate
            public final /* bridge */ /* synthetic */ Predicate negate() {
                return c();
            }

            @Override // java.util.function.Predicate
            public final /* synthetic */ Predicate or(Predicate predicate2) {
                ay.m();
                return null;
            }

            @Override // java.util.function.Predicate
            public final /* bridge */ /* synthetic */ boolean test(Object obj) {
                return g((Byte) obj);
            }
        });
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        if (!(collection instanceof v)) {
            return super.retainAll(collection);
        }
        v vVar = (v) collection;
        ak it = iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (!vVar.e(it.c())) {
                it.remove();
                z6 = true;
            }
        }
        return z6;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return b();
    }

    @Override // java.util.Collection
    public final /* synthetic */ Stream stream() {
        u.a();
        return null;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb = new StringBuilder();
        ak it = iterator();
        int size = size();
        sb.append("{");
        boolean z6 = true;
        while (size != 0) {
            if (!z6) {
                sb.append(SearchAddress.SEPARATOR);
            }
            sb.append(String.valueOf((int) it.c()));
            size--;
            z6 = false;
        }
        sb.append("}");
        return sb.toString();
    }
}
