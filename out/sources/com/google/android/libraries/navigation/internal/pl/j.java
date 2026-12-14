package com.google.android.libraries.navigation.internal.pl;

import com.google.android.libraries.geo.mapcore.api.model.ap;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ap f31978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f31979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31980c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f31981d = m.f32014a;

    final boolean a(com.google.android.libraries.navigation.internal.oj.t tVar) {
        if (this.f31978a == null) {
            return true;
        }
        float fG = tVar.g();
        float f7 = this.f31979b;
        return fG > f7 + f7 || fG < f7 / 2.0f || !this.f31978a.l(tVar.t().f3723b);
    }
}
