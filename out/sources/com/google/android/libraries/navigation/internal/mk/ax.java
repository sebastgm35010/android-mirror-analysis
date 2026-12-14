package com.google.android.libraries.navigation.internal.mk;

import android.content.res.Configuration;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private bl f28737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private be f28738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cr f28739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private co f28740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private cx f28741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private bb f28742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private bg f28743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private cv f28744h;

    protected ax(Configuration configuration) {
        com.google.android.libraries.navigation.internal.ya.ar.l(cy.f28840a.add(this), "Environment was already registered.");
        com.google.android.libraries.navigation.internal.ya.ar.q(configuration);
        new Configuration(configuration);
    }

    protected abstract bb a();

    public final bb b() {
        if (this.f28742f == null) {
            this.f28742f = a();
        }
        return this.f28742f;
    }

    protected abstract be c();

    public final be d() {
        if (this.f28738b == null) {
            this.f28738b = c();
        }
        return this.f28738b;
    }

    protected abstract bg e();

    public final bg f() {
        if (this.f28743g == null) {
            this.f28743g = e();
        }
        return this.f28743g;
    }

    protected abstract bl g();

    public final bl h() {
        if (this.f28737a == null) {
            this.f28737a = g();
        }
        return this.f28737a;
    }

    protected abstract co i();

    public final co j() {
        if (this.f28740d == null) {
            this.f28740d = i();
        }
        return this.f28740d;
    }

    protected abstract cr k();

    public final cr l() {
        if (this.f28739c == null) {
            this.f28739c = k();
        }
        return this.f28739c;
    }

    protected abstract cv m();

    public final cv n() {
        if (this.f28744h == null) {
            this.f28744h = m();
        }
        return this.f28744h;
    }

    protected abstract cx o();

    public final cx p() {
        if (this.f28741e == null) {
            this.f28741e = o();
        }
        return this.f28741e;
    }
}
