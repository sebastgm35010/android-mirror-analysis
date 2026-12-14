package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class dp extends u implements dd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ du f19747a;

    public dp(du duVar) {
        this.f19747a = duVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.dd
    public final gi a() {
        return new dk(this.f19747a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new di(this.f19747a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new dj(this.f19747a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19747a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Object obj2;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getValue() != null && (entry.getValue() instanceof Long)) {
            Object key = entry.getKey();
            long jLongValue = ((Long) entry.getValue()).longValue();
            if (key == null) {
                du duVar = this.f19747a;
                return duVar.f19765e && duVar.f19763c[duVar.f19766f] == jLongValue;
            }
            Object[] objArr = this.f19747a.f19762b;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(key.hashCode()) & this.f19747a.f19764d;
            Object obj3 = objArr[iE];
            if (obj3 == null) {
                return false;
            }
            if (key.equals(obj3)) {
                return this.f19747a.f19763c[iE] == jLongValue;
            }
            do {
                iE = (iE + 1) & this.f19747a.f19764d;
                obj2 = objArr[iE];
                if (obj2 == null) {
                    return false;
                }
            } while (!key.equals(obj2));
            if (this.f19747a.f19763c[iE] == jLongValue) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.dd
    public final void d(Consumer consumer) {
        du duVar = this.f19747a;
        Cdo cdo = new Cdo(duVar);
        if (duVar.f19765e) {
            cdo.f19745a = duVar.f19766f;
            consumer.accept(cdo);
        }
        int i7 = this.f19747a.f19766f;
        while (i7 != 0) {
            i7--;
            if (this.f19747a.f19762b[i7] != null) {
                cdo.f19745a = i7;
                consumer.accept(cdo);
            }
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        du duVar = this.f19747a;
        if (duVar.f19765e) {
            consumer.accept(new Cdo(duVar, duVar.f19766f));
        }
        int i7 = this.f19747a.f19766f;
        while (i7 != 0) {
            i7--;
            du duVar2 = this.f19747a;
            if (duVar2.f19762b[i7] != null) {
                consumer.accept(new Cdo(duVar2, i7));
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getValue() == null || !(entry.getValue() instanceof Long)) {
            return false;
        }
        Object key = entry.getKey();
        long jLongValue = ((Long) entry.getValue()).longValue();
        if (key == null) {
            du duVar = this.f19747a;
            if (!duVar.f19765e || duVar.f19763c[duVar.f19766f] != jLongValue) {
                return false;
            }
            duVar.s();
            return true;
        }
        Object[] objArr = this.f19747a.f19762b;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(key.hashCode()) & this.f19747a.f19764d;
        Object obj2 = objArr[iE];
        if (obj2 == null) {
            return false;
        }
        if (obj2.equals(key)) {
            du duVar2 = this.f19747a;
            if (duVar2.f19763c[iE] != jLongValue) {
                return false;
            }
            duVar2.r(iE);
            return true;
        }
        while (true) {
            iE = (iE + 1) & this.f19747a.f19764d;
            Object obj3 = objArr[iE];
            if (obj3 == null) {
                return false;
            }
            if (obj3.equals(key)) {
                du duVar3 = this.f19747a;
                if (duVar3.f19763c[iE] == jLongValue) {
                    duVar3.r(iE);
                    return true;
                }
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19747a.f19769i;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
