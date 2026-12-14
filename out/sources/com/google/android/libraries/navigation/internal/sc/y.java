package com.google.android.libraries.navigation.internal.sc;

import android.content.Context;
import com.google.android.libraries.navigation.internal.acn.bc;
import com.google.android.libraries.navigation.internal.aef.id;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final id f35318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f35320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gh.j f35322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f35323f;

    public y(com.google.android.libraries.navigation.internal.bl.j jVar, Context context, com.google.android.libraries.navigation.internal.gh.j jVar2) {
        this.f35318a = jVar.d();
        this.f35319b = jVar.a();
        this.f35320c = context;
        this.f35321d = jVar.e();
        int iC = com.google.android.libraries.navigation.internal.bl.m.c(jVar.d());
        this.f35323f = iC == 0 ? bc.f13229a : iC;
        this.f35322e = jVar2;
    }
}
