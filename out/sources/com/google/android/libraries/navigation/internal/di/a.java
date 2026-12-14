package com.google.android.libraries.navigation.internal.di;

import com.google.android.libraries.navigation.internal.afb.au;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f22584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f22585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f22586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.afb.as f22587d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f22589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22590g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22591h = com.google.android.libraries.navigation.internal.zw.h.f42764a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f22588e = 0.0f;

    public a(float f7, m mVar, float f8, com.google.android.libraries.navigation.internal.afb.as asVar, float f9) {
        this.f22584a = f7;
        this.f22585b = mVar;
        this.f22586c = f8;
        this.f22589f = f9;
        if (asVar.isEmpty()) {
            this.f22587d = au.f19307a;
        } else {
            this.f22587d = asVar;
        }
        this.f22590g = false;
    }
}
