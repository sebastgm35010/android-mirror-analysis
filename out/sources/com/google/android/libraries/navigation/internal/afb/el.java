package com.google.android.libraries.navigation.internal.afb;

import java.util.Map;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class el extends com.google.android.libraries.navigation.internal.afc.u implements dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ eq f19462a;

    public el(eq eqVar) {
        this.f19462a = eqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.dz
    public final com.google.android.libraries.navigation.internal.afc.gi aQ() {
        return new eg(this.f19462a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final com.google.android.libraries.navigation.internal.afc.gi listIterator() {
        return new ee(this.f19462a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final com.google.android.libraries.navigation.internal.afc.hj spliterator() {
        return new ef(this.f19462a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19462a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        eq eqVar;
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
            eq eqVar2 = this.f19462a;
            return eqVar2.f19480d && Objects.equals(eqVar2.f19478b[eqVar2.f19481e], value);
        }
        eq eqVar3 = this.f19462a;
        long jG = com.google.android.libraries.navigation.internal.aew.e.g(jLongValue);
        long[] jArr = eqVar3.f19477a;
        int i7 = ((int) jG) & eqVar3.f19479c;
        long j8 = jArr[i7];
        if (j8 == 0) {
            return false;
        }
        if (jLongValue == j8) {
            return Objects.equals(eqVar3.f19478b[i7], value);
        }
        do {
            eqVar = this.f19462a;
            i7 = (i7 + 1) & eqVar.f19479c;
            j7 = jArr[i7];
            if (j7 == 0) {
                return false;
            }
        } while (jLongValue != j7);
        return Objects.equals(eqVar.f19478b[i7], value);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.dz
    public final void d(Consumer consumer) {
        eq eqVar = this.f19462a;
        ek ekVar = new ek(eqVar);
        if (eqVar.f19480d) {
            ekVar.f19460a = eqVar.f19481e;
            consumer.accept(ekVar);
        }
        int i7 = this.f19462a.f19481e;
        while (i7 != 0) {
            i7--;
            if (this.f19462a.f19477a[i7] != 0) {
                ekVar.f19460a = i7;
                consumer.accept(ekVar);
            }
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        eq eqVar = this.f19462a;
        if (eqVar.f19480d) {
            consumer.accept(new ek(eqVar, eqVar.f19481e));
        }
        int i7 = this.f19462a.f19481e;
        while (i7 != 0) {
            i7--;
            eq eqVar2 = this.f19462a;
            if (eqVar2.f19477a[i7] != 0) {
                consumer.accept(new ek(eqVar2, i7));
            }
        }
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
            eq eqVar = this.f19462a;
            if (!eqVar.f19480d || !Objects.equals(eqVar.f19478b[eqVar.f19481e], value)) {
                return false;
            }
            this.f19462a.m();
            return true;
        }
        eq eqVar2 = this.f19462a;
        long jG = com.google.android.libraries.navigation.internal.aew.e.g(jLongValue);
        long[] jArr = eqVar2.f19477a;
        int i7 = ((int) jG) & eqVar2.f19479c;
        long j7 = jArr[i7];
        if (j7 == 0) {
            return false;
        }
        if (j7 == jLongValue) {
            if (!Objects.equals(eqVar2.f19478b[i7], value)) {
                return false;
            }
            this.f19462a.j(i7);
            return true;
        }
        while (true) {
            eq eqVar3 = this.f19462a;
            i7 = (i7 + 1) & eqVar3.f19479c;
            long j8 = jArr[i7];
            if (j8 == 0) {
                return false;
            }
            if (j8 == jLongValue && Objects.equals(eqVar3.f19478b[i7], value)) {
                this.f19462a.j(i7);
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19462a.f19484h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
