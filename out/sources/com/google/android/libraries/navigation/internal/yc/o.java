package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
class o extends jx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient Map f40217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ae f40218b;

    public o(ae aeVar, Map map) {
        this.f40218b = aeVar;
        this.f40217a = map;
    }

    final Map.Entry a(Map.Entry entry) {
        Object key = entry.getKey();
        return new eh(key, this.f40218b.f(key, (Collection) entry.getValue()));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jx
    public final Set b() {
        return new m(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Map map = this.f40217a;
        ae aeVar = this.f40218b;
        if (map == aeVar.f39722a) {
            aeVar.q();
        } else {
            gx.e(new n(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return jy.l(this.f40217a, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f40217a.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        Collection collection = (Collection) jy.e(this.f40217a, obj);
        if (collection == null) {
            return null;
        }
        return this.f40218b.f(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f40217a.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jx, java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.f40218b.x();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.f40217a.remove(obj);
        if (collection == null) {
            return null;
        }
        Collection collectionA = this.f40218b.a();
        collectionA.addAll(collection);
        this.f40218b.f39723b -= collection.size();
        collection.clear();
        return collectionA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f40217a.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f40217a.toString();
    }
}
