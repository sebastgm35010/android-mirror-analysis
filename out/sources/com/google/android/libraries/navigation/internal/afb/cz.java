package com.google.android.libraries.navigation.internal.afb;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class cz extends com.google.android.libraries.navigation.internal.afc.u implements dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dg f19403a;

    public cz(dg dgVar) {
        this.f19403a = dgVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.dz
    public final com.google.android.libraries.navigation.internal.afc.gi aQ() {
        return new cx(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: b */
    public final com.google.android.libraries.navigation.internal.afc.gi listIterator() {
        return new cw(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final com.google.android.libraries.navigation.internal.afc.hj spliterator() {
        return new cy(this, 0, this.f19403a.f19414c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() != null && (entry.getKey() instanceof Long)) {
            long jLongValue = ((Long) entry.getKey()).longValue();
            if (this.f19403a.c(jLongValue) && Objects.equals(this.f19403a.aN(jLongValue), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.dz
    public final void d(Consumer consumer) {
        i iVar = new i();
        int i7 = this.f19403a.f19414c;
        for (int i8 = 0; i8 < i7; i8++) {
            dg dgVar = this.f19403a;
            iVar.f19602a = dgVar.f19412a[i8];
            iVar.f19603b = dgVar.f19413b[i8];
            consumer.accept(iVar);
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        int i7 = this.f19403a.f19414c;
        for (int i8 = 0; i8 < i7; i8++) {
            dg dgVar = this.f19403a;
            consumer.accept(new i(dgVar.f19412a[i8], dgVar.f19413b[i8]));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: iterator */
    public final /* synthetic */ Iterator listIterator() {
        return new cw(this);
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
        int iH = this.f19403a.h(jLongValue);
        if (iH == -1 || !Objects.equals(value, this.f19403a.f19413b[iH])) {
            return false;
        }
        dg dgVar = this.f19403a;
        int i7 = (dgVar.f19414c - iH) - 1;
        int i8 = iH + 1;
        long[] jArr = dgVar.f19412a;
        System.arraycopy(jArr, i8, jArr, iH, i7);
        Object[] objArr = this.f19403a.f19413b;
        System.arraycopy(objArr, i8, objArr, iH, i7);
        dg dgVar2 = this.f19403a;
        int i9 = dgVar2.f19414c - 1;
        dgVar2.f19414c = i9;
        dgVar2.f19413b[i9] = null;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19403a.f19414c;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
