package com.google.android.libraries.navigation.internal.hm;

import android.graphics.Bitmap;
import androidx.core.graphics.BitmapCompat;

/* JADX INFO: loaded from: classes4.dex */
final class q extends com.google.android.libraries.navigation.internal.gb.k {
    public q(com.google.android.libraries.navigation.internal.gb.h hVar, com.google.android.libraries.navigation.internal.gb.f fVar) {
        super(1024000, hVar, fVar);
    }

    @Override // com.google.android.libraries.navigation.internal.gb.k
    public final /* synthetic */ int d(Object obj) {
        return BitmapCompat.getAllocationByteCount((Bitmap) obj);
    }
}
