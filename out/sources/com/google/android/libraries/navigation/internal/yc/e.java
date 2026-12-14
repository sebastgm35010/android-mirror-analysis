package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class e extends dm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f39849a;

    public e(g gVar) {
        this.f39849a = gVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.libraries.navigation.internal.yc.db, com.google.android.libraries.navigation.internal.yc.dk
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Set aF() {
        return this.f39849a.f39917a.keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final void clear() {
        this.f39849a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new jj(this.f39849a.entrySet().iterator());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        this.f39849a.e(obj);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        return g(collection);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        return e(collection);
    }
}
