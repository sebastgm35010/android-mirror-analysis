package com.google.android.libraries.navigation.internal.mp;

import com.google.android.libraries.navigation.internal.mk.bw;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.cx;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f28987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final cx f28988d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f28989f;

    public t(cw cwVar, Object obj, cx cxVar, boolean z6) {
        super(cwVar);
        this.f28987c = obj;
        this.f28988d = cxVar;
        this.f28989f = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.d, com.google.android.libraries.navigation.internal.mp.w
    public final void b(cx cxVar, ck ckVar) {
        if (!this.f28989f) {
            super.b(cxVar, ckVar);
        } else {
            if (cxVar.a(this.f28962a, this.f28987c, ckVar)) {
                return;
            }
            this.f28988d.a(this.f28962a, this.f28987c, ckVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.mp.d, com.google.android.libraries.navigation.internal.mp.w
    public final boolean c() {
        return this.f28989f;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.w
    public final bw d(ck ckVar) {
        return new s(this.f28962a, ckVar, this.f28988d, this.f28963b, this.f28987c);
    }

    public t(cw cwVar, Object obj, boolean z6) {
        this(cwVar, obj, com.google.android.libraries.navigation.internal.mk.a.f28708e, z6);
    }
}
