package com.google.android.libraries.navigation.internal.yz;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.de;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
final class i extends de {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f42162a;

    public i(List list) {
        ar.q(list);
        this.f42162a = list;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.de, com.google.android.libraries.navigation.internal.yc.db
    /* JADX INFO: renamed from: a */
    protected final /* synthetic */ Collection aF() {
        return this.f42162a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f42162a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.de, java.util.List
    public final void add(int i7, Object obj) {
        ar.r(obj, "this list cannot contain null");
        this.f42162a.add(i7, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.de, java.util.List
    public final boolean addAll(int i7, Collection collection) {
        return this.f42162a.addAll(i7, m.a(collection));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.de
    protected final List b() {
        return this.f42162a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.de, java.util.List
    public final ListIterator listIterator() {
        return new j(this.f42162a.listIterator());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.de, java.util.List
    public final Object set(int i7, Object obj) {
        ar.r(obj, "this list cannot contain null");
        return this.f42162a.set(i7, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.de, java.util.List
    public final List subList(int i7, int i8) {
        return new i(this.f42162a.subList(i7, i8));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.de, java.util.List
    public final ListIterator listIterator(int i7) {
        return new j(this.f42162a.listIterator(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Queue
    public final boolean add(Object obj) {
        ar.r(obj, "this list cannot contain null");
        return this.f42162a.add(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection
    public final boolean addAll(Collection collection) {
        return this.f42162a.addAll(m.a(collection));
    }
}
