package com.google.android.libraries.navigation.internal.mp;

import com.google.android.libraries.navigation.internal.mk.bw;
import com.google.android.libraries.navigation.internal.mk.by;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.cx;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final by f28991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final cx f28992d;

    public v(cw cwVar, by byVar, cx cxVar) {
        super(cwVar);
        this.f28991c = byVar;
        this.f28992d = cxVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.w
    public final bw d(ck ckVar) {
        return new u(this.f28962a, ckVar, this.f28992d, this.f28963b, this.f28991c);
    }
}
