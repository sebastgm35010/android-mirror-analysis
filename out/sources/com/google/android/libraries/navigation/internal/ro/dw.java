package com.google.android.libraries.navigation.internal.ro;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes4.dex */
public final class dw implements ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f34522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cn f34523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f34524c;

    public dw(Resources resources, cn cnVar, com.google.android.libraries.navigation.internal.hi.d dVar) {
        this.f34522a = resources;
        this.f34523b = cnVar;
        this.f34524c = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ai
    public final c a(com.google.android.libraries.navigation.internal.rs.d dVar) {
        int i7 = dVar.f34796e;
        com.google.android.libraries.navigation.internal.rp.r rVarA = com.google.android.libraries.navigation.internal.rp.r.a(this.f34524c);
        if (i7 != -1) {
            return this.f34523b.a(this.f34522a, i7, rVarA);
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ai
    public final void b() {
        throw null;
    }
}
