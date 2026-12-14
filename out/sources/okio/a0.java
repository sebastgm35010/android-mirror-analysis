package okio;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 extends i {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final transient byte[][] f59203j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final transient int[] f59204k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(byte[][] segments, int[] directory) {
        super(i.f59221h0.s());
        Intrinsics.j(segments, "segments");
        Intrinsics.j(directory, "directory");
        this.f59203j0 = segments;
        this.f59204k0 = directory;
    }

    private final i Y() {
        return new i(T());
    }

    private final Object writeReplace() {
        i iVarY = Y();
        if (iVarY != null) {
            return iVarY;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
    }

    @Override // okio.i
    public String B() {
        return Y().B();
    }

    @Override // okio.i
    public byte[] C() {
        return T();
    }

    @Override // okio.i
    public byte D(int i7) {
        c.b(W()[X().length - 1], i7, 1L);
        int iB = a6.c.b(this, i7);
        return X()[iB][(i7 - (iB == 0 ? 0 : W()[iB - 1])) + W()[X().length + iB]];
    }

    @Override // okio.i
    public boolean J(int i7, i other, int i8, int i9) {
        Intrinsics.j(other, "other");
        if (i7 < 0 || i7 > Q() - i9) {
            return false;
        }
        int i10 = i9 + i7;
        int iB = a6.c.b(this, i7);
        while (i7 < i10) {
            int i11 = iB == 0 ? 0 : W()[iB - 1];
            int i12 = W()[iB] - i11;
            int i13 = W()[X().length + iB];
            int iMin = Math.min(i10, i12 + i11) - i7;
            if (!other.K(i8, X()[iB], i13 + (i7 - i11), iMin)) {
                return false;
            }
            i8 += iMin;
            i7 += iMin;
            iB++;
        }
        return true;
    }

    @Override // okio.i
    public boolean K(int i7, byte[] other, int i8, int i9) {
        Intrinsics.j(other, "other");
        if (i7 < 0 || i7 > Q() - i9 || i8 < 0 || i8 > other.length - i9) {
            return false;
        }
        int i10 = i9 + i7;
        int iB = a6.c.b(this, i7);
        while (i7 < i10) {
            int i11 = iB == 0 ? 0 : W()[iB - 1];
            int i12 = W()[iB] - i11;
            int i13 = W()[X().length + iB];
            int iMin = Math.min(i10, i12 + i11) - i7;
            if (!c.a(X()[iB], i13 + (i7 - i11), other, i8, iMin)) {
                return false;
            }
            i8 += iMin;
            i7 += iMin;
            iB++;
        }
        return true;
    }

    @Override // okio.i
    public i S() {
        return Y().S();
    }

    @Override // okio.i
    public byte[] T() {
        byte[] bArr = new byte[Q()];
        int length = X().length;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < length) {
            int i10 = W()[length + i7];
            int i11 = W()[i7];
            int i12 = i11 - i8;
            ArraysKt___ArraysJvmKt.g(X()[i7], bArr, i9, i10, i10 + i12);
            i9 += i12;
            i7++;
            i8 = i11;
        }
        return bArr;
    }

    @Override // okio.i
    public void V(f buffer, int i7, int i8) {
        Intrinsics.j(buffer, "buffer");
        int i9 = i8 + i7;
        int iB = a6.c.b(this, i7);
        while (i7 < i9) {
            int i10 = iB == 0 ? 0 : W()[iB - 1];
            int i11 = W()[iB] - i10;
            int i12 = W()[X().length + iB];
            int iMin = Math.min(i9, i11 + i10) - i7;
            int i13 = i12 + (i7 - i10);
            y yVar = new y(X()[iB], i13, i13 + iMin, true, false);
            y yVar2 = buffer.f59210b;
            if (yVar2 == null) {
                yVar.f59267g = yVar;
                yVar.f59266f = yVar;
                buffer.f59210b = yVar;
            } else {
                Intrinsics.g(yVar2);
                y yVar3 = yVar2.f59267g;
                Intrinsics.g(yVar3);
                yVar3.c(yVar);
            }
            i7 += iMin;
            iB++;
        }
        buffer.f0(buffer.g0() + ((long) Q()));
    }

    public final int[] W() {
        return this.f59204k0;
    }

    public final byte[][] X() {
        return this.f59203j0;
    }

    @Override // okio.i
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (iVar.Q() == Q() && J(0, iVar, 0, Q())) {
                return true;
            }
        }
        return false;
    }

    @Override // okio.i
    public String f() {
        return Y().f();
    }

    @Override // okio.i
    public int hashCode() {
        int iT = t();
        if (iT != 0) {
            return iT;
        }
        int length = X().length;
        int i7 = 0;
        int i8 = 1;
        int i9 = 0;
        while (i7 < length) {
            int i10 = W()[length + i7];
            int i11 = W()[i7];
            byte[] bArr = X()[i7];
            int i12 = (i11 - i9) + i10;
            while (i10 < i12) {
                i8 = (i8 * 31) + bArr[i10];
                i10++;
            }
            i7++;
            i9 = i11;
        }
        L(i8);
        return i8;
    }

    @Override // okio.i
    public i j(String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.j(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = X().length;
        int i7 = 0;
        int i8 = 0;
        while (i7 < length) {
            int i9 = W()[length + i7];
            int i10 = W()[i7];
            messageDigest.update(X()[i7], i9, i10 - i8);
            i7++;
            i8 = i10;
        }
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.i(bArrDigest, "digest.digest()");
        return new i(bArrDigest);
    }

    @Override // okio.i
    public String toString() {
        return Y().toString();
    }

    @Override // okio.i
    public int u() {
        return W()[X().length - 1];
    }
}
