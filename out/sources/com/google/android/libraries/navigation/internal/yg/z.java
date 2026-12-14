package com.google.android.libraries.navigation.internal.yg;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class z implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aa f40381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40382b = 0;

    public z(aa aaVar) {
        this.f40381a = aaVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f40382b < this.f40381a.f40308a.f40314b;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i7 = this.f40382b;
        this.f40382b = i7 + 1;
        ac acVar = this.f40381a.f40308a;
        return acVar.e(acVar.f40313a[i7] & 31);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
