package com.google.android.libraries.navigation.internal.tt;

import android.content.res.Resources;
import android.graphics.Picture;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.navigation.internal.hm.w;
import com.google.android.libraries.navigation.internal.hm.x;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Resources f36857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Picture f36858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f36859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f36860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.p.d f36861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ int f36862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ d f36863g;

    public a(d dVar, Resources resources, Picture picture, int i7, int i8, com.google.android.libraries.navigation.internal.p.d dVar2, int i9) {
        this.f36857a = resources;
        this.f36858b = picture;
        this.f36859c = i7;
        this.f36860d = i8;
        this.f36861e = dVar2;
        this.f36862f = i9;
        this.f36863g = dVar;
    }

    public final int a() {
        return this.f36862f;
    }

    public final Drawable b() {
        w wVarF = x.f();
        wVarF.b(true);
        com.google.android.libraries.navigation.internal.hm.d dVar = (com.google.android.libraries.navigation.internal.hm.d) wVarF;
        dVar.f25972a = Integer.valueOf(this.f36859c);
        dVar.f25973b = Integer.valueOf(this.f36860d);
        dVar.f25974c = this.f36861e;
        return this.f36863g.f36885b.b(this.f36857a, this.f36858b, wVarF.c());
    }
}
