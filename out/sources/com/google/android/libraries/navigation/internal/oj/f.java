package com.google.android.libraries.navigation.internal.oj;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.geo.mapcore.api.model.r f29935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ float f29936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Rect f29937e;

    public f(com.google.android.libraries.geo.mapcore.api.model.r rVar, float f7, Rect rect) {
        this.f29935c = rVar;
        this.f29936d = f7;
        this.f29937e = rect;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.c
    public final void a(b bVar) {
        com.google.android.libraries.navigation.internal.ol.a aVar = new com.google.android.libraries.navigation.internal.ol.a();
        aVar.d(this.f29935c);
        aVar.f30041c = this.f29936d;
        aVar.f30044f = com.google.android.libraries.navigation.internal.ol.e.c(this.f29937e.exactCenterX(), this.f29937e.exactCenterY(), bVar.b(), bVar.a());
        bVar.d(aVar.a(), this.f29927a, this.f29928b);
    }
}
