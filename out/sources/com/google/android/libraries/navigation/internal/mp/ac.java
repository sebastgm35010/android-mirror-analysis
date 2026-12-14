package com.google.android.libraries.navigation.internal.mp;

import com.google.android.libraries.navigation.internal.mk.bw;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.cx;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.mu.bi;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class ac extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dd f28954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final cx f28955d;

    public ac(cw cwVar, dd ddVar, cx cxVar) {
        super(cwVar);
        ar.r(ddVar, "Null should never be used in place of a VmFunction. If you want to pass a null value, use VmFunction.of(null).");
        this.f28954c = ddVar;
        this.f28955d = cxVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.d, com.google.android.libraries.navigation.internal.mp.w
    public final void b(cx cxVar, ck ckVar) {
        ar.k(this.f28954c.b());
        Object objA = this.f28954c.a(cs.f28837t);
        if (cxVar.a(this.f28962a, objA, ckVar)) {
            return;
        }
        this.f28955d.a(this.f28962a, objA, ckVar);
    }

    @Override // com.google.android.libraries.navigation.internal.mp.d, com.google.android.libraries.navigation.internal.mp.w
    public final boolean c() {
        if (this.f28954c.b()) {
            return bi.a(this.f28954c.a(cs.f28837t));
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.w
    public final bw d(ck ckVar) {
        return new ab(this.f28962a, ckVar, this.f28955d, this.f28963b, this.f28954c);
    }
}
