package com.google.android.libraries.navigation.internal.afb;

import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class cq extends com.google.android.libraries.navigation.internal.afc.u implements com.google.android.libraries.navigation.internal.afc.hd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cv f19369a;

    public cq(cv cvVar) {
        this.f19369a = cvVar;
    }

    public final com.google.android.libraries.navigation.internal.afc.gi a() {
        return new cl(this.f19369a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final com.google.android.libraries.navigation.internal.afc.gi listIterator() {
        return new cj(this.f19369a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final com.google.android.libraries.navigation.internal.afc.hj spliterator() {
        return new ck(this.f19369a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19369a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        cv cvVar;
        long j7;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() != null && (entry.getKey() instanceof Long) && entry.getValue() != null && (entry.getValue() instanceof Long)) {
            long jLongValue = ((Long) entry.getKey()).longValue();
            long jLongValue2 = ((Long) entry.getValue()).longValue();
            if (jLongValue == 0) {
                cv cvVar2 = this.f19369a;
                return cvVar2.f19387e && cvVar2.f19385c[cvVar2.f19388f] == jLongValue2;
            }
            cv cvVar3 = this.f19369a;
            long jG = com.google.android.libraries.navigation.internal.aew.e.g(jLongValue);
            long[] jArr = cvVar3.f19384b;
            int i7 = ((int) jG) & cvVar3.f19386d;
            long j8 = jArr[i7];
            if (j8 == 0) {
                return false;
            }
            if (jLongValue == j8) {
                return cvVar3.f19385c[i7] == jLongValue2;
            }
            do {
                cvVar = this.f19369a;
                i7 = (i7 + 1) & cvVar.f19386d;
                j7 = jArr[i7];
                if (j7 == 0) {
                    return false;
                }
            } while (jLongValue != j7);
            if (cvVar.f19385c[i7] == jLongValue2) {
                return true;
            }
        }
        return false;
    }

    public final void d(Consumer consumer) {
        cv cvVar = this.f19369a;
        cp cpVar = new cp(cvVar);
        if (cvVar.f19387e) {
            cpVar.f19367a = cvVar.f19388f;
            consumer.accept(cpVar);
        }
        int i7 = this.f19369a.f19388f;
        while (i7 != 0) {
            i7--;
            if (this.f19369a.f19384b[i7] != 0) {
                cpVar.f19367a = i7;
                consumer.accept(cpVar);
            }
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        cv cvVar = this.f19369a;
        if (cvVar.f19387e) {
            consumer.accept(new cp(cvVar, cvVar.f19388f));
        }
        int i7 = this.f19369a.f19388f;
        while (i7 != 0) {
            i7--;
            cv cvVar2 = this.f19369a;
            if (cvVar2.f19384b[i7] != 0) {
                consumer.accept(new cp(cvVar2, i7));
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() == null || !(entry.getKey() instanceof Long) || entry.getValue() == null || !(entry.getValue() instanceof Long)) {
            return false;
        }
        long jLongValue = ((Long) entry.getKey()).longValue();
        long jLongValue2 = ((Long) entry.getValue()).longValue();
        if (jLongValue == 0) {
            cv cvVar = this.f19369a;
            if (!cvVar.f19387e || cvVar.f19385c[cvVar.f19388f] != jLongValue2) {
                return false;
            }
            cvVar.x();
            return true;
        }
        cv cvVar2 = this.f19369a;
        long jG = com.google.android.libraries.navigation.internal.aew.e.g(jLongValue);
        long[] jArr = cvVar2.f19384b;
        int i7 = ((int) jG) & cvVar2.f19386d;
        long j7 = jArr[i7];
        if (j7 == 0) {
            return false;
        }
        if (j7 == jLongValue) {
            if (cvVar2.f19385c[i7] != jLongValue2) {
                return false;
            }
            cvVar2.w(i7);
            return true;
        }
        while (true) {
            cv cvVar3 = this.f19369a;
            i7 = (i7 + 1) & cvVar3.f19386d;
            long j8 = jArr[i7];
            if (j8 == 0) {
                return false;
            }
            if (j8 == jLongValue && cvVar3.f19385c[i7] == jLongValue2) {
                cvVar3.w(i7);
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19369a.f19391i;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
