package com.google.android.libraries.navigation.internal.ow;

import android.graphics.Point;

/* JADX INFO: loaded from: classes4.dex */
public final class gq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oj.t f30820a;

    public gq(com.google.android.libraries.navigation.internal.oj.t tVar) {
        this.f30820a = tVar;
    }

    public final Point a(com.google.android.libraries.geo.mapcore.api.model.r rVar) {
        int[] iArrR = com.google.android.libraries.navigation.internal.oj.j.r(this.f30820a, com.google.android.libraries.geo.mapcore.api.model.h.c(rVar));
        if (iArrR == null) {
            return null;
        }
        return new Point(iArrR[0], iArrR[1]);
    }

    public final com.google.android.libraries.geo.mapcore.api.model.r b(Point point) {
        com.google.android.libraries.geo.mapcore.api.model.z zVarJ = com.google.android.libraries.navigation.internal.oj.j.j(this.f30820a, point.x, point.y, new float[8]);
        if (zVarJ == null) {
            return null;
        }
        return com.google.android.libraries.geo.mapcore.api.model.h.a(zVarJ);
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("camera", this.f30820a);
        return akVarB.toString();
    }
}
