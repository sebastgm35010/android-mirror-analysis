package com.google.android.libraries.navigation.internal.afc;

import java.util.Comparator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.SortedSet;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class eq extends v implements fp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ et f19806a;

    public eq(et etVar) {
        this.f19806a = etVar;
    }

    public static final hi i() {
        throw new UnsupportedOperationException();
    }

    public static final hi j() {
        throw new UnsupportedOperationException();
    }

    public static final hi k() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: a */
    public final ge listIterator() {
        return new el(this.f19806a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new hq(listIterator(), com.google.android.libraries.navigation.internal.aew.g.b(this.f19806a), 81);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19806a.clear();
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Object obj2;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        if (key == null) {
            et etVar = this.f19806a;
            return etVar.f19816d && Objects.equals(etVar.f19814b[etVar.f19820h], value);
        }
        Object[] objArr = this.f19806a.f19813a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(key.hashCode()) & this.f19806a.f19815c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (key.equals(obj3)) {
            return Objects.equals(this.f19806a.f19814b[iE], value);
        }
        do {
            iE = (iE + 1) & this.f19806a.f19815c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return false;
            }
        } while (!key.equals(obj2));
        return Objects.equals(this.f19806a.f19814b[iE], value);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ex
    public final void d(Consumer consumer) {
        et etVar = this.f19806a;
        ep epVar = new ep(etVar);
        int i7 = etVar.f19823k;
        int i8 = etVar.f19817e;
        while (i7 != 0) {
            i7--;
            epVar.f19804a = i8;
            i8 = (int) this.f19806a.f19819g[i8];
            consumer.accept(epVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hi
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ hi headSet(Object obj) {
        return i();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hi
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ hi subSet(Object obj, Object obj2) {
        return j();
    }

    @Override // java.util.SortedSet
    public final /* bridge */ /* synthetic */ Object first() {
        et etVar = this.f19806a;
        if (etVar.f19823k != 0) {
            return new ep(etVar, etVar.f19817e);
        }
        throw new NoSuchElementException();
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        et etVar = this.f19806a;
        int i7 = etVar.f19823k;
        int i8 = etVar.f19817e;
        while (i7 != 0) {
            i7--;
            et etVar2 = this.f19806a;
            int i9 = (int) etVar2.f19819g[i8];
            consumer.accept(new ep(etVar2, i8));
            i8 = i9;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hi
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ hi tailSet(Object obj) {
        return k();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ex
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final gw aT() {
        return new em(this.f19806a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet headSet(Object obj) {
        return i();
    }

    @Override // java.util.SortedSet
    public final /* bridge */ /* synthetic */ Object last() {
        et etVar = this.f19806a;
        if (etVar.f19823k != 0) {
            return new ep(etVar, etVar.f19818f);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        if (key == null) {
            et etVar = this.f19806a;
            if (!etVar.f19816d || !Objects.equals(etVar.f19814b[etVar.f19820h], value)) {
                return false;
            }
            this.f19806a.k();
            return true;
        }
        Object[] objArr = this.f19806a.f19813a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(key.hashCode()) & this.f19806a.f19815c;
        Object obj2 = objArr[iE];
        if (obj2 == null) {
            return false;
        }
        if (obj2.equals(key)) {
            if (!Objects.equals(this.f19806a.f19814b[iE], value)) {
                return false;
            }
            this.f19806a.j(iE);
            return true;
        }
        while (true) {
            iE = (iE + 1) & this.f19806a.f19815c;
            Object obj3 = objArr[iE];
            if (obj3 == null) {
                return false;
            }
            if (obj3.equals(key) && Objects.equals(this.f19806a.f19814b[iE], value)) {
                this.f19806a.j(iE);
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19806a.f19823k;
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
