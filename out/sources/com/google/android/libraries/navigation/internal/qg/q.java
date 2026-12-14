package com.google.android.libraries.navigation.internal.qg;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
final class q extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ er f33641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f33642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ float f33643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f33644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f33645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ int f33646f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ int f33647g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ w f33648h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(w wVar, com.google.android.libraries.navigation.internal.qi.k kVar, int i7, int i8, com.google.android.libraries.navigation.internal.mb.b bVar, Boolean bool, er erVar, String str, float f7, int i9, int i10, int i11, int i12) {
        super(kVar, i7, i8, bVar, bool);
        this.f33641a = erVar;
        this.f33642b = str;
        this.f33643c = f7;
        this.f33644d = i9;
        this.f33645e = i10;
        this.f33648h = wVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qg.t
    public final Bitmap b(Bitmap[] bitmapArr, Rect rect) {
        return ((com.google.android.libraries.navigation.internal.qh.f) this.f33648h.f33678l.a()).a(new com.google.android.libraries.navigation.internal.qh.a(this.f33641a, aq.b(this.f33642b), this.f33643c, this.f33644d, this.f33645e, true, 0, 0), bitmapArr, rect);
    }
}
