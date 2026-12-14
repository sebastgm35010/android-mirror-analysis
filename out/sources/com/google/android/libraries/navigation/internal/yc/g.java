package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class g extends dh implements Serializable, az {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Map f39917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient g f39918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Set f39919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient Set f39920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient Set f39921e;

    public g(Map map, g gVar) {
        this.f39917a = map;
        this.f39918b = gVar;
    }

    public Object a(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f39917a;
    }

    public Object b(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, java.util.Map
    public final void clear() {
        this.f39917a.clear();
        this.f39918b.f39917a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f39918b.containsKey(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.az
    public final az d() {
        return this.f39918b;
    }

    public final Object e(Object obj) {
        Object objRemove = this.f39917a.remove(obj);
        h(objRemove);
        return objRemove;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, java.util.Map
    public final Set entrySet() {
        Set set = this.f39921e;
        if (set != null) {
            return set;
        }
        c cVar = new c(this);
        this.f39921e = cVar;
        return cVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh
    protected final Map f() {
        return this.f39917a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Set values() {
        Set set = this.f39920d;
        if (set != null) {
            return set;
        }
        f fVar = new f(this);
        this.f39920d = fVar;
        return fVar;
    }

    public final void h(Object obj) {
        this.f39918b.f39917a.remove(obj);
    }

    final void i(Map map, Map map2) {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f39917a == null);
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f39918b == null);
        com.google.android.libraries.navigation.internal.ya.ar.a(map.isEmpty());
        com.google.android.libraries.navigation.internal.ya.ar.a(map2.isEmpty());
        com.google.android.libraries.navigation.internal.ya.ar.a(map != map2);
        this.f39917a = map;
        this.f39918b = new d(map2, this);
    }

    public final void j(Object obj, boolean z6, Object obj2, Object obj3) {
        if (z6) {
            h(obj2);
        }
        this.f39918b.f39917a.put(obj3, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, java.util.Map
    public final Set keySet() {
        Set set = this.f39919c;
        if (set != null) {
            return set;
        }
        e eVar = new e(this);
        this.f39919c = eVar;
        return eVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, java.util.Map
    public final Object put(Object obj, Object obj2) {
        a(obj);
        b(obj2);
        boolean zContainsKey = containsKey(obj);
        if (zContainsKey && com.google.android.libraries.navigation.internal.ya.am.a(obj2, get(obj))) {
            return obj2;
        }
        com.google.android.libraries.navigation.internal.ya.ar.f(!containsValue(obj2), "value already present: %s", obj2);
        Object objPut = this.f39917a.put(obj, obj2);
        j(obj, zContainsKey, objPut, obj2);
        return objPut;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, java.util.Map
    public final Object remove(Object obj) {
        if (containsKey(obj)) {
            return e(obj);
        }
        return null;
    }

    public g(Map map, Map map2) {
        i(map, map2);
    }
}
