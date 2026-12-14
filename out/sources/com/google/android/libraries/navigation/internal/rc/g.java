package com.google.android.libraries.navigation.internal.rc;

import com.google.android.libraries.navigation.internal.acb.ad;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f33970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.sn.h f33971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.sn.f f33972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ad f33973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m f33974e;

    @Override // com.google.android.libraries.navigation.internal.rc.a
    public final b a() {
        q qVar;
        m mVar;
        ad adVar = this.f33973d;
        if (adVar != null && (qVar = this.f33970a) != null && (mVar = this.f33974e) != null) {
            return new h(adVar, qVar, mVar, this.f33971b, this.f33972c);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f33973d == null) {
            sb.append(" guidanceUpdateEvent");
        }
        if (this.f33970a == null) {
            sb.append(" prototypeNavigationData");
        }
        if (this.f33974e == null) {
            sb.append(" guidanceMode");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.rc.a
    public final void b(m mVar) {
        if (mVar == null) {
            throw new NullPointerException("Null guidanceMode");
        }
        this.f33974e = mVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.a
    public final void c(ad adVar) {
        if (adVar == null) {
            throw new NullPointerException("Null guidanceUpdateEvent");
        }
        this.f33973d = adVar;
    }
}
