package com.google.android.libraries.geo.mapcore.renderer;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;

/* JADX INFO: loaded from: classes4.dex */
final class dq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EGLContext f4903a;

    public dq(EGLContext eGLContext) {
        this.f4903a = eGLContext;
    }

    static dq a(EGLContext eGLContext) {
        return eGLContext == EGL10.EGL_NO_CONTEXT ? dt.f4907b : new dq(eGLContext);
    }
}
