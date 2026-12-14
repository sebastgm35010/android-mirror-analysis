package com.google.android.libraries.navigation.internal.nw;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29663b;

    public a(int i7, int i8) {
        this.f29662a = i8;
        this.f29663b = e.a(i7, 1.0f);
    }

    @Override // com.google.android.libraries.navigation.internal.nw.d
    public final int a(int i7) {
        return this.f29662a;
    }

    @Override // com.google.android.libraries.navigation.internal.nw.d
    public final void b(ByteBuffer byteBuffer, int i7) {
        for (int i8 = 0; i8 < this.f29662a * i7; i8++) {
            byteBuffer.putInt(this.f29663b);
        }
    }
}
