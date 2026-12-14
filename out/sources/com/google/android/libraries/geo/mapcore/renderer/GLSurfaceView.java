package com.google.android.libraries.geo.mapcore.renderer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.google.android.libraries.navigation.internal.ow.fu;
import com.google.android.libraries.navigation.internal.ow.gg;

/* JADX INFO: loaded from: classes4.dex */
public final class GLSurfaceView extends SurfaceView implements SurfaceHolder.Callback, bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private bi f4444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private bh f4445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final gg f4448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private fu f4449g;

    public GLSurfaceView(Context context, gg ggVar, String str) {
        super(context);
        this.f4448f = ggVar;
        this.f4443a = str;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final View a() {
        return this;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void b() {
        bi biVar = this.f4444b;
        if (biVar != null) {
            biVar.a();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void c() {
        this.f4447e = true;
        bi biVar = this.f4444b;
        if (biVar != null) {
            biVar.b();
            this.f4444b = null;
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i7) {
        fu fuVar = this.f4449g;
        return fuVar == null ? super.canScrollHorizontally(i7) : fuVar.a();
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i7) {
        fu fuVar = this.f4449g;
        return fuVar == null ? super.canScrollVertically(i7) : fuVar.a();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void d() {
        bi biVar = this.f4444b;
        if (biVar != null) {
            biVar.c();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void e() {
        bi biVar = this.f4444b;
        if (biVar != null) {
            biVar.d();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void f() {
        bi biVar = this.f4444b;
        if (biVar != null) {
            biVar.e();
        }
    }

    protected final void finalize() throws Throwable {
        try {
            bi biVar = this.f4444b;
            if (biVar != null) {
                biVar.b();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void g() {
        bi biVar = this.f4444b;
        if (biVar != null) {
            biVar.f();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final boolean h() {
        bi biVar = this.f4444b;
        if (biVar != null) {
            return biVar.k();
        }
        return false;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected final void onAttachedToWindow() {
        bi biVar;
        super.onAttachedToWindow();
        if (this.f4447e) {
            return;
        }
        bh bhVar = this.f4445c;
        if (this.f4446d && bhVar != null && ((biVar = this.f4444b) == null || biVar.j())) {
            bk bkVar = new bk(bhVar, this.f4443a);
            this.f4444b = bkVar;
            bkVar.c();
        }
        this.f4446d = false;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected final void onDetachedFromWindow() {
        this.f4446d = true;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void setGestureController$ar$class_merging(fu fuVar) {
        this.f4449g = fuVar;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void setGlThreadPriority$ar$ds() {
        bi biVar = this.f4444b;
        if (biVar != null) {
            biVar.l();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void setRenderer(bh bhVar) {
        this.f4444b = new bk(bhVar, this.f4443a);
        this.f4445c = bhVar;
        getHolder().addCallback(this);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void setTransparent(boolean z6) {
        if (z6) {
            setAlpha(0.0f);
        } else {
            setAlpha(1.0f);
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void setVisibility(int i7) {
        if (getVisibility() != i7) {
            super.setVisibility(i7);
            gg ggVar = this.f4448f;
            if (ggVar != null) {
                ggVar.a(i7);
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i7, int i8, int i9) {
        bi biVar = this.f4444b;
        if (biVar != null) {
            biVar.i(i8, i9);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        bi biVar = this.f4444b;
        if (biVar != null) {
            biVar.g(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        bi biVar = this.f4444b;
        if (biVar != null) {
            biVar.h();
        }
    }
}
