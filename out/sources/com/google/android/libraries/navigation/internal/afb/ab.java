package com.google.android.libraries.navigation.internal.afb;

import java.util.Iterator;
import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ab extends com.google.android.libraries.navigation.internal.afc.u implements ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ai f19290a;

    public ab(ai aiVar) {
        this.f19290a = aiVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ar
    public final com.google.android.libraries.navigation.internal.afc.gi a() {
        return new z(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: b */
    public final com.google.android.libraries.navigation.internal.afc.gi listIterator() {
        return new y(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final com.google.android.libraries.navigation.internal.afc.hj spliterator() {
        return new aa(this, 0, this.f19290a.f19301d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() != null && (entry.getKey() instanceof Long) && entry.getValue() != null && (entry.getValue() instanceof Double)) {
            long jLongValue = ((Long) entry.getKey()).longValue();
            if (this.f19290a.e(jLongValue) && Double.doubleToLongBits(this.f19290a.t(jLongValue)) == Double.doubleToLongBits(((Double) entry.getValue()).doubleValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ar
    public final void d(Consumer consumer) {
        b bVar = new b();
        int i7 = this.f19290a.f19301d;
        for (int i8 = 0; i8 < i7; i8++) {
            ai aiVar = this.f19290a;
            bVar.f19309a = aiVar.f19299b[i8];
            bVar.f19310b = aiVar.f19300c[i8];
            consumer.accept(bVar);
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        int i7 = this.f19290a.f19301d;
        for (int i8 = 0; i8 < i7; i8++) {
            ai aiVar = this.f19290a;
            consumer.accept(new b(aiVar.f19299b[i8], aiVar.f19300c[i8]));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: iterator */
    public final /* synthetic */ Iterator listIterator() {
        return new y(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() == null || !(entry.getKey() instanceof Long) || entry.getValue() == null || !(entry.getValue() instanceof Double)) {
            return false;
        }
        long jLongValue = ((Long) entry.getKey()).longValue();
        double dDoubleValue = ((Double) entry.getValue()).doubleValue();
        int iU = this.f19290a.u(jLongValue);
        if (iU == -1) {
            return false;
        }
        long jDoubleToLongBits = Double.doubleToLongBits(dDoubleValue);
        ai aiVar = this.f19290a;
        if (jDoubleToLongBits != Double.doubleToLongBits(aiVar.f19300c[iU])) {
            return false;
        }
        int i7 = (aiVar.f19301d - iU) - 1;
        long[] jArr = aiVar.f19299b;
        int i8 = iU + 1;
        System.arraycopy(jArr, i8, jArr, iU, i7);
        double[] dArr = this.f19290a.f19300c;
        System.arraycopy(dArr, i8, dArr, iU, i7);
        this.f19290a.f19301d--;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19290a.f19301d;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
