package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: loaded from: classes4.dex */
public class al extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ah[] f29059a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al(Object[] objArr, ah[] ahVarArr) {
        super(objArr);
        this.f29059a = ahVarArr;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ah
    public final Drawable a(Context context) {
        Drawable[] drawableArr = new Drawable[2];
        for (int i7 = 0; i7 < 2; i7++) {
            drawableArr[i7] = this.f29059a[i7].a(context);
        }
        return new LayerDrawable(drawableArr);
    }
}
