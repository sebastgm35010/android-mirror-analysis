package com.google.android.libraries.navigation.internal.wf;

import android.content.Context;
import com.google.android.libraries.geo.navcore.ui.header.views.MultiIconView;

/* JADX INFO: loaded from: classes4.dex */
public final class gd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.yc.ez f38564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sr.m f38565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f38566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.tt.d.a f38567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.tt.d f38568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MultiIconView f38569f;

    static {
        com.google.android.libraries.navigation.internal.yc.ev evVar = new com.google.android.libraries.navigation.internal.yc.ev();
        evVar.e(com.google.android.libraries.navigation.internal.aco.el.NONE, 0);
        evVar.e(com.google.android.libraries.navigation.internal.aco.el.LEFT, 1);
        evVar.e(com.google.android.libraries.navigation.internal.aco.el.RIGHT, 2);
        f38564a = evVar.d();
    }

    public gd(com.google.android.libraries.navigation.internal.sr.m mVar, Context context, com.google.android.libraries.navigation.internal.tt.d dVar) {
        this.f38565b = mVar;
        Context applicationContext = context.getApplicationContext();
        this.f38566c = applicationContext;
        this.f38568e = dVar;
        this.f38567d = com.google.android.libraries.navigation.internal.ts.a.a(applicationContext);
    }
}
