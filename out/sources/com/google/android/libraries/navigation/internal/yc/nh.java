package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class nh extends db implements Set {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Collection f40214a;

    public nh(Collection collection) {
        this.f40214a = collection;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db
    /* JADX INFO: renamed from: a */
    protected final Collection aF() {
        return this.f40214a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f40214a;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return ml.i(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return ml.a(this);
    }
}
