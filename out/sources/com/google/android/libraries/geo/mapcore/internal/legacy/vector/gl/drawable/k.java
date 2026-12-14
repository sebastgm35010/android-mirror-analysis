package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.google.android.libraries.geo.mapcore.renderer.cp;
import com.google.android.libraries.geo.mapcore.renderer.ev;
import com.google.android.libraries.navigation.internal.afc.br;
import com.google.android.libraries.navigation.internal.afc.bs;
import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.ps.bm;

/* JADX INFO: loaded from: classes4.dex */
abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ev f4173a;

    public k(ev evVar) {
        this.f4173a = evVar;
    }

    static ev f(bs bsVar, float f7, int i7, boolean z6) {
        float f8;
        float f9;
        int i8;
        float fCeil = (float) Math.ceil(n.f4176a * f7);
        int iF = com.google.android.libraries.navigation.internal.hp.l.f(i7, 1);
        if (z6) {
            iF += iF;
        }
        float f10 = fCeil * 1.3333334f;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        int iF2 = com.google.android.libraries.navigation.internal.hp.l.f((int) f10, 8);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iF2, iF, config);
        int i9 = 0;
        bitmapCreateBitmap.eraseColor(0);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setStrokeWidth(true != z6 ? 1.0f : 2.0f);
        paint.setAntiAlias(true);
        float width = bitmapCreateBitmap.getWidth();
        gi giVarListIterator = bsVar.entrySet().listIterator();
        while (giVarListIterator.hasNext()) {
            br brVar = (br) giVarListIterator.next();
            int iA = brVar.a();
            bm[] bmVarArrE = ((m) brVar.getKey()).e();
            int iC = ((m) brVar.getKey()).c();
            float f11 = iA;
            float height = canvas.getHeight();
            float f12 = iC;
            int length = bmVarArrE.length;
            while (i9 < length) {
                float f13 = iF2 / f10;
                bm bmVar = bmVarArrE[i9];
                float f14 = f10;
                float f15 = bmVar.f32547h;
                int i10 = iF2;
                float f16 = bmVar.f32543d;
                int i11 = length;
                int i12 = bmVar.f32541b;
                int[] iArr = bmVar.f32544e;
                paint.setColor(i12);
                float f17 = (width * 0.5f) - (f15 * f13);
                float f18 = f16 * f13 * 0.5f;
                if (iArr.length == 0) {
                    float f19 = f17 + f18;
                    float f20 = f17 - f18;
                    if (iC == 1) {
                        float f21 = f11 + f11 + 1.0f;
                        f8 = f12;
                        f9 = height;
                        i8 = iC;
                        canvas.drawLine(f20, f21, f19, f21, paint);
                    } else {
                        f8 = f12;
                        f9 = height;
                        canvas.drawRect(f20, 0.0f, f19, canvas.getHeight(), paint);
                        i8 = iC;
                    }
                } else {
                    f8 = f12;
                    f9 = height;
                    i8 = iC;
                    boolean z7 = true;
                    int i13 = 0;
                    while (i13 < i8) {
                        int i14 = 0;
                        while (true) {
                            int length2 = iArr.length;
                            if (i14 <= (length2 & 1)) {
                                boolean z8 = z7;
                                int i15 = i13;
                                int i16 = 0;
                                while (i16 < length2) {
                                    int i17 = iArr[i16];
                                    float f22 = ((i17 / 16.0f) * (f9 / f8) * 16.0f) + f11;
                                    if (z8) {
                                        canvas.drawRect(f17 - f18, f11, f17 + f18, f22, paint);
                                    }
                                    z8 = !z8;
                                    i15 += i17;
                                    i16++;
                                    f11 = f22;
                                    length2 = length2;
                                    i14 = i14;
                                }
                                i14++;
                                z7 = z8;
                                i13 = i15;
                            }
                        }
                    }
                }
                i9++;
                iC = i8;
                length = i11;
                f10 = f14;
                iF2 = i10;
                f12 = f8;
                height = f9;
                f11 = f11;
                bmVarArrE = bmVarArrE;
            }
            i9 = 0;
        }
        return new ev(true != z6 ? "dashed_line_group" : "solid_line_group", new cp(bitmapCreateBitmap, true), 3, 4);
    }

    public abstract float a(int i7);

    public abstract float b(int i7);

    public abstract float c();

    public abstract float d(m mVar);
}
