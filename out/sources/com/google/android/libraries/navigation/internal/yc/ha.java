package com.google.android.libraries.navigation.internal.yc;

import java.util.AbstractSequentialList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
final class ha extends AbstractSequentialList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ hj f39968a;

    public ha(hj hjVar) {
        this.f39968a = hjVar;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i7) {
        return new hh(this.f39968a, i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f39968a.f40001d;
    }
}
