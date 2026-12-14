package com.google.android.libraries.navigation.internal.afc;

import java.util.Iterator;
import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class cn extends u implements dd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cu f19717a;

    public cn(cu cuVar) {
        this.f19717a = cuVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.dd
    public final gi a() {
        return new cl(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new ck(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new cm(this, 0, this.f19717a.f19728d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getValue() != null && (entry.getValue() instanceof Long)) {
            Object key = entry.getKey();
            if (this.f19717a.containsKey(key) && this.f19717a.q(key) == ((Long) entry.getValue()).longValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.dd
    public final void d(Consumer consumer) {
        g gVar = new g();
        int i7 = this.f19717a.f19728d;
        for (int i8 = 0; i8 < i7; i8++) {
            cu cuVar = this.f19717a;
            gVar.f19880a = cuVar.f19726b[i8];
            gVar.f19881b = cuVar.f19727c[i8];
            consumer.accept(gVar);
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        int i7 = this.f19717a.f19728d;
        for (int i8 = 0; i8 < i7; i8++) {
            cu cuVar = this.f19717a;
            consumer.accept(new g(cuVar.f19726b[i8], cuVar.f19727c[i8]));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: iterator */
    public final /* synthetic */ Iterator listIterator() {
        return new ck(this);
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
        int iP = this.f19717a.p(key);
        if (iP == -1) {
            return false;
        }
        cu cuVar = this.f19717a;
        if (jLongValue != cuVar.f19727c[iP]) {
            return false;
        }
        int i7 = (cuVar.f19728d - iP) - 1;
        Object[] objArr = cuVar.f19726b;
        int i8 = iP + 1;
        System.arraycopy(objArr, i8, objArr, iP, i7);
        long[] jArr = this.f19717a.f19727c;
        System.arraycopy(jArr, i8, jArr, iP, i7);
        cu cuVar2 = this.f19717a;
        int i9 = cuVar2.f19728d - 1;
        cuVar2.f19728d = i9;
        cuVar2.f19726b[i9] = null;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19717a.f19728d;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
