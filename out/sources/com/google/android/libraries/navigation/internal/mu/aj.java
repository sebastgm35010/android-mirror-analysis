package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;

/* JADX INFO: loaded from: classes4.dex */
class aj extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bb f29051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ x f29052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Paint.Style f29053c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj(Object[] objArr, bb bbVar, x xVar, Paint.Style style) {
        super(objArr);
        this.f29051a = bbVar;
        this.f29052b = xVar;
        this.f29053c = style;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ah
    public final Drawable a(Context context) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable.getPaint();
        paint.setColor(this.f29052b.b(context));
        paint.setStyle(this.f29053c);
        return shapeDrawable;
    }
}
