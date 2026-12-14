package com.google.android.libraries.geo.mapcore.renderer;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes4.dex */
public final class dt implements aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dr f4906a = new dr(EGL10.EGL_NO_DISPLAY);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final dq f4907b = new dq(EGL10.EGL_NO_CONTEXT);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ds f4908c = new ds(EGL10.EGL_NO_SURFACE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ai f4909d = new Cdo();

    public static EGLConfig b(dp dpVar) {
        com.google.android.libraries.navigation.internal.ya.ar.a(true);
        return dpVar.f4902a;
    }

    public static EGLContext c(dq dqVar) {
        com.google.android.libraries.navigation.internal.ya.ar.a(true);
        return dqVar.f4903a;
    }

    public static EGLDisplay d(dr drVar) {
        com.google.android.libraries.navigation.internal.ya.ar.a(drVar instanceof dr);
        return drVar.f4904a;
    }

    public static EGLSurface e(ds dsVar) {
        com.google.android.libraries.navigation.internal.ya.ar.a(true);
        return dsVar.f4905a;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.aj
    public final ai a() {
        return f4909d;
    }
}
