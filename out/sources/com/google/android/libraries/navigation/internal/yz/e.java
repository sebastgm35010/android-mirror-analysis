package com.google.android.libraries.navigation.internal.yz;

import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.yc.bp;
import com.google.android.libraries.navigation.internal.yc.db;
import com.google.android.libraries.navigation.internal.yc.gx;
import com.google.android.libraries.navigation.internal.yc.lf;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class e extends db {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Collection f42157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set f42158b;

    public e(Collection collection, Set set) {
        this.f42157a = collection;
        this.f42158b = set;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db
    /* JADX INFO: renamed from: a */
    protected final Collection aF() {
        return this.f42157a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f42157a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return d(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return bp.b(this, collection);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new d(this.f42158b.iterator());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Iterator it = iterator();
        while (it.hasNext()) {
            if (am.a(it.next(), obj)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.db, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        return gx.h(iterator(), collection);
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
