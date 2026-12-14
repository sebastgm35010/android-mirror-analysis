package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ai extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f15054a = Logger.getLogger(ai.class.getName());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f15055e = em.f15273b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    aj f15056f;

    public static int B(int i7, x xVar) {
        return U(i7) + C(xVar);
    }

    public static int C(x xVar) {
        return K(xVar.d());
    }

    public static int D(int i7, int i8) {
        return U(i7) + G(i8);
    }

    @Deprecated
    static int E(int i7, cy cyVar, dr drVar) {
        int iU = U(i7);
        return iU + iU + ((c) cyVar).j(drVar);
    }

    public static int F(int i7, int i8) {
        return U(i7) + G(i8);
    }

    public static int G(int i7) {
        return Y(i7);
    }

    public static int H(int i7, long j7) {
        return U(i7) + Y(j7);
    }

    public static int I(int i7, ci ciVar) {
        return U(i7) + J(ciVar);
    }

    public static int J(ci ciVar) {
        int iP;
        if (ciVar.f15170b != null) {
            iP = ciVar.f15170b.d();
        } else {
            iP = ciVar.f15169a != null ? ciVar.f15169a.p() : 0;
        }
        return K(iP);
    }

    static int K(int i7) {
        return W(i7) + i7;
    }

    public static int L(cy cyVar) {
        return K(cyVar.p());
    }

    static int M(cy cyVar, dr drVar) {
        return K(((c) cyVar).j(drVar));
    }

    public static int N(int i7) {
        if (i7 > 4096) {
            return 4096;
        }
        return i7;
    }

    public static int O(int i7, int i8) {
        return U(i7) + P(i8);
    }

    public static int P(int i7) {
        return W(Z(i7));
    }

    public static int Q(int i7, long j7) {
        return U(i7) + R(j7);
    }

    public static int R(long j7) {
        return Y(aa(j7));
    }

    public static int S(int i7, String str) {
        return U(i7) + T(str);
    }

    public static int T(String str) {
        int length;
        try {
            length = er.b(str);
        } catch (eq unused) {
            length = str.getBytes(ca.f15142a).length;
        }
        return K(length);
    }

    public static int U(int i7) {
        return W(eu.c(i7, 0));
    }

    public static int V(int i7, int i8) {
        return U(i7) + W(i8);
    }

    public static int W(int i7) {
        return (352 - (Integer.numberOfLeadingZeros(i7) * 9)) >>> 6;
    }

    public static int X(int i7, long j7) {
        return U(i7) + Y(j7);
    }

    public static int Y(long j7) {
        return (640 - (Long.numberOfLeadingZeros(j7) * 9)) >>> 6;
    }

    public static int Z(int i7) {
        return (i7 >> 31) ^ (i7 + i7);
    }

    public static long aa(long j7) {
        return (j7 >> 63) ^ (j7 + j7);
    }

    public static ai ab(byte[] bArr) {
        return new af(bArr, 0, bArr.length);
    }

    public static int an(int i7) {
        return U(i7) + 1;
    }

    public static int ao(int i7) {
        return U(i7) + 8;
    }

    public static int ap(int i7) {
        return U(i7) + 4;
    }

    public static int aq(int i7) {
        return U(i7) + 8;
    }

    public static int ar(int i7) {
        return U(i7) + 4;
    }

    public static int as(int i7) {
        return U(i7) + 4;
    }

    public static int at(int i7) {
        return U(i7) + 8;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.n
    public abstract void a(byte[] bArr, int i7, int i8) throws IOException;

    public abstract void aA(x xVar) throws IOException;

    public final void ac() {
        if (b() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void ad(String str, eq eqVar) throws IOException {
        f15054a.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) eqVar);
        byte[] bytes = str.getBytes(ca.f15142a);
        try {
            int length = bytes.length;
            w(length);
            a(bytes, 0, length);
        } catch (IndexOutOfBoundsException e7) {
            throw new ag(e7);
        }
    }

    public final void ae(int i7, double d7) throws IOException {
        k(i7, Double.doubleToRawLongBits(d7));
    }

    public final void af(double d7) throws IOException {
        l(Double.doubleToRawLongBits(d7));
    }

    public final void ag(int i7, float f7) throws IOException {
        i(i7, Float.floatToRawIntBits(f7));
    }

    public final void ah(float f7) throws IOException {
        j(Float.floatToRawIntBits(f7));
    }

    @Deprecated
    public final void ai(cy cyVar) throws IOException {
        cyVar.aI(this);
    }

    public final void aj(int i7, int i8) throws IOException {
        v(i7, Z(i8));
    }

    public final void ak(int i7) throws IOException {
        w(Z(i7));
    }

    public final void al(int i7, long j7) throws IOException {
        x(i7, aa(j7));
    }

    public final void am(long j7) throws IOException {
        y(aa(j7));
    }

    public abstract void aw() throws IOException;

    public abstract void ax(byte b7) throws IOException;

    public abstract void ay(int i7, boolean z6) throws IOException;

    public abstract void az(int i7, x xVar) throws IOException;

    public abstract int b();

    public abstract void i(int i7, int i8) throws IOException;

    public abstract void j(int i7) throws IOException;

    public abstract void k(int i7, long j7) throws IOException;

    public abstract void l(long j7) throws IOException;

    public abstract void m(int i7, int i8) throws IOException;

    public abstract void n(int i7) throws IOException;

    public abstract void o(int i7, cy cyVar, dr drVar) throws IOException;

    public abstract void p(cy cyVar) throws IOException;

    public abstract void q(int i7, cy cyVar) throws IOException;

    public abstract void r(int i7, x xVar) throws IOException;

    public abstract void s(int i7, String str) throws IOException;

    public abstract void t(String str) throws IOException;

    public abstract void u(int i7, int i8) throws IOException;

    public abstract void v(int i7, int i8) throws IOException;

    public abstract void w(int i7) throws IOException;

    public abstract void x(int i7, long j7) throws IOException;

    public abstract void y(long j7) throws IOException;

    public abstract void z(byte[] bArr, int i7) throws IOException;
}
