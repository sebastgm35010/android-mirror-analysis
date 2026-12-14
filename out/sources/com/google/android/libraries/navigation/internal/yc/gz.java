package com.google.android.libraries.navigation.internal.yc;

import java.util.AbstractSequentialList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
final class gz extends AbstractSequentialList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Object f39964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hj f39965b;

    public gz(hj hjVar, Object obj) {
        this.f39964a = obj;
        this.f39965b = hjVar;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i7) {
        return new hi(this.f39965b, this.f39964a, i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        hf hfVar = (hf) this.f39965b.f40000c.get(this.f39964a);
        if (hfVar == null) {
            return 0;
        }
        return hfVar.f39979c;
    }
}
