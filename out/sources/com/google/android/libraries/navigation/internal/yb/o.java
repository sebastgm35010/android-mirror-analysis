package com.google.android.libraries.navigation.internal.yb;

import com.google.android.libraries.navigation.internal.yc.lx;
import java.util.AbstractQueue;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class o extends AbstractQueue {
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return lx.f40159a.listIterator();
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        return true;
    }

    @Override // java.util.Queue
    public final Object peek() {
        return null;
    }

    @Override // java.util.Queue
    public final Object poll() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return 0;
    }
}
