package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: classes4.dex */
public class av extends aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ap f29066a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av(Object[] objArr, ap apVar) {
        super(objArr);
        this.f29066a = apVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.aw
    public final void a(Context context, GradientDrawable gradientDrawable) {
        gradientDrawable.setCornerRadius(this.f29066a.a(context));
    }
}
