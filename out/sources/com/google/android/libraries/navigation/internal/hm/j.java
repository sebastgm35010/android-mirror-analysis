package com.google.android.libraries.navigation.internal.hm;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;
import android.graphics.RectF;
import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
final class j implements br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Picture f25984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.p.d f25985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f25986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f25987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Bitmap.Config f25988e;

    public j(Picture picture, com.google.android.libraries.navigation.internal.p.d dVar, int i7, int i8, Bitmap.Config config) {
        this.f25984a = picture;
        this.f25985b = dVar;
        this.f25986c = i7;
        this.f25987d = i8;
        this.f25988e = config;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Bitmap a() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f25986c, this.f25987d, this.f25988e);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        com.google.android.libraries.navigation.internal.p.b bVar = (com.google.android.libraries.navigation.internal.p.b) this.f25985b;
        float f7 = bVar.f30951d;
        float f8 = bVar.f30950c;
        canvas.drawPicture(this.f25984a, new RectF(bVar.f30948a, bVar.f30949b, f8, f7));
        return bitmapCreateBitmap;
    }
}
