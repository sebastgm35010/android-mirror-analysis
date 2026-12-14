package com.google.android.libraries.geo.mapcore.api.model;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends k {
    @Override // com.google.android.libraries.geo.mapcore.api.model.k
    public final int a() {
        return 16;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final void i(com.google.android.libraries.navigation.internal.adh.x xVar, int i7, float[] fArr) {
        throw new UnsupportedOperationException("Floats do not have enough precision to represent LatLng data.");
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final void k(com.google.android.libraries.navigation.internal.adh.x xVar, int i7, int[] iArr) {
        ByteBuffer byteBufferN = xVar.n();
        byteBufferN.order(ByteOrder.LITTLE_ENDIAN);
        z zVar = new z();
        int i8 = i7 + i7;
        int iMin = Math.min(xVar.d() / 16, (iArr.length >> 1) - i7);
        for (int i9 = 0; i9 < iMin; i9++) {
            zVar.L(byteBufferN.getDouble(), byteBufferN.getDouble());
            int i10 = i8 + 1;
            iArr[i8] = zVar.f3783a;
            i8 += 2;
            iArr[i10] = z.n(zVar.f3784b);
        }
    }
}
