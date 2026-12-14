package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class gn implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final gi f19897a;

    public gn(gi giVar) {
        this.f19897a = giVar;
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        this.f19897a.forEachRemaining(consumer);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19897a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f19897a.next();
    }
}
