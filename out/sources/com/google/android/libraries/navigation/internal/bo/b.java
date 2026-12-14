package com.google.android.libraries.navigation.internal.bo;

import com.google.android.libraries.navigation.internal.aco.hq;
import com.google.android.libraries.navigation.internal.aco.hs;
import com.google.android.libraries.navigation.internal.zp.l;

/* JADX INFO: loaded from: classes4.dex */
class b extends d.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final hs f20563e;

    public b(l lVar, hq hqVar, hs hsVar, boolean z6, int i7) {
        super(lVar, hqVar, z6, i7);
        this.f20563e = hsVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bo.d.a
    public final boolean a(l lVar, hq hqVar, hs hsVar, int i7) {
        return this.f20563e == hsVar && super.a(lVar, hqVar, hsVar, i7);
    }
}
