package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
class ju extends db {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Collection f40092a;

    public ju(Collection collection) {
        this.f40092a = collection;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db
    /* JADX INFO: renamed from: a */
    protected final Collection aF() {
        return this.f40092a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f40092a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new jn(this.f40092a.iterator());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return f();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        return lf.a(this, objArr);
    }
}
