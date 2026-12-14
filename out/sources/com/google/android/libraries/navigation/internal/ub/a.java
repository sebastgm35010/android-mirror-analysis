package com.google.android.libraries.navigation.internal.ub;

import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cy;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cs f37293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f37294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f37295c;

    public a(cs csVar) {
        ar.q(csVar);
        this.f37293a = csVar;
    }

    private final void d() {
        cy.a(this.f37293a);
    }

    public final void a() {
        ar.k(this.f37294b);
        this.f37294b = false;
        if (this.f37295c) {
            d();
        }
    }

    public final void b() {
        if (this.f37294b) {
            this.f37295c = true;
        } else {
            d();
        }
    }

    public final void c() {
        ar.k(!this.f37294b);
        this.f37294b = true;
        this.f37295c = false;
    }
}
