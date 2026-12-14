package com.google.android.libraries.geo.mapcore.api.model;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class at extends k {
    @Override // com.google.android.libraries.geo.mapcore.api.model.k
    public final int a() {
        return 8;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final void i(com.google.android.libraries.navigation.internal.adh.x xVar, int i7, float[] fArr) {
        ByteBuffer byteBufferN = xVar.n();
        byteBufferN.order(ByteOrder.LITTLE_ENDIAN);
        int i8 = i7 + i7;
        int iMin = Math.min(xVar.d() / 8, (fArr.length >> 1) - i7);
        for (int i9 = 0; i9 < iMin; i9++) {
            int i10 = i8 + 1;
            fArr[i8] = byteBufferN.getFloat();
            i8 += 2;
            fArr[i10] = byteBufferN.getFloat();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final void k(com.google.android.libraries.navigation.internal.adh.x xVar, int i7, int[] iArr) {
        throw new UnsupportedOperationException("Float-precision would be lost.");
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final int[] n(com.google.android.libraries.navigation.internal.adh.x xVar, int i7) {
        return new int[0];
    }
}
