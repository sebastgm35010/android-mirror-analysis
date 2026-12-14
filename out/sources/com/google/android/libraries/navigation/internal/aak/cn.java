package com.google.android.libraries.navigation.internal.aak;

import android.graphics.Point;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.navigation.internal.aaf.ew;

/* JADX INFO: loaded from: classes4.dex */
final class cn implements com.google.android.libraries.navigation.internal.aal.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LatLng f7384a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ co f7385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ew f7386c;

    public cn(co coVar) {
        this.f7385b = coVar;
        this.f7386c = coVar.f7391d;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(com.google.android.libraries.navigation.internal.aal.aw awVar) {
        awVar.j();
        Point pointA = awVar.f7766a.l().a(this.f7386c.Q());
        this.f7384a = co.e(awVar, pointA.x, pointA.y);
    }
}
