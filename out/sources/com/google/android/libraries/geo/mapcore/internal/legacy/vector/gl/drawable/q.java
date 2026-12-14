package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.Build;
import com.google.android.libraries.geo.mapcore.renderer.bm;
import com.google.android.libraries.geo.mapcore.renderer.bp;
import com.google.android.libraries.geo.mapcore.renderer.br;
import com.google.android.libraries.geo.mapcore.renderer.cp;
import com.google.android.libraries.geo.mapcore.renderer.eu;
import com.google.android.libraries.geo.mapcore.renderer.ev;
import com.google.android.libraries.geo.mapcore.renderer.fb;
import com.google.android.libraries.geo.mapcore.renderer.fc;
import com.google.android.libraries.navigation.internal.ace.fq;
import com.google.android.libraries.navigation.internal.ps.ba;
import com.google.android.libraries.navigation.internal.ps.bk;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.ci;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fq f4182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4183b;

    protected q(byte[] bArr, int i7, bx bxVar, az azVar, bm bmVar, com.google.android.libraries.geo.mapcore.renderer.ag agVar, com.google.android.libraries.navigation.internal.nu.v vVar, com.google.android.libraries.navigation.internal.ps.ai aiVar, eu euVar, GmmTextureStyleIdShaderState gmmTextureStyleIdShaderState, byte b7, fc fcVar, boolean z6, List list, com.google.android.libraries.geo.mapcore.renderer.ax axVar, fq fqVar) {
        boolean z7;
        cp cpVar;
        this.f4182a = fqVar;
        if (com.google.android.libraries.geo.mapcore.renderer.ad.a(bArr)) {
            com.google.android.libraries.geo.mapcore.renderer.ad adVar = new com.google.android.libraries.geo.mapcore.renderer.ad(bArr);
            cp cpVar2 = new cp(new com.google.android.libraries.geo.mapcore.renderer.ac(adVar), adVar.f4508a, adVar.f4509b);
            this.f4183b = bArr.length;
            cpVar = cpVar2;
            z7 = true;
        } else {
            try {
                float[] fArr = aiVar.G;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPurgeable = true;
                options.inInputShareable = true;
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                if (bArr[0] == -1 && bArr[1] == -40) {
                    config = Bitmap.Config.RGB_565;
                }
                Bitmap.Config config2 = config;
                options.inPreferredConfig = config2;
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, i7, bArr.length - i7, options);
                if (bitmapDecodeByteArray != null) {
                    if (Build.VERSION.SDK_INT >= 26 && bitmapDecodeByteArray.getConfig() != config2) {
                        bitmapDecodeByteArray = bitmapDecodeByteArray.copy(config2, false);
                    }
                    if (fArr != null) {
                        int width = bitmapDecodeByteArray.getWidth();
                        int height = bitmapDecodeByteArray.getHeight();
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config2);
                        if (bitmapCreateBitmap == null) {
                            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.h(com.google.android.libraries.navigation.internal.ye.an.FULL)).F(1004)).t("Bitmap creation failed. width %d height %d", width, height);
                            bitmapDecodeByteArray = null;
                        } else {
                            Paint paint = new Paint();
                            paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(fArr)));
                            new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeByteArray, 0.0f, 0.0f, paint);
                            bitmapDecodeByteArray = bitmapCreateBitmap;
                        }
                    }
                } else {
                    bitmapDecodeByteArray = null;
                }
                if (bitmapDecodeByteArray == null) {
                    ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.h(com.google.android.libraries.navigation.internal.ye.an.FULL)).F(1006)).s("Can't load GLRaster bitmap for tile %s", bxVar);
                    return;
                }
                int width2 = bitmapDecodeByteArray.getWidth();
                int height2 = bitmapDecodeByteArray.getHeight();
                boolean zA = bp.a().a(false);
                bitmapDecodeByteArray = zA ? bitmapDecodeByteArray : cp.e(bitmapDecodeByteArray, bitmapDecodeByteArray.getConfig(), false);
                int width3 = bitmapDecodeByteArray.getWidth();
                int height3 = bitmapDecodeByteArray.getHeight();
                this.f4183b = bitmapDecodeByteArray.getByteCount();
                z7 = zA;
                cpVar = new cp(new com.google.android.libraries.geo.mapcore.renderer.j(bitmapDecodeByteArray), width2, height2, width3, height3, false);
            } catch (OutOfMemoryError unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1007)).s("Can't load GLRaster bitmap for tile %s", bxVar);
                return;
            }
        }
        com.google.android.libraries.geo.mapcore.renderer.af afVar = vVar != null ? new com.google.android.libraries.geo.mapcore.renderer.af(vVar.f29522a, vVar.f29523b, 0L, 0L) : null;
        com.google.android.libraries.navigation.internal.pz.an anVar = afVar != null ? new com.google.android.libraries.navigation.internal.pz.an(agVar, bxVar, azVar.f4147a, afVar, z6) : new com.google.android.libraries.navigation.internal.pz.an(agVar, bxVar, azVar.f4147a, fcVar, z6);
        if (gmmTextureStyleIdShaderState != null) {
            float f7 = b7;
            fb fbVarE = z7 ? e(0.0f, 1.0f, 0.0f, 1.0f, f7, bmVar) : e(cpVar.c(), cpVar.a(), cpVar.d(), cpVar.b(), f7, bmVar);
            fbVarE.e(true);
            anVar.v(fbVarE);
            anVar.u(gmmTextureStyleIdShaderState);
        } else {
            if (z7) {
                br brVar = axVar.f4562r;
                if (brVar.f4666l == null) {
                    brVar.f4666l = new fb("unit_square_strip", new float[]{0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f}, 17, 5, null);
                }
                anVar.v(brVar.f4666l);
            } else {
                float fC = cpVar.c();
                float fA = cpVar.a();
                float fD = cpVar.d();
                float fB = cpVar.b();
                anVar.v(new fb("raster", new float[]{0.0f, 1.0f, 0.0f, fC, fD, 0.0f, 0.0f, 0.0f, fC, fB, 1.0f, 1.0f, 0.0f, fA, fD, 1.0f, 0.0f, 0.0f, fA, fB}, 17, 5, bmVar));
            }
            anVar.u(euVar);
        }
        anVar.A(0, new ev("raster", cpVar, 2, 1));
        anVar.s(1, 771);
        anVar.f4536t = 519;
        list.add(anVar);
        anVar.B(false);
    }

    public static byte c(ai aiVar, ba baVar, int i7) {
        af afVar = new af(baVar, i7);
        int iC = aiVar.f4075f.c(afVar);
        if (iC == 1) {
            aiVar.f4080k.add(new com.google.android.libraries.navigation.internal.pp.d());
        } else if (iC == 3) {
            com.google.android.libraries.navigation.internal.ye.j.a aVar = com.google.android.libraries.navigation.internal.ye.j.f40274b;
            new ag(aiVar, "raster", 4);
            ((com.google.android.libraries.navigation.internal.ye.h) aVar.F(1021)).o();
            return (byte) 0;
        }
        return aiVar.f4075f.a(afVar);
    }

    public static q d(bx bxVar, az azVar, bm bmVar, ci ciVar, com.google.android.libraries.geo.mapcore.renderer.ax axVar, com.google.android.libraries.geo.mapcore.renderer.ag agVar, eu euVar, GmmTextureStyleIdShaderState gmmTextureStyleIdShaderState, ai aiVar, List list) {
        bk bkVar = (bk) ciVar.next();
        byte[] bArr = bkVar.f32533a;
        if (bArr == null) {
            return null;
        }
        com.google.android.libraries.navigation.internal.ps.ai aiVarE = aiVar.f4070a.e(bkVar);
        if (aiVarE.f32380h) {
            return null;
        }
        return new q(bArr, 0, bxVar, azVar, bmVar, agVar, null, aiVarE, euVar, gmmTextureStyleIdShaderState, c(aiVar, bkVar.f32537q, bkVar.f32538r), com.google.android.libraries.navigation.internal.pz.an.k(bkVar, aiVarE), true, list, axVar, bkVar.f32534b);
    }

    private static fb e(float f7, float f8, float f9, float f10, float f11, bm bmVar) {
        return new fb("raster", new float[]{0.0f, 1.0f, 0.0f, f7, f9, f11, 0.0f, 0.0f, 0.0f, f7, f10, f11, 1.0f, 1.0f, 0.0f, f8, f9, f11, 1.0f, 0.0f, 0.0f, f8, f10, f11}, 2065, 5, bmVar);
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.g
    public final int a() {
        return this.f4183b;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.g
    public final int b() {
        return 96;
    }
}
