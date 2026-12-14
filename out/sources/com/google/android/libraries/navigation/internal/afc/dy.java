package com.google.android.libraries.navigation.internal.afc;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class dy extends u implements ex {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ef f19781a;

    public dy(ef efVar) {
        this.f19781a = efVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ex
    public final gi aT() {
        return new dw(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new dv(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new dx(this, 0, this.f19781a.f19792c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        return this.f19781a.containsKey(key) && Objects.equals(this.f19781a.get(key), entry.getValue());
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ex
    public final void d(Consumer consumer) {
        j jVar = new j();
        int i7 = this.f19781a.f19792c;
        for (int i8 = 0; i8 < i7; i8++) {
            ef efVar = this.f19781a;
            jVar.f19999a = efVar.f19790a[i8];
            jVar.f20000b = efVar.f19791b[i8];
            consumer.accept(jVar);
        }
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        int i7 = this.f19781a.f19792c;
        for (int i8 = 0; i8 < i7; i8++) {
            ef efVar = this.f19781a;
            consumer.accept(new j(efVar.f19790a[i8], efVar.f19791b[i8]));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: iterator */
    public final /* synthetic */ Iterator listIterator() {
        return new dv(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        int iE = this.f19781a.e(key);
        if (iE == -1 || !Objects.equals(value, this.f19781a.f19791b[iE])) {
            return false;
        }
        ef efVar = this.f19781a;
        int i7 = (efVar.f19792c - iE) - 1;
        int i8 = iE + 1;
        Object[] objArr = efVar.f19790a;
        System.arraycopy(objArr, i8, objArr, iE, i7);
        Object[] objArr2 = this.f19781a.f19791b;
        System.arraycopy(objArr2, i8, objArr2, iE, i7);
        ef efVar2 = this.f19781a;
        int i9 = efVar2.f19792c - 1;
        efVar2.f19792c = i9;
        efVar2.f19790a[i9] = null;
        efVar2.f19791b[i9] = null;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19781a.f19792c;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
