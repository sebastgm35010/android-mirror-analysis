package com.google.android.libraries.navigation.internal.wf;

import android.animation.TimeInterpolator;
import android.view.View;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements com.google.android.libraries.navigation.internal.oj.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GoogleMap f38634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oj.t f38635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f38636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.p003if.h f38637d;

    public u(GoogleMap googleMap, com.google.android.libraries.navigation.internal.no.i iVar, com.google.android.libraries.navigation.internal.p003if.h hVar) {
        this.f38634a = googleMap;
        this.f38635b = iVar.c();
        this.f38636c = iVar.a();
        this.f38637d = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.b
    public final int a() {
        return this.f38636c.getMeasuredHeight();
    }

    @Override // com.google.android.libraries.navigation.internal.oj.b
    public final int b() {
        return this.f38636c.getMeasuredWidth();
    }

    @Override // com.google.android.libraries.navigation.internal.oj.b
    public final com.google.android.libraries.navigation.internal.oj.t c() {
        return this.f38635b;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.b
    public final void d(com.google.android.libraries.navigation.internal.ol.d dVar, int i7, TimeInterpolator timeInterpolator) {
        if (!Float.isNaN(dVar.f30062k) || ((com.google.android.libraries.navigation.internal.aef.dr) this.f38637d.b()).f16706d) {
            if (i7 > 0) {
                this.f38634a.animateCamera(CameraUpdateFactory.newCameraPosition(af.a(dVar)), i7, null);
            } else {
                this.f38634a.animateCamera(CameraUpdateFactory.newCameraPosition(af.a(dVar)));
            }
        }
    }
}
