package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class c extends dm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set f39779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ g f39780b;

    public c(g gVar) {
        this.f39780b = gVar;
        this.f39779a = gVar.f39917a.entrySet();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dm, com.google.android.libraries.navigation.internal.yc.db
    /* JADX INFO: renamed from: a */
    protected final /* synthetic */ Collection aF() {
        return this.f39779a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f39779a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dm
    /* JADX INFO: renamed from: b */
    protected final Set aF() {
        return this.f39779a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final void clear() {
        this.f39780b.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return this.f39779a.contains(jy.j((Map.Entry) obj));
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return bp.b(this, collection);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        g gVar = this.f39780b;
        return new a(gVar, gVar.f39917a.entrySet().iterator());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!this.f39779a.contains(obj) || !(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        this.f39780b.f39918b.f39917a.remove(entry.getValue());
        this.f39779a.remove(entry);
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

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return f();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        return lf.a(this, objArr);
    }
}
