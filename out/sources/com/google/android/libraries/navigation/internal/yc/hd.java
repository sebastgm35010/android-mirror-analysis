package com.google.android.libraries.navigation.internal.yc;

import java.util.AbstractSequentialList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
final class hd extends AbstractSequentialList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ hj f39971a;

    public hd(hj hjVar) {
        this.f39971a = hjVar;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i7) {
        hh hhVar = new hh(this.f39971a, i7);
        return new hc(hhVar, hhVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f39971a.f40001d;
    }
}
