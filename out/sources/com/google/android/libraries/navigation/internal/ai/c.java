package com.google.android.libraries.navigation.internal.ai;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.mu.ai;
import com.google.android.libraries.navigation.internal.mu.al;
import com.google.android.libraries.navigation.internal.mu.ap;
import com.google.android.libraries.navigation.internal.mu.x;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static ah a(ah ahVar, float f7, x xVar) {
        ah[] ahVarArr = {ai.a(xVar), ai.d(ahVar, f7)};
        return new al(ahVarArr, ahVarArr);
    }

    public static ah b(final x xVar, final x xVar2, final ap apVar, final ap apVar2) {
        return new ah(new Object[]{xVar, xVar2, apVar, apVar2}) { // from class: com.google.android.libraries.navigation.internal.ai.c.1
            @Override // com.google.android.libraries.navigation.internal.mu.ah
            public final Drawable a(Context context) {
                int iB = xVar.b(context);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(apVar2.e(context));
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(iB);
                gradientDrawable.setStroke(apVar.e(context), xVar2.b(context));
                return gradientDrawable;
            }
        };
    }

    public static ah c(@DrawableRes @RawRes int i7) {
        com.google.android.libraries.navigation.internal.hm.x xVar = com.google.android.libraries.navigation.internal.hm.x.f26013c;
        return new a(new Object[]{Integer.valueOf(i7), xVar}, i7, xVar);
    }

    public static ah d(final x xVar, final x xVar2, final ap apVar, ap apVar2) {
        final ap[] apVarArr = {apVar2, apVar2, com.google.android.libraries.navigation.internal.mu.a.g(0), com.google.android.libraries.navigation.internal.mu.a.g(0)};
        return new ah(new Object[]{xVar, xVar2, apVar, apVarArr}) { // from class: com.google.android.libraries.navigation.internal.ai.c.2
            @Override // com.google.android.libraries.navigation.internal.mu.ah
            public final Drawable a(Context context) {
                int iB = xVar.b(context);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadii(new float[]{apVarArr[0].e(context), apVarArr[0].e(context), apVarArr[1].e(context), apVarArr[1].e(context), apVarArr[2].e(context), apVarArr[2].e(context), apVarArr[3].e(context), apVarArr[3].e(context)});
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(iB);
                gradientDrawable.setStroke(apVar.e(context), xVar2.b(context));
                return gradientDrawable;
            }
        };
    }
}
