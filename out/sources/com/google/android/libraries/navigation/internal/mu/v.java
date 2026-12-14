package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public class v extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ah f29097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f29098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PorterDuff.Mode f29099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorFilter f29100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f29101e;

    public v(ah ahVar, x xVar, PorterDuff.Mode mode) {
        super(new Object[]{ahVar, xVar, mode});
        this.f29097a = ahVar;
        this.f29098b = xVar;
        this.f29099c = mode;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ah
    public final Drawable a(Context context) {
        Drawable drawableA = this.f29097a.a(context);
        drawableA.mutate();
        int iB = this.f29098b.b(context);
        if (this.f29100d == null || iB != this.f29101e) {
            this.f29100d = new PorterDuffColorFilter(iB, this.f29099c);
            this.f29101e = iB;
        }
        drawableA.setColorFilter(this.f29100d);
        return drawableA;
    }
}
