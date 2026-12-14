package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ScaleDrawable;

/* JADX INFO: loaded from: classes4.dex */
public final class ai {
    public static ah a(x xVar) {
        bc bcVar = new bc(new Object[0]);
        Paint.Style style = Paint.Style.FILL;
        return new aj(new Object[]{bcVar, xVar, style, null, null}, bcVar, xVar, style);
    }

    public static ah b(final ah ahVar, final ap apVar) {
        return new ah(new Object[]{ahVar, apVar}) { // from class: com.google.android.libraries.navigation.internal.mu.ai.1
            @Override // com.google.android.libraries.navigation.internal.mu.ah
            public final Drawable a(Context context) {
                ap apVar2 = apVar;
                Drawable drawableA = ahVar.a(context);
                int iE = apVar2.e(context);
                int intrinsicHeight = drawableA.getIntrinsicHeight();
                int intrinsicWidth = drawableA.getIntrinsicWidth();
                if (intrinsicHeight > 0 && intrinsicWidth > 0) {
                    intrinsicWidth = Math.round((intrinsicWidth * iE) / intrinsicHeight);
                }
                return new com.google.android.libraries.navigation.internal.mm.h(drawableA, intrinsicWidth, iE);
            }
        };
    }

    public static ah c() {
        return new ah(new Object[0]) { // from class: com.google.android.libraries.navigation.internal.mu.ai.2
            @Override // com.google.android.libraries.navigation.internal.mu.ah
            public final Drawable a(Context context) {
                return new com.google.android.libraries.navigation.internal.mm.f();
            }
        };
    }

    public static ah d(final ah ahVar, float f7) {
        final int iRound = Math.round(10000.0f * f7);
        return new ah(new Object[]{ahVar, Float.valueOf(f7)}) { // from class: com.google.android.libraries.navigation.internal.mu.ai.3
            @Override // com.google.android.libraries.navigation.internal.mu.ah
            public final Drawable a(Context context) {
                ScaleDrawable scaleDrawable = new ScaleDrawable(ahVar.a(context), 17, 1.0f, 1.0f);
                scaleDrawable.setLevel(iRound);
                return new an(scaleDrawable);
            }
        };
    }
}
