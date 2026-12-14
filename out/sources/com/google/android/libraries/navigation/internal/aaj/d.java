package com.google.android.libraries.navigation.internal.aaj;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
final class d implements com.google.android.libraries.navigation.internal.b.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f7122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ i f7123b;

    public d(i iVar, int i7) {
        this.f7122a = i7;
        this.f7123b = iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.b.y
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        if (this.f7122a <= 1 || obj == null) {
            this.f7123b.f7138k = (Bitmap) obj;
        } else {
            i iVar = this.f7123b;
            aa aaVar = iVar.f7137j;
            iVar.f7138k = Bitmap.createScaledBitmap((Bitmap) obj, aaVar.f7112f, aaVar.f7113g, false);
        }
        this.f7123b.c();
    }
}
