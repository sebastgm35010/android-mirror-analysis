package com.google.android.libraries.navigation.internal.pm;

import android.view.MotionEvent;
import android.view.View;
import com.google.android.libraries.geo.mapcore.renderer.bf;

/* JADX INFO: loaded from: classes4.dex */
final class i implements View.OnHoverListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bf f32160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ j f32161b;

    public i(j jVar, bf bfVar) {
        this.f32160a = bfVar;
        this.f32161b = jVar;
    }

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        return this.f32160a.a(motionEvent, new h(this));
    }
}
