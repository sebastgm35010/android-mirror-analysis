package com.google.android.libraries.navigation.internal.yc;

import java.util.AbstractSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
abstract class dy extends AbstractSet {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final dz f39832b;

    public dy(dz dzVar) {
        this.f39832b = dzVar;
    }

    public abstract Object a(int i7);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f39832b.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new dx(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f39832b.f39835c;
    }
}
