package com.google.android.libraries.navigation.internal.kq;

import com.google.android.libraries.navigation.internal.adh.cy;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final cy f27781m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public aq f27782n;

    public j(k kVar, cy cyVar) {
        super(kVar);
        this.f27781m = cyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kq.f
    public final com.google.android.libraries.navigation.internal.kv.t b() {
        if (this.f27770c) {
            throw new IllegalStateException("do not reuse LogEventBuilder");
        }
        this.f27770c = true;
        return ((k) this.f27768a).f27760g.a(this);
    }
}
