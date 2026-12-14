package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.ge;
import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.afc.hi;
import com.google.android.libraries.navigation.internal.afc.hj;
import com.google.android.libraries.navigation.internal.afc.hq;
import java.util.Comparator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.SortedSet;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class bb extends com.google.android.libraries.navigation.internal.afc.v implements ca {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ be f19068a;

    public bb(be beVar) {
        this.f19068a = beVar;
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
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ge listIterator() {
        return new aw(this.f19068a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new hq(listIterator(), com.google.android.libraries.navigation.internal.aew.g.b(this.f19068a), 81);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19068a.clear();
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        be beVar;
        int i7;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() == null || !(entry.getKey() instanceof Integer)) {
            return false;
        }
        int iIntValue = ((Integer) entry.getKey()).intValue();
        Object value = entry.getValue();
        if (iIntValue == 0) {
            be beVar2 = this.f19068a;
            return beVar2.f19078d && Objects.equals(beVar2.f19076b[beVar2.f19082h], value);
        }
        be beVar3 = this.f19068a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(iIntValue);
        int[] iArr = beVar3.f19075a;
        int i8 = iE & beVar3.f19077c;
        int i9 = iArr[i8];
        if (i9 == 0) {
            return false;
        }
        if (iIntValue == i9) {
            return Objects.equals(beVar3.f19076b[i8], value);
        }
        do {
            beVar = this.f19068a;
            i8 = (i8 + 1) & beVar.f19077c;
            i7 = iArr[i8];
            if (i7 == 0) {
                return false;
            }
        } while (iIntValue != i7);
        return Objects.equals(beVar.f19076b[i8], value);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bi
    public final /* bridge */ /* synthetic */ gi d() {
        return new ax(this.f19068a);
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
        be beVar = this.f19068a;
        if (beVar.f19085k != 0) {
            return new ba(beVar, beVar.f19079e);
        }
        throw new NoSuchElementException();
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        be beVar = this.f19068a;
        int i7 = beVar.f19085k;
        int i8 = beVar.f19079e;
        while (i7 != 0) {
            i7--;
            be beVar2 = this.f19068a;
            int i9 = (int) beVar2.f19081g[i8];
            consumer.accept(new ba(beVar2, i8));
            i8 = i9;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hi
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ hi tailSet(Object obj) {
        return k();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bi
    public final void h(Consumer consumer) {
        be beVar = this.f19068a;
        ba baVar = new ba(beVar);
        int i7 = beVar.f19085k;
        int i8 = beVar.f19079e;
        while (i7 != 0) {
            i7--;
            baVar.f19066a = i8;
            i8 = (int) this.f19068a.f19081g[i8];
            consumer.accept(baVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet headSet(Object obj) {
        return i();
    }

    @Override // java.util.SortedSet
    public final /* bridge */ /* synthetic */ Object last() {
        be beVar = this.f19068a;
        if (beVar.f19085k != 0) {
            return new ba(beVar, beVar.f19080f);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() == null || !(entry.getKey() instanceof Integer)) {
            return false;
        }
        int iIntValue = ((Integer) entry.getKey()).intValue();
        Object value = entry.getValue();
        if (iIntValue == 0) {
            be beVar = this.f19068a;
            if (!beVar.f19078d || !Objects.equals(beVar.f19076b[beVar.f19082h], value)) {
                return false;
            }
            this.f19068a.w();
            return true;
        }
        be beVar2 = this.f19068a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(iIntValue);
        int[] iArr = beVar2.f19075a;
        int i7 = iE & beVar2.f19077c;
        int i8 = iArr[i7];
        if (i8 == 0) {
            return false;
        }
        if (i8 == iIntValue) {
            if (!Objects.equals(beVar2.f19076b[i7], value)) {
                return false;
            }
            this.f19068a.v(i7);
            return true;
        }
        while (true) {
            be beVar3 = this.f19068a;
            i7 = (i7 + 1) & beVar3.f19077c;
            int i9 = iArr[i7];
            if (i9 == 0) {
                return false;
            }
            if (i9 == iIntValue && Objects.equals(beVar3.f19076b[i7], value)) {
                this.f19068a.v(i7);
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19068a.f19085k;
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
