package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
abstract class ae extends an implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Map f39722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int f39723b;

    protected ae(Map map) {
        com.google.android.libraries.navigation.internal.ya.ar.a(map.isEmpty());
        this.f39722a = map;
    }

    public abstract Collection a();

    public Collection b() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public Collection c(Object obj) {
        Collection collectionA = (Collection) this.f39722a.get(obj);
        if (collectionA == null) {
            collectionA = a();
        }
        return f(obj, collectionA);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public Collection d(Object obj) {
        Collection collection = (Collection) this.f39722a.remove(obj);
        if (collection == null) {
            return b();
        }
        Collection collectionA = a();
        collectionA.addAll(collection);
        this.f39723b -= collection.size();
        collection.clear();
        return e(collectionA);
    }

    public Collection e(Collection collection) {
        throw null;
    }

    public Collection f(Object obj, Collection collection) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final int i() {
        return this.f39723b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public final Collection j() {
        return this instanceof md ? new al(this) : new ak(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public final Collection k() {
        return new am(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public final Iterator l() {
        return new l(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public final Iterator m() {
        return new k(this);
    }

    final List n(Object obj, List list, y yVar) {
        return list instanceof RandomAccess ? new u(this, obj, list, yVar) : new aa(this, obj, list, yVar);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public Map o() {
        return new o(this, this.f39722a);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public Set p() {
        return new r(this, this.f39722a);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final void q() {
        Iterator it = this.f39722a.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f39722a.clear();
        this.f39723b = 0;
    }

    final void r(Map map) {
        this.f39722a = map;
        this.f39723b = 0;
        for (Collection collection : map.values()) {
            com.google.android.libraries.navigation.internal.ya.ar.a(!collection.isEmpty());
            this.f39723b += collection.size();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final boolean s(Object obj) {
        return this.f39722a.containsKey(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an, com.google.android.libraries.navigation.internal.yc.jz
    public final boolean t(Object obj, Object obj2) {
        Collection collection = (Collection) this.f39722a.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f39723b++;
            return true;
        }
        Collection collectionA = a();
        if (!collectionA.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f39723b++;
        this.f39722a.put(obj, collectionA);
        return true;
    }
}
