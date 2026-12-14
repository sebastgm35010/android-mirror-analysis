package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class dd extends dk implements Iterator {
    protected dd() {
    }

    protected abstract Iterator a();

    @Override // com.google.android.libraries.navigation.internal.yc.dk
    protected /* bridge */ /* synthetic */ Object aF() {
        throw null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return a().hasNext();
    }

    public Object next() {
        return a().next();
    }

    public void remove() {
        a().remove();
    }
}
