package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public abstract class dl extends db implements Queue {
    protected dl() {
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db
    protected /* bridge */ /* synthetic */ Collection a() {
        throw null;
    }

    protected abstract Queue b();

    @Override // java.util.Queue
    public final Object element() {
        return b().element();
    }

    public boolean offer(Object obj) {
        return b().offer(obj);
    }

    @Override // java.util.Queue
    public final Object peek() {
        return b().peek();
    }

    @Override // java.util.Queue
    public final Object poll() {
        return b().poll();
    }

    @Override // java.util.Queue
    public final Object remove() {
        return b().remove();
    }
}
