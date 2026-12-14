package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends bz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f32321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f32322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f32323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f32324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public fu f32325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private er f32326f;

    public a() {
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bz
    public final ca a() {
        if (this.f32326f == null) {
            int i7 = er.f39868d;
            this.f32326f = lr.f40142a;
        }
        if (this.f32325e != null) {
            return new p(this.f32326f, null, this.f32322b, this.f32323c, this.f32324d, this.f32325e);
        }
        throw new IllegalStateException("Missing required properties: featuresForRestrictedZoneHighlighting");
    }

    public a(ca caVar) {
        this.f32326f = caVar.b();
        this.f32321a = null;
        this.f32322b = caVar.d();
        this.f32323c = caVar.f();
        this.f32324d = caVar.e();
        this.f32325e = caVar.c();
    }
}
