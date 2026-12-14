package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class gp extends nj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f39947a;

    public gp(Iterator it) {
        this.f39947a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f39947a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f39947a.next();
    }
}
