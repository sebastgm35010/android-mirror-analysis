package com.google.android.libraries.navigation.internal.adh;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class dq extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f15236a = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f15237h = 0;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f15239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x f15240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f15241g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f15242i;

    public dq(x xVar, x xVar2) {
        this.f15239e = xVar;
        this.f15240f = xVar2;
        int iD = xVar.d();
        this.f15242i = iD;
        this.f15238d = iD + xVar2.d();
        this.f15241g = Math.max(xVar.f(), xVar2.f()) + 1;
    }

    private static x D(x xVar, x xVar2) {
        int iD = xVar.d();
        int iD2 = xVar2.d();
        byte[] bArr = new byte[iD + iD2];
        xVar.z(bArr, 0, 0, iD);
        xVar2.z(bArr, 0, iD, iD2);
        return new v(bArr);
    }

    static int c(int i7) {
        int[] iArr = f15236a;
        int length = iArr.length;
        if (i7 >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i7];
    }

    public static x g(x xVar, x xVar2) {
        if (xVar2.d() == 0) {
            return xVar;
        }
        if (xVar.d() == 0) {
            return xVar2;
        }
        int iD = xVar.d() + xVar2.d();
        if (iD < 128) {
            return D(xVar, xVar2);
        }
        if (xVar instanceof dq) {
            dq dqVar = (dq) xVar;
            if (dqVar.f15240f.d() + xVar2.d() < 128) {
                return new dq(dqVar.f15239e, D(dqVar.f15240f, xVar2));
            }
            if (dqVar.f15239e.f() > dqVar.f15240f.f() && dqVar.f15241g > xVar2.f()) {
                return new dq(dqVar.f15239e, new dq(dqVar.f15240f, xVar2));
            }
        }
        if (iD >= c(Math.max(xVar.f(), xVar2.f()) + 1)) {
            return new dq(xVar, xVar2);
        }
        dn dnVar = new dn();
        dnVar.a(xVar);
        dnVar.a(xVar2);
        x dqVar2 = (x) dnVar.f15226a.pop();
        while (!dnVar.f15226a.isEmpty()) {
            dqVar2 = new dq((x) dnVar.f15226a.pop(), dqVar2);
        }
        return dqVar2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final byte a(int i7) {
        x.y(i7, this.f15238d);
        return b(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final byte b(int i7) {
        int i8 = this.f15242i;
        return i7 < i8 ? this.f15239e.b(i7) : this.f15240f.b(i7 - i8);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final int d() {
        return this.f15238d;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    protected final void e(byte[] bArr, int i7, int i8, int i9) {
        int i10 = i7 + i9;
        int i11 = this.f15242i;
        if (i10 <= i11) {
            this.f15239e.e(bArr, i7, i8, i9);
        } else {
            if (i7 >= i11) {
                this.f15240f.e(bArr, i7 - i11, i8, i9);
                return;
            }
            int i12 = i11 - i7;
            this.f15239e.e(bArr, i7, i8, i12);
            this.f15240f.e(bArr, 0, i8 + i12, i9 - i12);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (this.f15238d != xVar.d()) {
            return false;
        }
        if (this.f15238d == 0) {
            return true;
        }
        int i7 = this.f15340c;
        int i8 = xVar.f15340c;
        if (i7 != 0 && i8 != 0 && i7 != i8) {
            return false;
        }
        Cdo cdo = new Cdo(this);
        u next = cdo.next();
        Cdo cdo2 = new Cdo(xVar);
        u next2 = cdo2.next();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int iD = next.d() - i9;
            int iD2 = next2.d() - i10;
            int iMin = Math.min(iD, iD2);
            if (!(i9 == 0 ? next.g(next2, i10, iMin) : next2.g(next, i9, iMin))) {
                return false;
            }
            i11 += iMin;
            int i12 = this.f15238d;
            if (i11 >= i12) {
                if (i11 == i12) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iD) {
                i9 = 0;
                next = cdo.next();
            } else {
                i9 += iMin;
                next = next;
            }
            if (iMin == iD2) {
                next2 = cdo2.next();
                i10 = 0;
            } else {
                i10 += iMin;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    protected final int f() {
        return this.f15241g;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    protected final boolean h() {
        return this.f15238d >= c(this.f15241g);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    protected final int i(int i7, int i8, int i9) {
        int i10 = i8 + i9;
        int i11 = this.f15242i;
        if (i10 <= i11) {
            return this.f15239e.i(i7, i8, i9);
        }
        if (i8 >= i11) {
            return this.f15240f.i(i7, i8 - i11, i9);
        }
        int i12 = i11 - i8;
        return this.f15240f.i(this.f15239e.i(i7, i8, i12), 0, i9 - i12);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new dm(this);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final x j(int i7, int i8) {
        int iQ = x.q(i7, i8, this.f15238d);
        if (iQ == 0) {
            return x.f15339b;
        }
        if (iQ == this.f15238d) {
            return this;
        }
        int i9 = this.f15242i;
        if (i8 <= i9) {
            return this.f15239e.j(i7, i8);
        }
        int i10 = i8 - i9;
        if (i7 >= i9) {
            return this.f15240f.j(i7 - i9, i10);
        }
        return new dq(this.f15239e.w(i7), this.f15240f.j(0, i10));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final ac k() {
        ArrayList<ByteBuffer> arrayList = new ArrayList();
        Cdo cdo = new Cdo(this);
        while (cdo.hasNext()) {
            arrayList.add(cdo.next().n());
        }
        int i7 = ac.f15036e;
        int i8 = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : arrayList) {
            iRemaining += byteBuffer.remaining();
            i8 = byteBuffer.hasArray() ? i8 | 1 : byteBuffer.isDirect() ? i8 | 2 : i8 | 4;
        }
        return i8 == 2 ? new z(arrayList, iRemaining) : ac.J(new cd(arrayList));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final InputStream l() {
        return new dp(this);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    protected final String m(Charset charset) {
        return new String(B(), charset);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final ByteBuffer n() {
        return ByteBuffer.wrap(B()).asReadOnlyBuffer();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final void o(n nVar) throws IOException {
        this.f15239e.o(nVar);
        this.f15240f.o(nVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final void p(OutputStream outputStream) throws IOException {
        this.f15239e.p(outputStream);
        this.f15240f.p(outputStream);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    /* JADX INFO: renamed from: r */
    public final s iterator() {
        return new dm(this);
    }

    Object writeReplace() {
        return new v(B());
    }
}
