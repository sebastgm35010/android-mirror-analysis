package com.google.android.libraries.navigation.internal.pm;

import android.view.MotionEvent;
import com.google.android.libraries.geo.mapcore.renderer.be;

/* JADX INFO: loaded from: classes4.dex */
final class h implements be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f32159a;

    public h(i iVar) {
        this.f32159a = iVar;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.be
    public final boolean a(MotionEvent motionEvent) {
        return this.f32159a.f32161b.f32162a.onHoverEvent(motionEvent);
    }
}
