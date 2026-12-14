package com.google.android.libraries.geo.mapcore.renderer;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: renamed from: com.google.android.libraries.geo.mapcore.renderer.do, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
final class Cdo implements ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EGL10 f4901a = (EGL10) EGLContext.getEGL();

    @Override // com.google.android.libraries.geo.mapcore.renderer.ah
    public final int a() {
        return this.f4901a.eglGetError();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ah
    public final dq b(dr drVar, dp dpVar, dq dqVar, int[] iArr) {
        return dq.a(this.f4901a.eglCreateContext(dt.d(drVar), dt.b(dpVar), dt.c(dqVar), iArr));
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ah
    public final dq c() {
        return dq.a(this.f4901a.eglGetCurrentContext());
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ah
    public final dq d() {
        return dt.f4907b;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ah
    public final dr e() {
        return dt.f4906a;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ah
    public final ds f(dr drVar, dp dpVar, Object obj, int[] iArr) {
        EGLSurface eGLSurfaceEglCreateWindowSurface = this.f4901a.eglCreateWindowSurface(dt.d(drVar), dt.b(dpVar), obj, iArr);
        return eGLSurfaceEglCreateWindowSurface == EGL10.EGL_NO_SURFACE ? dt.f4908c : new ds(eGLSurfaceEglCreateWindowSurface);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ah
    public final ds g() {
        return dt.f4908c;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ah
    public final boolean h(dr drVar, dq dqVar) {
        return this.f4901a.eglDestroyContext(dt.d(drVar), dt.c(dqVar));
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ah
    public final boolean i(dr drVar, int[] iArr) {
        return this.f4901a.eglInitialize(dt.d(drVar), iArr);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ah
    public final boolean j(dr drVar, ds dsVar, ds dsVar2, dq dqVar) {
        return this.f4901a.eglMakeCurrent(dt.d(drVar), dt.e(dsVar), dt.e(dsVar2), dt.c(dqVar));
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ah
    public final boolean k(dr drVar, ds dsVar) {
        return this.f4901a.eglSwapBuffers(dt.d(drVar), dt.e(dsVar));
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ah
    public final void l(dr drVar, int[] iArr, dp[] dpVarArr, int[] iArr2) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        this.f4901a.eglChooseConfig(dt.d(drVar), iArr, eGLConfigArr, 1, iArr2);
        dpVarArr[0] = new dp(eGLConfigArr[0]);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ah
    public final void m(dr drVar, ds dsVar) {
        this.f4901a.eglDestroySurface(dt.d(drVar), dt.e(dsVar));
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ah
    public final dr n() {
        EGLDisplay eGLDisplayEglGetDisplay = this.f4901a.eglGetDisplay(null);
        return eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY ? dt.f4906a : new dr(eGLDisplayEglGetDisplay);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ah
    public final void o(dr drVar) {
        this.f4901a.eglTerminate(dt.d(drVar));
    }
}
