package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: classes4.dex */
public class ax extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final aw[] f29067a;

    public ax(aw[] awVarArr) {
        super(awVarArr);
        this.f29067a = awVarArr;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ah
    public final Drawable a(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        aw[] awVarArr = this.f29067a;
        int length = awVarArr.length;
        for (int i7 = 0; i7 < 3; i7++) {
            awVarArr[i7].a(context, gradientDrawable);
        }
        return gradientDrawable;
    }
}
