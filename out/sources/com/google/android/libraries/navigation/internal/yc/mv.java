package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class mv extends jx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ mx f40197a;

    public mv(mx mxVar) {
        this.f40197a = mxVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jx
    public final Set b() {
        return new mu(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f40197a.k(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!this.f40197a.k(obj)) {
            return null;
        }
        mx mxVar = this.f40197a;
        Objects.requireNonNull(obj);
        return mxVar.i(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        return (Map) this.f40197a.f40199a.remove(obj);
    }
}
