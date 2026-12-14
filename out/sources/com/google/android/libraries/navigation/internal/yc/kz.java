package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class kz extends dm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ lb f40116a;

    public kz(lb lbVar) {
        this.f40116a = lbVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.libraries.navigation.internal.yc.db, com.google.android.libraries.navigation.internal.yc.dk
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final Set aF() {
        return this.f40116a.f40118a.entrySet();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new ky(aF().iterator());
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
