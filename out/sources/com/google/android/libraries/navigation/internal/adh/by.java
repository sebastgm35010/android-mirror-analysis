package com.google.android.libraries.navigation.internal.adh;

import java.util.AbstractMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class by extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bu f15140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f15141b;

    public by(Map map, bu buVar) {
        this.f15141b = map;
        this.f15140a = buVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new bx(this, this.f15141b.entrySet());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2 = this.f15141b.get(obj);
        if (obj2 == null) {
            return null;
        }
        return this.f15140a.a(obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        Object objPut = this.f15141b.put(obj, Integer.valueOf(((bm) obj2).a()));
        if (objPut == null) {
            return null;
        }
        return this.f15140a.a(objPut);
    }
}
