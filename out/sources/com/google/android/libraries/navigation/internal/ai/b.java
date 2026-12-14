package com.google.android.libraries.navigation.internal.ai;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.google.android.libraries.navigation.internal.mu.ae;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.mu.ap;
import com.google.android.libraries.navigation.internal.mu.x;

/* JADX INFO: loaded from: classes4.dex */
public class b extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ x f20242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ap f20243b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Object[] objArr, x xVar, ap apVar) {
        super(objArr);
        this.f20242a = xVar;
        this.f20243b = apVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ah
    public final Drawable a(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.f20243b.e(context));
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(((ae) this.f20242a).f29046a);
        return gradientDrawable;
    }
}
