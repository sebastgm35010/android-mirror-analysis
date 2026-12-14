package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ms extends jr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f40192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Map f40193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ mx f40194c;

    public ms(mx mxVar, Object obj) {
        this.f40194c = mxVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        this.f40192a = obj;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jr
    public final Iterator a() {
        c();
        Map map = this.f40193b;
        return map == null ? gu.INSTANCE : new mq(this, map.entrySet().iterator());
    }

    final void b() {
        c();
        Map map = this.f40193b;
        if (map == null || !map.isEmpty()) {
            return;
        }
        mx mxVar = this.f40194c;
        mxVar.f40199a.remove(this.f40192a);
        this.f40193b = null;
    }

    final void c() {
        Map map = this.f40193b;
        if (map != null) {
            if (!map.isEmpty()) {
                return;
            }
            mx mxVar = this.f40194c;
            if (!mxVar.f40199a.containsKey(this.f40192a)) {
                return;
            }
        }
        mx mxVar2 = this.f40194c;
        this.f40193b = (Map) mxVar2.f40199a.get(this.f40192a);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jr, java.util.AbstractMap, java.util.Map
    public final void clear() {
        c();
        Map map = this.f40193b;
        if (map != null) {
            map.clear();
        }
        b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map;
        c();
        return (obj == null || (map = this.f40193b) == null || !jy.l(map, obj)) ? false : true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map map;
        c();
        if (obj == null || (map = this.f40193b) == null) {
            return null;
        }
        return jy.e(map, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        com.google.android.libraries.navigation.internal.ya.ar.q(obj2);
        Map map = this.f40193b;
        return (map == null || map.isEmpty()) ? this.f40194c.b(this.f40192a, obj, obj2) : this.f40193b.put(obj, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        c();
        Map map = this.f40193b;
        if (map == null) {
            return null;
        }
        Object objF = jy.f(map, obj);
        b();
        return objF;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        c();
        Map map = this.f40193b;
        if (map == null) {
            return 0;
        }
        return map.size();
    }
}
