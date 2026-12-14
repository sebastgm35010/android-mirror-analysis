package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class dm extends db implements Set {
    protected dm() {
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db
    protected /* bridge */ /* synthetic */ Collection a() {
        throw null;
    }

    protected abstract Set b();

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return obj == this || b().equals(obj);
    }

    protected final boolean g(Collection collection) {
        com.google.android.libraries.navigation.internal.ya.ar.q(collection);
        return ml.j(this, collection);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return b().hashCode();
    }
}
