package com.google.android.libraries.navigation.internal.qg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.afa.de;
import com.google.android.libraries.navigation.internal.ps.aa;
import com.google.android.libraries.navigation.internal.ps.z;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f33623a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.qg.d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f33624b = Color.argb(255, 0, 0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f33625c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33626d;

    public d(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f33626d = aVar;
    }

    private static Bitmap b(Bitmap bitmap, int i7, int i8, Rect rect) {
        byte b7;
        ar.k(bitmap.getHeight() > 0 && (bitmap.getHeight() + (-2)) % 4 == 0);
        ar.k(bitmap.getWidth() > 0 && (bitmap.getWidth() + (-2)) % 4 == 0);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i9 = width - 2;
        int i10 = height - 2;
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        de deVar = new de();
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        int i13 = 0;
        int i14 = 0;
        int i15 = -1;
        for (int i16 = 1; i16 < width - 1; i16++) {
            boolean z7 = iArr[i16] == -16777216;
            int i17 = iArr[i16 + ((height - 1) * width)];
            if (z7 != z6) {
                deVar.c(i12);
                z6 = z7;
                i12 = 0;
            }
            i12++;
            if (z7) {
                i14++;
            } else {
                i13++;
            }
            if (i17 == -16777216) {
                if (i15 == -1) {
                    i15 = i16 - 1;
                }
                i11++;
            }
        }
        deVar.c(i12);
        int[] iArrM = deVar.M(new int[deVar.f19180b]);
        deVar.clear();
        int i18 = i15;
        int i19 = 0;
        int i20 = -1;
        int i21 = 1;
        int i22 = 0;
        boolean z8 = false;
        int i23 = 0;
        int i24 = 0;
        while (i21 < height - 1) {
            int i25 = i21 * width;
            int i26 = height;
            boolean z9 = iArr[i25] == -16777216;
            int i27 = iArr[(i25 + width) - 1];
            if (z9 != z8) {
                deVar.c(i22);
                z8 = z9;
                i22 = 0;
            }
            i22++;
            if (z9) {
                i23++;
            } else {
                i19++;
            }
            if (i27 == -16777216) {
                b7 = -1;
                if (i20 == -1) {
                    i20 = i21 - 1;
                }
                i24++;
            } else {
                b7 = -1;
            }
            i21++;
            height = i26;
        }
        deVar.c(i22);
        int[] iArrM2 = deVar.M(new int[deVar.f19180b]);
        float fE = com.google.android.libraries.navigation.internal.qh.d.e(i7, i13, i14, i11);
        float f7 = com.google.android.libraries.navigation.internal.qh.d.f(i8, i19, i23, i24);
        int iD = com.google.android.libraries.navigation.internal.qh.d.d(fE, i13, i14);
        int iC = com.google.android.libraries.navigation.internal.qh.d.c(f7, i19, i23);
        rect.set(new Rect(i18, i20, iD - ((iD - i18) - Math.max(i11, i7)), iC - ((iC - i20) - Math.max(i24, i8))));
        float fE2 = com.google.android.libraries.navigation.internal.qh.d.e(i7, i13, i14, i11);
        float f8 = com.google.android.libraries.navigation.internal.qh.d.f(i8, i19, i23, i24);
        if (fE2 == 1.0f && f8 == 1.0f) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i9, i10, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, width + 1, width, 0, 0, i9, i10);
            return bitmapCreateBitmap;
        }
        int iD2 = com.google.android.libraries.navigation.internal.qh.d.d(fE2, i13, i14);
        int iC2 = com.google.android.libraries.navigation.internal.qh.d.c(f8, i19, i23);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iD2, iC2, Bitmap.Config.ARGB_8888);
        float fE3 = com.google.android.libraries.navigation.internal.qh.d.e(i7, i13, i14, i11);
        float f9 = com.google.android.libraries.navigation.internal.qh.d.f(i8, i19, i23, i24);
        int iD3 = com.google.android.libraries.navigation.internal.qh.d.d(fE3, i13, i14);
        int iC3 = com.google.android.libraries.navigation.internal.qh.d.c(f9, i19, i23);
        float[] fArrB = com.google.android.libraries.navigation.internal.qh.d.b(iArrM, fE3);
        float[] fArrB2 = com.google.android.libraries.navigation.internal.qh.d.b(iArrM2, f9);
        int[] iArr2 = new int[iD3 * iC3];
        for (int i28 = 0; i28 < iC3; i28++) {
            for (int i29 = 0; i29 < iD3; i29++) {
                iArr2[(i28 * iD3) + i29] = iArr[((int) com.google.android.libraries.navigation.internal.qh.d.a(fArrB, i29 + 0.5f)) + (((int) com.google.android.libraries.navigation.internal.qh.d.a(fArrB2, i28 + 0.5f)) * width)];
            }
        }
        bitmapCreateBitmap2.setPixels(iArr2, 0, iD2, 0, 0, iD2, iC2);
        return bitmapCreateBitmap2;
    }

    private static final boolean c(z zVar) {
        return !zVar.e().equals(z.f32782a);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x04ac  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Bitmap a(Bitmap[] bitmapArr, com.google.android.libraries.navigation.internal.qh.g gVar, Rect rect) {
        Rect rect2;
        Bitmap bitmap;
        Bitmap bitmapCopy;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Bitmap bitmapCopy2;
        boolean z6 = ((com.google.android.libraries.navigation.internal.nv.f) ((com.google.android.libraries.navigation.internal.nv.p) this.f33626d.a()).c()).f29606d;
        Rect rect3 = new Rect();
        Bitmap bitmap2 = null;
        Bitmap bitmap3 = null;
        int i12 = 0;
        while (i12 < bitmapArr.length) {
            if (bitmapArr[i12] != 0) {
                com.google.android.libraries.navigation.internal.qh.a aVar = (com.google.android.libraries.navigation.internal.qh.a) gVar;
                z zVar = (z) aVar.f33708a.get(i12);
                if (zVar.f().contains(".9.png") && aVar.f33713f) {
                    Rect rectA = c.a(aVar.f33709b, aVar.f33710c * 4.0f, com.google.android.libraries.navigation.internal.ph.b.e(aVar.f33712e, z6));
                    bitmapCopy = b(bitmapArr[i12], rectA.width(), rectA.height(), rect3);
                } else {
                    try {
                        Bitmap bitmap4 = bitmapArr[i12];
                        bitmapCopy = bitmap4.copy(bitmap4.getConfig(), true);
                    } catch (OutOfMemoryError unused) {
                        Bitmap bitmap5 = bitmap2;
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1231)).s("Out of memory copying icon %s", zVar);
                        return bitmap5;
                    }
                }
                if (bitmapCopy == null) {
                    return bitmap2;
                }
                try {
                    int iC = zVar.c();
                    int i13 = ViewCompat.MEASURED_STATE_MASK;
                    if ((iC & ViewCompat.MEASURED_STATE_MASK) == 0) {
                        int i14 = iC & ViewCompat.MEASURED_SIZE_MASK;
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCopy.getWidth(), bitmapCopy.getHeight(), Bitmap.Config.ARGB_8888);
                        int height = bitmapCopy.getHeight() * bitmapCopy.getWidth();
                        int[] iArr = new int[height];
                        bitmapCopy.getPixels(iArr, 0, bitmapCopy.getWidth(), 0, 0, bitmapCopy.getWidth(), bitmapCopy.getHeight());
                        int i15 = 0;
                        while (i15 < height) {
                            int i16 = iArr[i15];
                            int i17 = i16 | i13;
                            if (i17 != i13 && i17 != -1) {
                                iArr[i15] = (f33624b & i16) | i14;
                            }
                            i15++;
                            i13 = ViewCompat.MEASURED_STATE_MASK;
                        }
                        bitmapCreateBitmap.setPixels(iArr, 0, bitmapCopy.getWidth(), 0, 0, bitmapCopy.getWidth(), bitmapCopy.getHeight());
                        bitmapCopy = bitmapCreateBitmap;
                    }
                    int iA = zVar.a();
                    if (((-16777216) & iA) != 0) {
                        if (bitmapCopy.isMutable() && bitmapCopy.hasAlpha()) {
                            bitmapCopy2 = bitmapCopy;
                            i11 = 1;
                        } else {
                            i11 = 1;
                            bitmapCopy2 = bitmapCopy.copy(Bitmap.Config.ARGB_8888, true);
                        }
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i11, i11, Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap2.setPixel(0, 0, iA);
                        Paint paint = new Paint();
                        Canvas canvas = new Canvas(bitmapCopy2);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.MULTIPLY));
                        canvas.drawBitmap(bitmapCreateBitmap2, new Rect(0, 0, 1, 1), new Rect(0, 0, bitmapCopy2.getWidth(), bitmapCopy2.getHeight()), paint);
                        bitmapCopy = bitmapCopy2;
                    }
                    if (bitmap3 == null) {
                        if (c(zVar)) {
                            aa aaVarE = zVar.e();
                            int i18 = ((com.google.android.libraries.navigation.internal.ps.j) aaVarE).f32708a;
                            int i19 = ((com.google.android.libraries.navigation.internal.ps.j) aaVarE).f32709b;
                            int i20 = ((com.google.android.libraries.navigation.internal.ps.j) aaVarE).f32710c;
                            int i21 = ((com.google.android.libraries.navigation.internal.ps.j) aaVarE).f32711d;
                            if (i18 < 0 || i18 > 1024 || i19 < 0 || i19 > 1024 || i20 < 0 || i20 > 1024 || i21 < 0 || i21 > 1024) {
                                ((com.google.android.libraries.navigation.internal.ye.h) f33623a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1229)).s("Cannot pad with icon with invalid values: %s", aaVarE);
                                z6 = z6;
                                rect3 = rect3;
                                bitmap3 = bitmapCopy;
                            } else {
                                Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(bitmapCopy.getWidth() + i18 + i20, bitmapCopy.getHeight() + i19 + i21, Bitmap.Config.ARGB_8888);
                                new Canvas(bitmapCreateBitmap3).drawBitmap(bitmapCopy, new Rect(0, 0, bitmapCopy.getWidth(), bitmapCopy.getHeight()), new Rect(i18, i19, bitmapCopy.getWidth() + i18, bitmapCopy.getHeight() + i19), (Paint) null);
                                bitmap3 = bitmapCreateBitmap3;
                                z6 = z6;
                                rect3 = rect3;
                            }
                        } else {
                            z6 = z6;
                            rect3 = rect3;
                            bitmap3 = bitmapCopy;
                        }
                    } else if (c(zVar)) {
                        aa aaVarE2 = zVar.e();
                        int i22 = ((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32708a;
                        if (i22 < 0 || i22 > 1024 || (i8 = ((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32709b) < 0 || i8 > 1024 || (i9 = ((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32710c) < 0 || i9 > 1024 || (i10 = ((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32711d) < 0 || i10 > 1024) {
                            ((com.google.android.libraries.navigation.internal.ye.h) f33623a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1228)).s("Cannot pad with icon with invalid values: %s", aaVarE2);
                            aaVarE2 = z.f32782a;
                        }
                        int width = bitmap3.getWidth();
                        int height2 = bitmap3.getHeight();
                        int width2 = bitmapCopy.getWidth();
                        int height3 = bitmapCopy.getHeight();
                        int i23 = width / 2;
                        int i24 = height2 / 2;
                        Canvas canvas2 = new Canvas(bitmap3);
                        Paint paint2 = new Paint();
                        if (width < ((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32708a + width2 + ((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32710c || height2 < ((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32709b + height3 + ((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32711d || !bitmap3.isMutable() || !bitmap3.hasAlpha()) {
                            int iMax = Math.max(bitmap3.getWidth(), ((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32708a + width2 + ((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32710c);
                            int iMax2 = Math.max(bitmap3.getHeight(), ((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32709b + height3 + ((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32711d);
                            Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
                            i7 = iMax / 2;
                            i24 = iMax2 / 2;
                            Canvas canvas3 = new Canvas(bitmapCreateBitmap4);
                            int i25 = width / 2;
                            int i26 = height2 / 2;
                            canvas3.drawBitmap(bitmap3, new Rect(0, 0, bitmap3.getWidth(), bitmap3.getHeight()), new Rect(i7 - i25, i24 - i26, i25 + i7, i26 + i24), paint2);
                            canvas2 = canvas3;
                            bitmap3 = bitmapCreateBitmap4;
                        } else {
                            i7 = i23;
                        }
                        Rect rect4 = new Rect(0, 0, bitmapCopy.getWidth(), bitmapCopy.getHeight());
                        int i27 = width2 / 2;
                        int i28 = (((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32708a - ((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32710c) / 2;
                        int i29 = height3 / 2;
                        int i30 = (((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32709b - ((com.google.android.libraries.navigation.internal.ps.j) aaVarE2).f32711d) / 2;
                        canvas2.drawBitmap(bitmapCopy, rect4, new Rect((i7 - i27) + i28, (i24 - i29) + i30, i7 + i27 + i28, i24 + i29 + i30), paint2);
                    } else {
                        z6 = z6;
                        rect3 = rect3;
                        if (bitmap3.getWidth() < bitmapCopy.getWidth() || bitmap3.getHeight() < bitmapCopy.getHeight() || !bitmap3.isMutable() || !bitmap3.hasAlpha()) {
                            Bitmap bitmapCreateBitmap5 = Bitmap.createBitmap(Math.max(bitmap3.getWidth(), bitmapCopy.getWidth()), Math.max(bitmap3.getHeight(), bitmapCopy.getHeight()), Bitmap.Config.ARGB_8888);
                            int width3 = bitmapCreateBitmap5.getWidth() / 2;
                            int height4 = bitmapCreateBitmap5.getHeight() / 2;
                            Canvas canvas4 = new Canvas(bitmapCreateBitmap5);
                            Paint paint3 = new Paint();
                            canvas4.drawBitmap(bitmap3, new Rect(0, 0, bitmap3.getWidth(), bitmap3.getHeight()), new Rect(width3 - (bitmap3.getWidth() / 2), height4 - (bitmap3.getHeight() / 2), (bitmap3.getWidth() / 2) + width3, (bitmap3.getHeight() / 2) + height4), paint3);
                            canvas4.drawBitmap(bitmapCopy, new Rect(0, 0, bitmapCopy.getWidth(), bitmapCopy.getHeight()), new Rect(width3 - (bitmapCopy.getWidth() / 2), height4 - (bitmapCopy.getHeight() / 2), width3 + (bitmapCopy.getWidth() / 2), height4 + (bitmapCopy.getHeight() / 2)), paint3);
                            bitmap3 = bitmapCreateBitmap5;
                        } else {
                            int width4 = bitmap3.getWidth() / 2;
                            int height5 = bitmap3.getHeight() / 2;
                            int width5 = bitmapCopy.getWidth() / 2;
                            int height6 = bitmapCopy.getHeight() / 2;
                            new Canvas(bitmap3).drawBitmap(bitmapCopy, new Rect(0, 0, bitmapCopy.getWidth(), bitmapCopy.getHeight()), new Rect(width4 - width5, height5 - height6, width4 + width5, height5 + height6), new Paint());
                        }
                    }
                    bitmap = null;
                } catch (OutOfMemoryError unused2) {
                    bitmapCopy.getWidth();
                    bitmapCopy.getHeight();
                    return null;
                }
            } else {
                z6 = z6;
                rect3 = rect3;
                bitmap = bitmap2;
            }
            i12++;
            bitmap2 = bitmap;
            rect3 = rect3;
            z6 = z6;
        }
        boolean z7 = z6;
        Rect rect5 = rect3;
        if (bitmap3 != null) {
            com.google.android.libraries.navigation.internal.qh.a aVar2 = (com.google.android.libraries.navigation.internal.qh.a) gVar;
            String str = aVar2.f33709b;
            if (str.isEmpty()) {
                rect2 = rect5;
            } else {
                Rect rectA2 = c.a(str, aVar2.f33710c * 4.0f, com.google.android.libraries.navigation.internal.ph.b.e(aVar2.f33712e, z7));
                Rect rect6 = rect5.isEmpty() ? new Rect(0, 0, bitmap3.getWidth(), bitmap3.getHeight()) : rect5;
                b bVar = new b(bitmap3);
                bVar.f33621a.setTextSize(aVar2.f33710c * 4.0f);
                bVar.f33621a.setColor(aVar2.f33711d);
                bVar.f33621a.setTypeface(com.google.android.libraries.navigation.internal.ph.b.e(aVar2.f33712e, z7));
                int i31 = rect6.left - rectA2.left;
                int iWidth = rect6.width() - rectA2.width();
                int i32 = rect6.top - rectA2.bottom;
                int iHeight = rect6.height() + rectA2.height();
                String str2 = aVar2.f33709b;
                if (!aq.c(str2)) {
                    bVar.f33622b.drawText(str2, i31 + (iWidth / 2), i32 + (iHeight / 2), bVar.f33621a);
                }
                rect2 = rect6;
            }
        } else {
            rect2 = rect5;
        }
        if (bitmap3 != null && !rect2.isEmpty() && rect != null) {
            rect.set(new Rect(rect2.left, rect2.top, bitmap3.getWidth() - rect2.right, bitmap3.getHeight() - rect2.bottom));
        }
        return bitmap3;
    }
}
