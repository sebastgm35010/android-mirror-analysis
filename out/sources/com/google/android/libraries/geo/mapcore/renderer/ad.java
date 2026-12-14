package com.google.android.libraries.geo.mapcore.renderer;

import java.nio.ByteBuffer;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f4510c;

    public ad(byte[] bArr) {
        if (!a(bArr)) {
            throw new IllegalArgumentException("Unrecognized compressed texture format");
        }
        this.f4510c = bArr;
        ShortBuffer shortBufferAsShortBuffer = ByteBuffer.wrap(bArr).asShortBuffer();
        this.f4508a = shortBufferAsShortBuffer.get(4);
        this.f4509b = shortBufferAsShortBuffer.get(5);
    }

    public static boolean a(byte[] bArr) {
        return bArr[0] == 80 && bArr[1] == 75 && bArr[2] == 77 && bArr[3] == 32;
    }
}
