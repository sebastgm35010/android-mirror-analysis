package com.google.android.libraries.navigation.internal.mk;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final class cb extends bv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    cs f28808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    cq f28809b;

    public cb(View view, ax axVar, bx bxVar, cc ccVar, bt btVar, int i7, boolean z6) {
        super(view, axVar, bxVar, ccVar, btVar, i7, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ck
    public final cs b(cs csVar, Context context) {
        if (csVar == null) {
            return null;
        }
        return this.f28808a;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ck
    public final void d(cs csVar) {
        this.f28808a = csVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ck
    public final cq e() {
        return this.f28809b;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ck
    public final void f(cq cqVar) {
        this.f28809b = cqVar;
    }
}
