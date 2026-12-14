package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class kf extends u implements hd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f20052a;

    public kf(kk kkVar) {
        this.f20052a = kkVar;
    }

    public final gi a() {
        return new ka(this.f20052a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new jy(this.f20052a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new jz(this.f20052a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f20052a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        kk kkVar;
        Object obj2;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        if (key == null) {
            kk kkVar2 = this.f20052a;
            return kkVar2.f20070d && kkVar2.f20068b[kkVar2.f20071e] == value;
        }
        kk kkVar3 = this.f20052a;
        Object[] objArr = kkVar3.f20067a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(key)) & kkVar3.f20069c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (key == obj3) {
            return kkVar3.f20068b[iE] == value;
        }
        do {
            kkVar = this.f20052a;
            iE = (iE + 1) & kkVar.f20069c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return false;
            }
        } while (key != obj2);
        return kkVar.f20068b[iE] == value;
    }

    public final void d(Consumer consumer) {
        kk kkVar = this.f20052a;
        ke keVar = new ke(kkVar);
        if (kkVar.f20070d) {
            keVar.f20050a = kkVar.f20071e;
            consumer.accept(keVar);
        }
        int i7 = this.f20052a.f20071e;
        while (i7 != 0) {
            i7--;
            if (this.f20052a.f20067a[i7] != null) {
                keVar.f20050a = i7;
                consumer.accept(keVar);
            }
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        kk kkVar = this.f20052a;
        if (kkVar.f20070d) {
            consumer.accept(new ke(kkVar, kkVar.f20071e));
        }
        int i7 = this.f20052a.f20071e;
        while (i7 != 0) {
            i7--;
            kk kkVar2 = this.f20052a;
            if (kkVar2.f20067a[i7] != null) {
                consumer.accept(new ke(kkVar2, i7));
            }
        }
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
            kk kkVar = this.f20052a;
            if (!kkVar.f20070d || kkVar.f20068b[kkVar.f20071e] != value) {
                return false;
            }
            kkVar.h();
            return true;
        }
        kk kkVar2 = this.f20052a;
        Object[] objArr = kkVar2.f20067a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(key)) & kkVar2.f20069c;
        Object obj2 = objArr[iE];
        if (obj2 == null) {
            return false;
        }
        if (obj2 == key) {
            if (kkVar2.f20068b[iE] != value) {
                return false;
            }
            kkVar2.g(iE);
            return true;
        }
        while (true) {
            kk kkVar3 = this.f20052a;
            iE = (iE + 1) & kkVar3.f20069c;
            Object obj3 = objArr[iE];
            if (obj3 == null) {
                return false;
            }
            if (obj3 == key && kkVar3.f20068b[iE] == value) {
                kkVar3.g(iE);
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20052a.f20074h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
