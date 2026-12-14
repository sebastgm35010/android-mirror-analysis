package com.google.android.libraries.navigation.internal.mu;

import android.R;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.PaintDrawable;

/* JADX INFO: loaded from: classes4.dex */
public class ba extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f29068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f29069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ap f29070c;

    public ba(x xVar, x xVar2, ap apVar) {
        super(new Object[]{xVar, xVar2, apVar});
        this.f29068a = xVar;
        this.f29069b = xVar2;
        this.f29070c = apVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ah
    public final Drawable a(Context context) {
        Drawable drawableA;
        Drawable drawableA2;
        if (this.f29070c == null) {
            drawableA2 = this.f29068a.a(context);
            drawableA = this.f29069b.a(context);
        } else {
            int iB = this.f29068a.b(context);
            int iB2 = this.f29069b.b(context);
            PaintDrawable paintDrawable = new PaintDrawable(iB);
            PaintDrawable paintDrawable2 = new PaintDrawable(iB2);
            paintDrawable.setCornerRadius(this.f29070c.a(context));
            paintDrawable2.setCornerRadius(this.f29070c.a(context));
            drawableA = paintDrawable2;
            drawableA2 = paintDrawable;
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawableA2, new ClipDrawable(drawableA, 3, 1)});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.progress);
        return layerDrawable;
    }
}
