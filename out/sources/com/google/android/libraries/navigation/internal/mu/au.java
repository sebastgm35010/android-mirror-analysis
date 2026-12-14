package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: classes4.dex */
public class au extends aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ x f29065a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au(Object[] objArr, x xVar) {
        super(objArr);
        this.f29065a = xVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.aw
    public final void a(Context context, GradientDrawable gradientDrawable) {
        gradientDrawable.setColor(this.f29065a.c(context));
    }
}
