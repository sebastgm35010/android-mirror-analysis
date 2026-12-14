package com.google.android.libraries.navigation.internal.ps;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ci implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f32636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f32637b = 0;

    public ci(List list) {
        this.f32636a = list;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bl next() {
        int i7 = this.f32637b;
        this.f32637b = i7 + 1;
        return (bl) this.f32636a.get(i7);
    }

    public final bl b() {
        return (bl) this.f32636a.get(this.f32637b);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f32637b < this.f32636a.size();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("remove() not supported");
    }
}
