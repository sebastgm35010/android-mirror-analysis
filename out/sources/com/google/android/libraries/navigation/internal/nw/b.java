package com.google.android.libraries.navigation.internal.nw;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements d {
    @Override // com.google.android.libraries.navigation.internal.nw.d
    public final int a(int i7) {
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.nw.d
    public final void b(ByteBuffer byteBuffer, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            float f7 = i7;
            float f8 = i8;
            for (int i9 = 0; i9 < i7; i9++) {
                float f9 = f7 / 2.0f;
                float f10 = (f8 + 0.5f) - f9;
                float f11 = (i9 + 0.5f) - f9;
                float f12 = (-0.25f) + f9;
                float f13 = f12 * f12;
                float f14 = f9 + 0.25f;
                byteBuffer.putInt(e.a(-1, Math.max(0.0f, Math.min(1.0f, (f13 - ((f10 * f10) + (f11 * f11))) * (1.0f / ((f14 * f14) - f13))))));
            }
        }
    }
}
