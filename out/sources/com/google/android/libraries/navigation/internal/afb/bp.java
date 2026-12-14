package com.google.android.libraries.navigation.internal.afb;

import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bp extends com.google.android.libraries.navigation.internal.afc.u implements bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bu f19324a;

    public bp(bu buVar) {
        this.f19324a = buVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.bd
    public final com.google.android.libraries.navigation.internal.afc.gi a() {
        return new bk(this.f19324a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final com.google.android.libraries.navigation.internal.afc.gi listIterator() {
        return new bi(this.f19324a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final com.google.android.libraries.navigation.internal.afc.hj spliterator() {
        return new bj(this.f19324a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19324a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        bu buVar;
        long j7;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() != null && (entry.getKey() instanceof Long) && entry.getValue() != null && (entry.getValue() instanceof Integer)) {
            long jLongValue = ((Long) entry.getKey()).longValue();
            int iIntValue = ((Integer) entry.getValue()).intValue();
            if (jLongValue == 0) {
                bu buVar2 = this.f19324a;
                return buVar2.f19342d && buVar2.f19340b[buVar2.f19343e] == iIntValue;
            }
            bu buVar3 = this.f19324a;
            long jG = com.google.android.libraries.navigation.internal.aew.e.g(jLongValue);
            long[] jArr = buVar3.f19339a;
            int i7 = ((int) jG) & buVar3.f19341c;
            long j8 = jArr[i7];
            if (j8 == 0) {
                return false;
            }
            if (jLongValue == j8) {
                return buVar3.f19340b[i7] == iIntValue;
            }
            do {
                buVar = this.f19324a;
                i7 = (i7 + 1) & buVar.f19341c;
                j7 = jArr[i7];
                if (j7 == 0) {
                    return false;
                }
            } while (jLongValue != j7);
            if (buVar.f19340b[i7] == iIntValue) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.bd
    public final void d(Consumer consumer) {
        bu buVar = this.f19324a;
        bo boVar = new bo(buVar);
        if (buVar.f19342d) {
            boVar.f19322a = buVar.f19343e;
            consumer.accept(boVar);
        }
        int i7 = this.f19324a.f19343e;
        while (i7 != 0) {
            i7--;
            if (this.f19324a.f19339a[i7] != 0) {
                boVar.f19322a = i7;
                consumer.accept(boVar);
            }
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        bu buVar = this.f19324a;
        if (buVar.f19342d) {
            consumer.accept(new bo(buVar, buVar.f19343e));
        }
        int i7 = this.f19324a.f19343e;
        while (i7 != 0) {
            i7--;
            bu buVar2 = this.f19324a;
            if (buVar2.f19339a[i7] != 0) {
                consumer.accept(new bo(buVar2, i7));
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() == null || !(entry.getKey() instanceof Long) || entry.getValue() == null || !(entry.getValue() instanceof Integer)) {
            return false;
        }
        long jLongValue = ((Long) entry.getKey()).longValue();
        int iIntValue = ((Integer) entry.getValue()).intValue();
        if (jLongValue == 0) {
            bu buVar = this.f19324a;
            if (!buVar.f19342d || buVar.f19340b[buVar.f19343e] != iIntValue) {
                return false;
            }
            buVar.w();
            return true;
        }
        bu buVar2 = this.f19324a;
        long jG = com.google.android.libraries.navigation.internal.aew.e.g(jLongValue);
        long[] jArr = buVar2.f19339a;
        int i7 = ((int) jG) & buVar2.f19341c;
        long j7 = jArr[i7];
        if (j7 == 0) {
            return false;
        }
        if (j7 == jLongValue) {
            if (buVar2.f19340b[i7] != iIntValue) {
                return false;
            }
            buVar2.v(i7);
            return true;
        }
        while (true) {
            bu buVar3 = this.f19324a;
            i7 = (i7 + 1) & buVar3.f19341c;
            long j8 = jArr[i7];
            if (j8 == 0) {
                return false;
            }
            if (j8 == jLongValue && buVar3.f19340b[i7] == iIntValue) {
                buVar3.v(i7);
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19324a.f19346h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
