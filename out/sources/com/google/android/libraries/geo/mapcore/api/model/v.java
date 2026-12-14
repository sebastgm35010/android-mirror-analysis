package com.google.android.libraries.geo.mapcore.api.model;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends k {
    @Override // com.google.android.libraries.geo.mapcore.api.model.k
    public final int a() {
        return 8;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final void i(com.google.android.libraries.navigation.internal.adh.x xVar, int i7, float[] fArr) {
        ByteBuffer byteBufferN = xVar.n();
        byteBufferN.order(ByteOrder.LITTLE_ENDIAN);
        z zVar = new z();
        int i8 = i7 + i7;
        int iMin = Math.min(xVar.d() / 8, (fArr.length >> 1) - i7);
        for (int i9 = 0; i9 < iMin; i9++) {
            zVar.M(byteBufferN.getInt(), byteBufferN.getInt());
            int i10 = i8 + 1;
            fArr[i8] = zVar.f3783a;
            i8 += 2;
            fArr[i10] = zVar.f3784b;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.o
    public final void k(com.google.android.libraries.navigation.internal.adh.x xVar, int i7, int[] iArr) {
        ByteBuffer byteBufferN = xVar.n();
        byteBufferN.order(ByteOrder.LITTLE_ENDIAN);
        z zVar = new z();
        int i8 = i7 + i7;
        int iMin = Math.min(xVar.d() / 8, (iArr.length >> 1) - i7);
        for (int i9 = 0; i9 < iMin; i9++) {
            zVar.M(byteBufferN.getInt(), byteBufferN.getInt());
            int i10 = i8 + 1;
            iArr[i8] = zVar.f3783a;
            i8 += 2;
            iArr[i10] = zVar.f3784b;
        }
    }
}
