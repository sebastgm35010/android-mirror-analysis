package com.google.android.libraries.navigation.internal.pk;

import com.google.android.libraries.geo.mapcore.renderer.eo;
import com.google.android.libraries.geo.mapcore.renderer.eq;
import com.google.android.libraries.navigation.internal.ps.ai;
import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pm.b f31947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f31948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ai f31949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f31950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f31951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f31952f;

    public h(com.google.android.libraries.navigation.internal.pm.b bVar, String str, ai aiVar, int i7, float[] fArr) {
        super(fArr[0], fArr[1]);
        this.f31947a = bVar;
        this.f31948b = str;
        this.f31949c = aiVar;
        this.f31950d = i7;
        this.f31951e = fArr[2];
        this.f31952f = fArr[3];
    }

    @Override // com.google.android.libraries.navigation.internal.pk.i
    public final float c() {
        return this.f31951e;
    }

    @Override // com.google.android.libraries.navigation.internal.pk.i
    public final eq j() {
        eo eoVarB = this.f31947a.b(this.f31948b, this.f31949c, this.f31950d);
        if (eoVarB != null) {
            return new eq(er.q(eoVarB));
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.pk.i
    public final float k() {
        return this.f31952f;
    }
}
