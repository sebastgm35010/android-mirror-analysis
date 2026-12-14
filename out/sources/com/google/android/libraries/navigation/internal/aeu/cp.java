package com.google.android.libraries.navigation.internal.aeu;

import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
final class cp extends com.google.android.libraries.navigation.internal.aer.by {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cq f18682a;

    public cp(cq cqVar) {
        this.f18682a = cqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.by
    public final String a() {
        return this.f18682a.f18684b;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.by
    public final void c() {
    }

    @Override // com.google.android.libraries.navigation.internal.aer.by
    public final void d(com.google.android.libraries.navigation.internal.aer.bu buVar) {
        com.google.android.libraries.navigation.internal.aer.bv bvVar = new com.google.android.libraries.navigation.internal.aer.bv();
        bvVar.f18390a = Collections.singletonList(new com.google.android.libraries.navigation.internal.aer.z(this.f18682a.f18683a));
        bvVar.f18391b = com.google.android.libraries.navigation.internal.aer.c.f18396a;
        buVar.b(bvVar.a());
    }
}
