package com.google.android.libraries.navigation.internal.afb;

import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fk extends com.google.android.libraries.navigation.internal.afc.u implements com.google.android.libraries.navigation.internal.afc.hd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fp f19503a;

    public fk(fp fpVar) {
        this.f19503a = fpVar;
    }

    public final com.google.android.libraries.navigation.internal.afc.gi a() {
        return new ff(this.f19503a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final com.google.android.libraries.navigation.internal.afc.gi listIterator() {
        return new fd(this.f19503a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final com.google.android.libraries.navigation.internal.afc.hj spliterator() {
        return new fe(this.f19503a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19503a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        fp fpVar;
        long j7;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() != null && (entry.getKey() instanceof Long)) {
            long jLongValue = ((Long) entry.getKey()).longValue();
            Object value = entry.getValue();
            if (jLongValue == 0) {
                fp fpVar2 = this.f19503a;
                return fpVar2.f19521d && fpVar2.f19519b[fpVar2.f19522e] == value;
            }
            fp fpVar3 = this.f19503a;
            long jG = com.google.android.libraries.navigation.internal.aew.e.g(jLongValue);
            long[] jArr = fpVar3.f19518a;
            int i7 = ((int) jG) & fpVar3.f19520c;
            long j8 = jArr[i7];
            if (j8 == 0) {
                return false;
            }
            if (jLongValue == j8) {
                return fpVar3.f19519b[i7] == value;
            }
            do {
                fpVar = this.f19503a;
                i7 = (i7 + 1) & fpVar.f19520c;
                j7 = jArr[i7];
                if (j7 == 0) {
                    return false;
                }
            } while (jLongValue != j7);
            if (fpVar.f19519b[i7] == value) {
                return true;
            }
        }
        return false;
    }

    public final void d(Consumer consumer) {
        fp fpVar = this.f19503a;
        fj fjVar = new fj(fpVar);
        if (fpVar.f19521d) {
            fjVar.f19501a = fpVar.f19522e;
            consumer.accept(fjVar);
        }
        int i7 = this.f19503a.f19522e;
        while (i7 != 0) {
            i7--;
            if (this.f19503a.f19518a[i7] != 0) {
                fjVar.f19501a = i7;
                consumer.accept(fjVar);
            }
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        fp fpVar = this.f19503a;
        if (fpVar.f19521d) {
            consumer.accept(new fj(fpVar, fpVar.f19522e));
        }
        int i7 = this.f19503a.f19522e;
        while (i7 != 0) {
            i7--;
            fp fpVar2 = this.f19503a;
            if (fpVar2.f19518a[i7] != 0) {
                consumer.accept(new fj(fpVar2, i7));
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
            fp fpVar = this.f19503a;
            if (!fpVar.f19521d || fpVar.f19519b[fpVar.f19522e] != value) {
                return false;
            }
            fpVar.m();
            return true;
        }
        fp fpVar2 = this.f19503a;
        long jG = com.google.android.libraries.navigation.internal.aew.e.g(jLongValue);
        long[] jArr = fpVar2.f19518a;
        int i7 = ((int) jG) & fpVar2.f19520c;
        long j7 = jArr[i7];
        if (j7 == 0) {
            return false;
        }
        if (j7 == jLongValue) {
            if (fpVar2.f19519b[i7] != value) {
                return false;
            }
            fpVar2.l(i7);
            return true;
        }
        while (true) {
            fp fpVar3 = this.f19503a;
            i7 = (i7 + 1) & fpVar3.f19520c;
            long j8 = jArr[i7];
            if (j8 == 0) {
                return false;
            }
            if (j8 == jLongValue && fpVar3.f19519b[i7] == value) {
                fpVar3.l(i7);
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19503a.f19525h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
