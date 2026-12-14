package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class r extends js {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f40227a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ae aeVar, Map map) {
        super(map);
        this.f40227a = aeVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.js, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        gx.e(iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.f40089d.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return this == obj || this.f40089d.keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f40089d.keySet().hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.js, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new q(this, this.f40089d.entrySet().iterator());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.js, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Collection collection = (Collection) this.f40089d.remove(obj);
        if (collection == null) {
            return false;
        }
        int size = collection.size();
        collection.clear();
        this.f40227a.f39723b -= size;
        return size > 0;
    }
}
