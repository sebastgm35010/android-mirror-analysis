package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class ch extends dm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Set f39794a;

    public ch(Set set) {
        this.f39794a = set;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dm, com.google.android.libraries.navigation.internal.yc.db
    /* JADX INFO: renamed from: a */
    protected final /* synthetic */ Collection aF() {
        return this.f39794a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f39794a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dm
    /* JADX INFO: renamed from: b */
    protected final Set a() {
        return this.f39794a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return obj != null && bp.c(this.f39794a, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return bp.b(this, collection);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        return obj != null && bp.d(this.f39794a, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        return g(collection);
    }
}
