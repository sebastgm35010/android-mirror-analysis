package com.google.android.libraries.navigation.internal.yz;

import com.google.android.libraries.navigation.internal.yc.db;
import com.google.android.libraries.navigation.internal.yc.dh;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class k extends dh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Set f42164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Collection f42165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Map f42166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ l f42167d;

    public k(l lVar, Map map) {
        this.f42166c = map;
        this.f42167d = lVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f42166c;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, java.util.Map
    public final boolean containsValue(Object obj) {
        return ((db) values()).d(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, java.util.Map
    public final Set entrySet() {
        Set set = this.f42164a;
        if (set != null) {
            return set;
        }
        c cVar = new c(this.f42166c.entrySet());
        this.f42164a = cVar;
        return cVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh
    protected final Map f() {
        return this.f42166c;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        List listC = this.f42167d.c(obj);
        if (listC.isEmpty()) {
            return null;
        }
        return listC;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, java.util.Map
    public final Collection values() {
        Collection collection = this.f42165b;
        if (collection != null) {
            return collection;
        }
        e eVar = new e(this.f42166c.values(), entrySet());
        this.f42165b = eVar;
        return eVar;
    }
}
