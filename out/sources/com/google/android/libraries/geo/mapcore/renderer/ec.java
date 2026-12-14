package com.google.android.libraries.geo.mapcore.renderer;

import android.opengl.GLES20;

/* JADX INFO: loaded from: classes4.dex */
public class ec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4951a = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected eb f4952l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final Class f4953m;

    protected ec(Class cls) {
        this.f4953m = cls;
    }

    protected void b(br brVar, ak akVar, w wVar, float[] fArr, float[] fArr2, float[] fArr3) {
        eb ebVar = this.f4952l;
        if (ebVar != null) {
            br.U(ebVar.f4950x, fArr3);
        }
    }

    public final int c() {
        eb ebVar = this.f4952l;
        if (ebVar == null) {
            return 0;
        }
        return ebVar.f4949w;
    }

    public final void d(br brVar) {
        int i7 = this.f4951a + 1;
        this.f4951a = i7;
        if (i7 == 1) {
            eb ebVarG = brVar.g(this.f4953m);
            this.f4952l = ebVarG;
            if (ebVarG.f4949w != 0) {
                return;
            }
            ebVarG.f4949w = brVar.a(ebVarG.b(), ebVarG.a(), ebVarG.d());
            int[] iArr = {0};
            GLES20.glGetIntegerv(35725, iArr, 0);
            brVar.j(ebVarG.f4949w);
            ebVarG.c(brVar, ebVarG.f4949w);
            brVar.j(iArr[0]);
        }
    }

    public final boolean e() {
        return this.f4951a > 0;
    }

    public final void f() {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f4951a > 0);
        int i7 = this.f4951a - 1;
        this.f4951a = i7;
        if (i7 == 0) {
            this.f4952l = null;
        }
    }
}
