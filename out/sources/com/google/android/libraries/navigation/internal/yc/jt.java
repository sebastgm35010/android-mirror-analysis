package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class jt extends jr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f40090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final jo f40091b;

    public jt(Map map, jo joVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(map);
        this.f40090a = map;
        this.f40091b = joVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jr
    public final Iterator a() {
        Iterator it = this.f40090a.entrySet().iterator();
        jo joVar = this.f40091b;
        com.google.android.libraries.navigation.internal.ya.ar.q(joVar);
        return gx.d(it, new ji(joVar));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jr, java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f40090a.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f40090a.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2 = this.f40090a.get(obj);
        if (obj2 != null || this.f40090a.containsKey(obj)) {
            return this.f40091b.a(obj2);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.f40090a.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (this.f40090a.containsKey(obj)) {
            return this.f40091b.a(this.f40090a.remove(obj));
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f40090a.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new jw(this);
    }
}
