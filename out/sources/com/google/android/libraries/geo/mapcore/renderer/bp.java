package com.google.android.libraries.geo.mapcore.renderer;

import android.opengl.GLES20;
import androidx.tracing.Trace;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes4.dex */
public final class bp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static bo f4652a;

    /* JADX WARN: Code duplicated, block: B:11:0x001c A[Catch: all -> 0x0021, PHI: r12
  0x001c: PHI (r12v3 com.google.android.libraries.geo.mapcore.renderer.bo) = 
  (r12v0 com.google.android.libraries.geo.mapcore.renderer.bo)
  (r12v1 com.google.android.libraries.geo.mapcore.renderer.bo)
  (r12v0 com.google.android.libraries.geo.mapcore.renderer.bo)
  (r12v0 com.google.android.libraries.geo.mapcore.renderer.bo)
  (r12v0 com.google.android.libraries.geo.mapcore.renderer.bo)
 binds: [B:72:0x01c5, B:70:0x01ad, B:67:0x01a3, B:18:0x002c, B:10:0x001a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0021, blocks: (B:4:0x0007, B:6:0x000b, B:11:0x001c, B:74:0x01c9, B:76:0x01cd, B:84:0x01f3, B:83:0x01f0, B:85:0x01f4, B:7:0x0011, B:15:0x0024, B:19:0x002d, B:21:0x0036, B:23:0x0044, B:25:0x0073, B:27:0x00a0, B:38:0x00e1, B:41:0x00eb, B:44:0x010a, B:46:0x0138, B:47:0x0146, B:49:0x014c, B:51:0x015a, B:53:0x015f, B:55:0x0167, B:57:0x016f, B:60:0x0176, B:65:0x018b, B:68:0x01a5, B:71:0x01af, B:33:0x00d1, B:79:0x01ea), top: B:90:0x0007, inners: #1, #2 }] */
    public static synchronized bo a() {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        EGLDisplay eGLDisplayEglGetDisplay;
        try {
            if (f4652a == null) {
                com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GlConstantsProvider.createGlConstants");
                try {
                    EGL10 egl10 = (EGL10) EGLContext.getEGL();
                    bo boVar = null;
                    if (egl10 != null) {
                        EGLContext eGLContextEglGetCurrentContext = egl10.eglGetCurrentContext();
                        if (eGLContextEglGetCurrentContext != null) {
                            if (eGLContextEglGetCurrentContext.equals(EGL10.EGL_NO_CONTEXT)) {
                                eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
                                if (!eGLDisplayEglGetDisplay.equals(EGL10.EGL_NO_DISPLAY)) {
                                    egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
                                    int[][] iArr = {new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12326, 8, 12325, 8, 12352, 4, 12344}, new int[]{12326, 8, 12325, 8, 12338, 0, 12344}};
                                    int[][] iArr2 = {new int[]{12440, 2, 12344}, new int[]{12440, 1, 12344}};
                                    int i7 = 0;
                                    EGLContext eGLContext = eGLContextEglGetCurrentContext;
                                    EGLSurface eGLSurface = null;
                                    while (true) {
                                        if (i7 >= 2) {
                                            eGLContextEglGetCurrentContext = eGLContext;
                                            eGLSurfaceEglCreatePbufferSurface = eGLSurface;
                                            break;
                                        }
                                        int[] iArr3 = new int[1];
                                        int i8 = i7;
                                        int[][] iArr4 = iArr2;
                                        c(egl10, eGLDisplayEglGetDisplay, iArr[i7], null, 0, iArr3);
                                        int i9 = iArr3[0];
                                        EGLConfig[] eGLConfigArr = new EGLConfig[i9];
                                        c(egl10, eGLDisplayEglGetDisplay, iArr[i8], eGLConfigArr, i9, iArr3);
                                        if (iArr3[0] > 0) {
                                            eGLContextEglGetCurrentContext = egl10.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], EGL10.EGL_NO_CONTEXT, iArr4[i8]);
                                            b(egl10);
                                            eGLSurfaceEglCreatePbufferSurface = egl10.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], new int[]{12375, 2, 12374, 2, 12344});
                                            b(egl10);
                                            boolean zEglMakeCurrent = egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglGetCurrentContext);
                                            b(egl10);
                                            if (zEglMakeCurrent) {
                                                break;
                                            }
                                            eGLContext = eGLContextEglGetCurrentContext;
                                            eGLSurface = eGLSurfaceEglCreatePbufferSurface;
                                        }
                                        i7 = i8 + 1;
                                        iArr2 = iArr4;
                                    }
                                } else {
                                    eGLSurfaceEglCreatePbufferSurface = null;
                                }
                            } else {
                                eGLSurfaceEglCreatePbufferSurface = null;
                                eGLDisplayEglGetDisplay = null;
                            }
                            if (eGLContextEglGetCurrentContext == null || eGLContextEglGetCurrentContext.equals(EGL10.EGL_NO_CONTEXT)) {
                                com.google.android.libraries.navigation.internal.ye.j.a aVar = com.google.android.libraries.navigation.internal.ye.j.f40274b;
                                new RuntimeException("Failed to create off-screen context");
                                ((com.google.android.libraries.navigation.internal.ye.h) aVar.F(AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD)).p("GlConstantsProvider");
                                if (dVarB != null) {
                                    Trace.endSection();
                                }
                            } else {
                                String strGlGetString = GLES20.glGetString(7936);
                                String strGlGetString2 = GLES20.glGetString(7938);
                                String strGlGetString3 = GLES20.glGetString(7937);
                                int[] iArr5 = new int[1];
                                GLES20.glGetIntegerv(3379, iArr5, 0);
                                int i10 = iArr5[0];
                                if (i10 == 0) {
                                    i10 = 2048;
                                }
                                int i11 = i10;
                                GLES20.glGetIntegerv(35660, iArr5, 0);
                                int i12 = iArr5[0];
                                GLES20.glGetIntegerv(36347, iArr5, 0);
                                int i13 = iArr5[0];
                                int[] iArr6 = new int[2];
                                GLES20.glGetIntegerv(33902, iArr6, 0);
                                int i14 = iArr6[1];
                                GLES20.glGetIntegerv(34921, iArr6, 0);
                                int i15 = iArr6[0];
                                String strGlGetString4 = GLES20.glGetString(7939);
                                bn bnVar = bn.NONE;
                                if (strGlGetString4 != null) {
                                    for (String str : com.google.android.libraries.navigation.internal.ya.bj.b(' ').g(strGlGetString4)) {
                                        if (com.google.android.libraries.navigation.internal.ya.c.c(str, "GL_OES_TEXTURE_NPOT")) {
                                            bnVar = bn.FULL;
                                            break;
                                        }
                                        if (com.google.android.libraries.navigation.internal.ya.c.c(str, "GL_IMG_TEXTURE_NPOT") || com.google.android.libraries.navigation.internal.ya.c.c(str, "GL_NV_TEXTURE_NPOT_2D_MIPMAP")) {
                                            bnVar = bn.CLAMP;
                                        }
                                    }
                                }
                                bn bnVar2 = bnVar;
                                if (eGLSurfaceEglCreatePbufferSurface != null && eGLDisplayEglGetDisplay != null) {
                                    EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
                                    egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface2, eGLSurface2, EGL10.EGL_NO_CONTEXT);
                                    egl10.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                                    egl10.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglGetCurrentContext);
                                }
                                if (strGlGetString == null && strGlGetString2 == null && strGlGetString3 == null && strGlGetString4 == null) {
                                    com.google.android.libraries.navigation.internal.ye.j.a aVar2 = com.google.android.libraries.navigation.internal.ye.j.f40274b;
                                    new RuntimeException("Failed to get GlConstants");
                                    ((com.google.android.libraries.navigation.internal.ye.h) aVar2.F(1281)).p("GlConstantsProvider");
                                    if (dVarB != null) {
                                        Trace.endSection();
                                    }
                                } else {
                                    boVar = new bo(strGlGetString, strGlGetString2, strGlGetString3, i11, i12, i13, i14, i15, bnVar2);
                                    if (dVarB != null) {
                                        Trace.endSection();
                                    }
                                }
                            }
                        } else if (dVarB != null) {
                            Trace.endSection();
                        }
                    } else if (dVarB != null) {
                        Trace.endSection();
                    }
                    f4652a = boVar;
                    if (boVar == null) {
                        f4652a = new bo("invalid", "invalid", "invalid", 2048, 0, 128, 1, 8, bn.NONE);
                    }
                } catch (Throwable th) {
                    if (dVarB == null) {
                        throw th;
                    }
                    try {
                        Trace.endSection();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return f4652a;
    }

    private static void b(EGL10 egl10) {
        egl10.eglGetError();
    }

    private static void c(EGL10 egl10, EGLDisplay eGLDisplay, int[] iArr, EGLConfig[] eGLConfigArr, int i7, int[] iArr2) {
        egl10.eglChooseConfig(eGLDisplay, iArr, eGLConfigArr, i7, iArr2);
    }
}
