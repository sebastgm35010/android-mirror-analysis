package com.google.android.libraries.navigation.internal.ow;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
final class s implements com.google.android.libraries.navigation.internal.ya.br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ya.br f30911a;

    public s(com.google.android.libraries.navigation.internal.ya.br brVar) {
        this.f30911a = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final /* bridge */ /* synthetic */ Object a() {
        return new com.google.android.libraries.geo.mapcore.renderer.ev("area_fill", new com.google.android.libraries.geo.mapcore.renderer.cp((Bitmap) this.f30911a.a(), false), 3, 1);
    }
}
