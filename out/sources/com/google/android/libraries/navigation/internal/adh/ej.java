package com.google.android.libraries.navigation.internal.adh;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class ej extends el {
    public ej(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.el
    public final byte a(long j7) {
        return Memory.peekByte((int) j7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.el
    public final double b(Object obj, long j7) {
        return Double.longBitsToDouble(k(obj, j7));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.el
    public final float c(Object obj, long j7) {
        return Float.intBitsToFloat(j(obj, j7));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.el
    public final void d(long j7, byte[] bArr, long j8, long j9) {
        Memory.peekByteArray((int) j7, bArr, (int) j8, (int) j9);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.el
    public final void e(Object obj, long j7, boolean z6) {
        if (em.f15275d) {
            em.q(obj, j7, z6 ? (byte) 1 : (byte) 0);
        } else {
            em.r(obj, j7, z6 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.el
    public final void f(Object obj, long j7, byte b7) {
        if (em.f15275d) {
            em.q(obj, j7, b7);
        } else {
            em.r(obj, j7, b7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.el
    public final void g(Object obj, long j7, double d7) {
        n(obj, j7, Double.doubleToLongBits(d7));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.el
    public final void h(Object obj, long j7, float f7) {
        m(obj, j7, Float.floatToIntBits(f7));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.el
    public final boolean i(Object obj, long j7) {
        return em.f15275d ? em.z(obj, j7) : em.A(obj, j7);
    }
}
