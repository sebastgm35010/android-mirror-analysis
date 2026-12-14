package com.google.android.libraries.navigation.internal.hm;

import android.app.Application;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f26005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f26006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f26007c;

    public o(Application application, z zVar, n nVar) {
        this.f26005a = application.getResources();
        this.f26006b = zVar;
        this.f26007c = nVar;
    }

    @Deprecated
    public static o c() {
        return ((p) com.google.android.libraries.navigation.internal.iw.b.a(p.class)).bQ();
    }

    public final Drawable a(Resources resources, int i7, x xVar) {
        return b(resources, this.f26006b.a(resources, i7), xVar);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0080  */
    public final Drawable b(Resources resources, Picture picture, x xVar) {
        int iIntValue;
        int iIntValue2;
        int i7;
        int iRound;
        com.google.android.libraries.navigation.internal.p.d dVarA;
        Bitmap.Config config = xVar.d() ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888;
        xVar.e();
        Integer numC = xVar.c();
        Integer numB = xVar.b();
        if (numC == null) {
            if (numB == null) {
                float f7 = resources.getDisplayMetrics().density;
                int iRound2 = Math.round(picture.getWidth() * f7);
                iRound = Math.round(picture.getHeight() * f7);
                i7 = iRound2;
            } else {
                iIntValue = Math.round((numB.intValue() * picture.getWidth()) / picture.getHeight());
                iIntValue2 = numB.intValue();
            }
            dVarA = xVar.a();
            if (dVarA == null) {
                dVarA = com.google.android.libraries.navigation.internal.p.d.e(0.0f, 0.0f, i7, iRound);
            }
            u uVar = (u) this.f26007c.f26004a.a();
            uVar.getClass();
            picture.getClass();
            config.getClass();
            l lVar = new l(uVar, picture, dVarA, i7, iRound, config, -3);
            Paint paint = new Paint();
            paint.setDither(true);
            paint.setFilterBitmap(true);
            return new m(new k(lVar, paint));
        }
        if (numB == null) {
            iIntValue = numC.intValue();
            iIntValue2 = Math.round((numC.intValue() * picture.getHeight()) / picture.getWidth());
        } else {
            iIntValue = numC.intValue();
            iIntValue2 = numB.intValue();
        }
        i7 = iIntValue;
        iRound = iIntValue2;
        dVarA = xVar.a();
        if (dVarA == null) {
            dVarA = com.google.android.libraries.navigation.internal.p.d.e(0.0f, 0.0f, i7, iRound);
        }
        u uVar2 = (u) this.f26007c.f26004a.a();
        uVar2.getClass();
        picture.getClass();
        config.getClass();
        l lVar2 = new l(uVar2, picture, dVarA, i7, iRound, config, -3);
        Paint paint2 = new Paint();
        paint2.setDither(true);
        paint2.setFilterBitmap(true);
        return new m(new k(lVar2, paint2));
    }
}
