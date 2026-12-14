package com.google.android.libraries.navigation.internal.afb;

import java.util.Comparator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.SortedSet;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class dr extends com.google.android.libraries.navigation.internal.afc.v implements er {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ du f19428a;

    public dr(du duVar) {
        this.f19428a = duVar;
    }

    public static final com.google.android.libraries.navigation.internal.afc.hi i() {
        throw new UnsupportedOperationException();
    }

    public static final com.google.android.libraries.navigation.internal.afc.hi j() {
        throw new UnsupportedOperationException();
    }

    public static final com.google.android.libraries.navigation.internal.afc.hi k() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: a */
    public final com.google.android.libraries.navigation.internal.afc.ge listIterator() {
        return new dm(this.f19428a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final com.google.android.libraries.navigation.internal.afc.hj spliterator() {
        return new com.google.android.libraries.navigation.internal.afc.hq(listIterator(), com.google.android.libraries.navigation.internal.aew.g.b(this.f19428a), 81);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19428a.clear();
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        du duVar;
        long j7;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() == null || !(entry.getKey() instanceof Long)) {
            return false;
        }
        long jLongValue = ((Long) entry.getKey()).longValue();
        Object value = entry.getValue();
        if (jLongValue == 0) {
            du duVar2 = this.f19428a;
            return duVar2.f19438d && Objects.equals(duVar2.f19436b[duVar2.f19442h], value);
        }
        du duVar3 = this.f19428a;
        long jG = com.google.android.libraries.navigation.internal.aew.e.g(jLongValue);
        long[] jArr = duVar3.f19435a;
        int i7 = ((int) jG) & duVar3.f19437c;
        long j8 = jArr[i7];
        if (j8 == 0) {
            return false;
        }
        if (jLongValue == j8) {
            return Objects.equals(duVar3.f19436b[i7], value);
        }
        do {
            duVar = this.f19428a;
            i7 = (i7 + 1) & duVar.f19437c;
            j7 = jArr[i7];
            if (j7 == 0) {
                return false;
            }
        } while (jLongValue != j7);
        return Objects.equals(duVar.f19436b[i7], value);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.dz
    public final void d(Consumer consumer) {
        du duVar = this.f19428a;
        dq dqVar = new dq(duVar);
        int i7 = duVar.f19445k;
        int i8 = duVar.f19439e;
        while (i7 != 0) {
            i7--;
            dqVar.f19426a = i8;
            i8 = (int) this.f19428a.f19441g[i8];
            consumer.accept(dqVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hi
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afc.hi headSet(Object obj) {
        return i();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hi
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afc.hi subSet(Object obj, Object obj2) {
        return j();
    }

    @Override // java.util.SortedSet
    public final /* bridge */ /* synthetic */ Object first() {
        du duVar = this.f19428a;
        if (duVar.f19445k != 0) {
            return new dq(duVar, duVar.f19439e);
        }
        throw new NoSuchElementException();
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        du duVar = this.f19428a;
        int i7 = duVar.f19445k;
        int i8 = duVar.f19439e;
        while (i7 != 0) {
            i7--;
            du duVar2 = this.f19428a;
            int i9 = (int) duVar2.f19441g[i8];
            consumer.accept(new dq(duVar2, i8));
            i8 = i9;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hi
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afc.hi tailSet(Object obj) {
        return k();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.dz
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final com.google.android.libraries.navigation.internal.afc.gw aQ() {
        return new dn(this.f19428a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet headSet(Object obj) {
        return i();
    }

    @Override // java.util.SortedSet
    public final /* bridge */ /* synthetic */ Object last() {
        du duVar = this.f19428a;
        if (duVar.f19445k != 0) {
            return new dq(duVar, duVar.f19440f);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() == null || !(entry.getKey() instanceof Long)) {
            return false;
        }
        long jLongValue = ((Long) entry.getKey()).longValue();
        Object value = entry.getValue();
        if (jLongValue == 0) {
            du duVar = this.f19428a;
            if (!duVar.f19438d || !Objects.equals(duVar.f19436b[duVar.f19442h], value)) {
                return false;
            }
            this.f19428a.v();
            return true;
        }
        du duVar2 = this.f19428a;
        long jG = com.google.android.libraries.navigation.internal.aew.e.g(jLongValue);
        long[] jArr = duVar2.f19435a;
        int i7 = ((int) jG) & duVar2.f19437c;
        long j7 = jArr[i7];
        if (j7 == 0) {
            return false;
        }
        if (j7 == jLongValue) {
            if (!Objects.equals(duVar2.f19436b[i7], value)) {
                return false;
            }
            this.f19428a.u(i7);
            return true;
        }
        while (true) {
            du duVar3 = this.f19428a;
            i7 = (i7 + 1) & duVar3.f19437c;
            long j8 = jArr[i7];
            if (j8 == 0) {
                return false;
            }
            if (j8 == jLongValue && Objects.equals(duVar3.f19436b[i7], value)) {
                this.f19428a.u(i7);
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19428a.f19445k;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return j();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet tailSet(Object obj) {
        return k();
    }
}
