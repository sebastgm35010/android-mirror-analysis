package com.google.android.libraries.geo.mapcore.renderer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import com.google.android.libraries.navigation.internal.ow.fu;
import com.google.android.libraries.navigation.internal.ow.gg;

/* JADX INFO: loaded from: classes4.dex */
public final class GLTextureView extends TextureView implements TextureView.SurfaceTextureListener, bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private bi f4451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private bh f4452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final gg f4455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private fu f4456g;

    public GLTextureView(Context context, gg ggVar, String str) {
        super(context);
        this.f4455f = ggVar;
        this.f4450a = str;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final View a() {
        return this;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void b() {
        bi biVar = this.f4451b;
        if (biVar != null) {
            biVar.a();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void c() {
        this.f4454e = true;
        bi biVar = this.f4451b;
        if (biVar != null) {
            biVar.b();
            this.f4451b = null;
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i7) {
        fu fuVar = this.f4456g;
        return fuVar == null ? super.canScrollHorizontally(i7) : fuVar.a();
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i7) {
        fu fuVar = this.f4456g;
        return fuVar == null ? super.canScrollVertically(i7) : fuVar.a();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void d() {
        bi biVar = this.f4451b;
        if (biVar != null) {
            biVar.c();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void e() {
        bi biVar = this.f4451b;
        if (biVar != null) {
            biVar.d();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void f() {
        bi biVar = this.f4451b;
        if (biVar != null) {
            biVar.e();
        }
    }

    protected final void finalize() throws Throwable {
        try {
            bi biVar = this.f4451b;
            if (biVar != null) {
                biVar.b();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void g() {
        bi biVar = this.f4451b;
        if (biVar != null) {
            biVar.f();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final boolean h() {
        bi biVar = this.f4451b;
        if (biVar != null) {
            return biVar.k();
        }
        return false;
    }

    @Override // android.view.TextureView, android.view.View
    protected final void onAttachedToWindow() {
        bi biVar;
        super.onAttachedToWindow();
        if (this.f4454e) {
            return;
        }
        bh bhVar = this.f4452c;
        if (this.f4453d && bhVar != null && ((biVar = this.f4451b) == null || biVar.j())) {
            bk bkVar = new bk(bhVar, this.f4450a);
            this.f4451b = bkVar;
            bkVar.c();
        }
        this.f4453d = false;
    }

    @Override // android.view.View
    protected final void onDetachedFromWindow() {
        this.f4453d = true;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i7, int i8) {
        bi biVar = this.f4451b;
        if (biVar != null) {
            biVar.g(surfaceTexture);
            this.f4451b.i(i7, i8);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        bi biVar = this.f4451b;
        if (biVar == null) {
            return true;
        }
        biVar.h();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i7, int i8) {
        bi biVar = this.f4451b;
        if (biVar != null) {
            biVar.i(i7, i8);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void setGestureController$ar$class_merging(fu fuVar) {
        this.f4456g = fuVar;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void setGlThreadPriority$ar$ds() {
        bi biVar = this.f4451b;
        if (biVar != null) {
            biVar.l();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void setRenderer(bh bhVar) {
        if (this.f4451b != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
        this.f4452c = bhVar;
        this.f4451b = new bk(bhVar, this.f4450a);
        setSurfaceTextureListener(this);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bg
    public final void setTransparent(boolean z6) {
        if (z6) {
            setAlpha(0.0f);
            setOpaque(false);
        } else {
            setAlpha(1.0f);
            setOpaque(true);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i7) {
        if (getVisibility() != i7) {
            super.setVisibility(i7);
            gg ggVar = this.f4455f;
            if (ggVar != null) {
                ggVar.a(i7);
            }
        }
    }
}
