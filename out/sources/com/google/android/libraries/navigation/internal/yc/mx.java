package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class mx extends av implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f40199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.br f40200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Map f40201c;

    public mx(Map map, com.google.android.libraries.navigation.internal.ya.br brVar) {
        this.f40199a = map;
        this.f40200b = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.av, com.google.android.libraries.navigation.internal.yc.mz
    public final Object a(Object obj, Object obj2) {
        Map map;
        if (obj2 == null || (map = (Map) jy.e(j(), obj)) == null) {
            return null;
        }
        return jy.e(map, obj2);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.av, com.google.android.libraries.navigation.internal.yc.mz
    public final Object b(Object obj, Object obj2, Object obj3) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        com.google.android.libraries.navigation.internal.ya.ar.q(obj2);
        com.google.android.libraries.navigation.internal.ya.ar.q(obj3);
        Map map = (Map) this.f40199a.get(obj);
        if (map == null) {
            Map map2 = this.f40199a;
            Map mapB = Cdo.b();
            map2.put(obj, mapB);
            map = mapB;
        }
        return map.put(obj2, obj3);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.av
    public final Iterator c() {
        return new mp(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.av
    public final void e() {
        this.f40199a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.av, com.google.android.libraries.navigation.internal.yc.mz
    public final boolean f(Object obj, Object obj2) {
        Map map;
        return (obj2 == null || (map = (Map) jy.e(j(), obj)) == null || !jy.l(map, obj2)) ? false : true;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.mz
    public final int h() {
        Iterator it = this.f40199a.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((Map) it.next()).size();
        }
        return size;
    }

    public final Map i(Object obj) {
        return new ms(this, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.mz
    public final Map j() {
        Map map = this.f40201c;
        if (map != null) {
            return map;
        }
        mv mvVar = new mv(this);
        this.f40201c = mvVar;
        return mvVar;
    }

    public final boolean k(Object obj) {
        return obj != null && jy.l(this.f40199a, obj);
    }
}
