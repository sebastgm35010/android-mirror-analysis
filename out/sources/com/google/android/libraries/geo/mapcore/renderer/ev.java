package com.google.android.libraries.geo.mapcore.renderer;

import android.graphics.Bitmap;
import android.opengl.ETC1Util;
import android.opengl.GLUtils;
import com.google.android.exoplayer2.C;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class ev {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public cp f5034b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private br f5039g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f5041i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    bs f5035c = bs.f4679a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5040h = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qt.b f5036d = new com.google.android.libraries.navigation.internal.qt.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5037e = C.TIME_UNSET;

    public ev(String str, cp cpVar, int i7, int i8) {
        this.f5034b = null;
        this.f5033a = str;
        this.f5034b = cpVar;
        this.f5041i = i7;
        if (cpVar == null || cpVar.f4805j) {
            this.f5038f = i8;
        } else {
            this.f5038f = 1;
        }
    }

    public final void b(br brVar) {
        int i7;
        int i8 = this.f5040h + 1;
        this.f5040h = i8;
        if (i8 == 1) {
            bs bsVarE = brVar.e(this.f5033a);
            this.f5035c = bsVarE;
            cp cpVar = this.f5034b;
            if (cpVar != null) {
                int i9 = this.f5041i;
                int i10 = this.f5038f;
                h hVar = cpVar.f4799d;
                if (hVar != null) {
                    cpVar.f4796a = hVar.a();
                } else {
                    ac acVar = cpVar.f4806k;
                    if (acVar != null) {
                        ad adVar = acVar.f4507a;
                        acVar.f4507a = null;
                        cpVar.f4798c = adVar;
                    }
                }
                Bitmap bitmap = cpVar.f4796a;
                if (bitmap != null) {
                    bs bsVar = brVar.f4667m[0];
                    brVar.C(1, bsVarE);
                    GLUtils.texImage2D(3553, 0, bitmap, 0);
                    brVar.D(i9, i10);
                    brVar.C(1, bsVar);
                    bsVarE.f4683e = bitmap.getWidth() * bitmap.getHeight() * 4;
                    h hVar2 = cpVar.f4799d;
                    if (hVar2 != null) {
                        hVar2.c();
                        cpVar.f4796a = null;
                    }
                } else {
                    byte[] bArr = cpVar.f4797b;
                    if (bArr != null) {
                        int i11 = cpVar.f4800e;
                        if (i11 == 1) {
                            i7 = 6409;
                        } else if (i11 == 2) {
                            i7 = 6410;
                        } else if (i11 == 3) {
                            i7 = 6407;
                        } else {
                            if (i11 != 4) {
                                throw new IllegalArgumentException("Bad number of channels in ImageData buffer");
                            }
                            i7 = 6408;
                        }
                        brVar.F(bsVarE, i7, cpVar.f4803h, cpVar.f4804i, i9, i10, brVar.G(bArr, bArr.length));
                    } else {
                        ad adVar2 = cpVar.f4798c;
                        if (adVar2 != null) {
                            bs bsVar2 = brVar.f4667m[0];
                            brVar.C(1, bsVarE);
                            byte[] bArr2 = adVar2.f4510c;
                            try {
                                ETC1Util.loadTexture(3553, 0, 0, 6408, 33635, new ByteArrayInputStream(bArr2));
                            } catch (IOException unused) {
                                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1291)).p("GlContext error in uploadCompressedTexture:");
                            }
                            brVar.D(i9, i10);
                            brVar.C(1, bsVar2);
                            bsVarE.f4683e = bArr2.length;
                            cpVar.f4798c = null;
                        } else {
                            brVar.E(bsVarE, cpVar.f4801f, cpVar.f4802g, i9, i10);
                        }
                    }
                }
            }
            this.f5039g = brVar;
        }
    }

    public final void c(boolean z6) {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f5040h > 0);
        int i7 = this.f5040h - 1;
        this.f5040h = i7;
        if (i7 != 0 || z6) {
            return;
        }
        br brVar = this.f5039g;
        com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
        brVar.m(this.f5035c);
    }

    public final void d(cp cpVar) {
        if (e()) {
            throw new RuntimeException("Must be called BEFORE set live");
        }
        this.f5034b = cpVar;
    }

    public final boolean e() {
        return this.f5040h > 0;
    }
}
