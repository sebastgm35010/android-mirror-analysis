package com.google.android.libraries.geo.navcore.ui.header.views;

import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f5480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ColorFilter f5485f;

    public g(Drawable drawable, int i7, int i8, int i9, boolean z6, int i10) {
        this.f5480a = drawable;
        this.f5481b = i7;
        this.f5482c = i8;
        this.f5483d = i9;
        this.f5484e = z6;
        this.f5485f = new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN);
        drawable.mutate();
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }
}
