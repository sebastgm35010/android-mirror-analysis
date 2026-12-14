package com.google.android.libraries.navigation.internal.aaf;

import android.view.View;
import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes4.dex */
final class ci implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cl f6402a;

    public ci(cl clVar) {
        this.f6402a = clVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f6402a.f6418h.c(com.google.android.libraries.navigation.internal.aav.b.COMPASS_BUTTON_CLICK);
        bv bvVar = this.f6402a.f6430t;
        if (bvVar != null && bvVar.b()) {
            this.f6402a.f6430t.f6377c.b();
            return;
        }
        CameraPosition cameraPositionC = this.f6402a.f6411a.c();
        this.f6402a.f6411a.i(new CameraPosition(cameraPositionC.target, cameraPositionC.zoom, 0.0f, 0.0f), 400);
    }
}
