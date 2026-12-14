package com.google.android.libraries.navigation.internal.ow;

import android.content.Context;
import android.view.Choreographer;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.renderer.GLSurfaceView;
import com.google.android.libraries.geo.mapcore.renderer.GLTextureView;

/* JADX INFO: loaded from: classes4.dex */
final class fv implements com.google.android.libraries.navigation.internal.ya.br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ gi f30768a;

    public fv(gi giVar) {
        this.f30768a = giVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0049  */
    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    /* JADX WARN: Code duplicated, block: B:26:0x0064 A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:19:0x0055, B:23:0x005c, B:27:0x006c, B:26:0x0064), top: B:49:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0071 A[Catch: all -> 0x0075, TRY_ENTER, TryCatch #1 {all -> 0x0075, blocks: (B:3:0x0008, B:29:0x0071, B:32:0x0077, B:42:0x00d0, B:41:0x00cd, B:38:0x00c8), top: B:51:0x0008, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final /* bridge */ /* synthetic */ Object a() {
        boolean z6;
        boolean z7;
        Throwable th;
        boolean z8;
        com.google.android.libraries.geo.mapcore.renderer.bg gLTextureView;
        gi giVar = this.f30768a;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMapActivityEnvironment.createGLView");
        try {
            com.google.android.libraries.navigation.internal.pz.al alVar = (com.google.android.libraries.navigation.internal.pz.al) giVar.f30798k.a();
            gg ggVar = new gg(alVar);
            Context context = giVar.f30792e;
            giVar.f30799l.b();
            Boolean.TRUE.booleanValue();
            boolean zD = giVar.f30799l.d();
            String strC = giVar.f30799l.c();
            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("GLViewFactory.createGLView");
            if (zD) {
                z6 = true;
                if (dVarB2 != null) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                try {
                    if (com.google.android.libraries.navigation.internal.qw.d.f33904b && z6) {
                        gLTextureView = new GLTextureView(context, ggVar, strC);
                    } else {
                        GLSurfaceView gLSurfaceView = new GLSurfaceView(context, ggVar, strC);
                        gLSurfaceView.setZOrderOnTop(false);
                        gLTextureView = gLSurfaceView;
                    }
                    gLTextureView.setTransparent(true);
                    if (dVarB2 != null) {
                        Trace.endSection();
                    }
                    gLTextureView.setRenderer(alVar);
                    gLTextureView.a().setFocusable(true);
                    gLTextureView.a().setImportantForAccessibility(2);
                    com.google.android.libraries.navigation.internal.of.a aVar = new com.google.android.libraries.navigation.internal.of.a(alVar.f33037d, alVar.f33049p, giVar.c(), giVar.f30806s, ((Integer) alVar.f33046m.a()).intValue(), alVar.f33044k, alVar.f33045l, Choreographer.getInstance());
                    alVar.f33048o = new com.google.android.libraries.navigation.internal.os.b(aVar, alVar.f33045l, alVar.f33036c);
                    alVar.f33038e = gLTextureView;
                    alVar.f33042i = aVar;
                    aVar.f();
                    if (dVarB != null) {
                        Trace.endSection();
                    }
                    return gLTextureView;
                } catch (Throwable th2) {
                    th = th2;
                    z7 = z8;
                }
            } else {
                z7 = dVarB2 == null;
                try {
                    if ((context.getApplicationInfo().flags & 536870912) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (dVarB2 != null) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    if (com.google.android.libraries.navigation.internal.qw.d.f33904b) {
                        GLSurfaceView gLSurfaceView2 = new GLSurfaceView(context, ggVar, strC);
                        gLSurfaceView2.setZOrderOnTop(false);
                        gLTextureView = gLSurfaceView2;
                    } else {
                        GLSurfaceView gLSurfaceView3 = new GLSurfaceView(context, ggVar, strC);
                        gLSurfaceView3.setZOrderOnTop(false);
                        gLTextureView = gLSurfaceView3;
                    }
                    gLTextureView.setTransparent(true);
                    if (dVarB2 != null) {
                        Trace.endSection();
                    }
                    gLTextureView.setRenderer(alVar);
                    gLTextureView.a().setFocusable(true);
                    gLTextureView.a().setImportantForAccessibility(2);
                    com.google.android.libraries.navigation.internal.of.a aVar2 = new com.google.android.libraries.navigation.internal.of.a(alVar.f33037d, alVar.f33049p, giVar.c(), giVar.f30806s, ((Integer) alVar.f33046m.a()).intValue(), alVar.f33044k, alVar.f33045l, Choreographer.getInstance());
                    alVar.f33048o = new com.google.android.libraries.navigation.internal.os.b(aVar2, alVar.f33045l, alVar.f33036c);
                    alVar.f33038e = gLTextureView;
                    alVar.f33042i = aVar2;
                    aVar2.f();
                    if (dVarB != null) {
                        Trace.endSection();
                    }
                    return gLTextureView;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (true != z7) {
                try {
                    Trace.endSection();
                } catch (Throwable th4) {
                    th.addSuppressed(th4);
                }
            }
            throw th;
        } catch (Throwable th5) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                }
            }
            throw th5;
        }
    }
}
