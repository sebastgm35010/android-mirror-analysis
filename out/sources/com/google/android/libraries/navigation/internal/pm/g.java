package com.google.android.libraries.navigation.internal.pm;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.libraries.geo.mapcore.renderer.bf;

/* JADX INFO: loaded from: classes4.dex */
final class g implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bf f32158a;

    public g(bf bfVar) {
        this.f32158a = bfVar;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f32158a.b(motionEvent);
    }
}
