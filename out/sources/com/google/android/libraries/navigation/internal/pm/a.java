package com.google.android.libraries.navigation.internal.pm;

import android.content.Context;
import android.widget.Scroller;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f32099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f32100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Scroller f32101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f32102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f32103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f32104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f32105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32107i;

    public a(Context context) {
        this.f32101c = new Scroller(context);
        float f7 = context.getResources().getDisplayMetrics().density;
        this.f32099a = context.getResources().getDisplayMetrics().heightPixels * 0.125f;
        this.f32100b = f7 + f7;
    }

    public final int a(int i7, int i8) {
        this.f32101c.abortAnimation();
        this.f32101c.fling(0, 0, i7, 0, -i8, i8, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f32101c.getFinalX();
    }
}
