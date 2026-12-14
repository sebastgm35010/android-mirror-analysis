package com.google.android.libraries.navigation.internal.adh;

import com.mapbox.search.result.SearchAddress;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
class v extends u {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final byte[] f15337a;

    public v(byte[] bArr) {
        bArr.getClass();
        this.f15337a = bArr;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public byte a(int i7) {
        return this.f15337a[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public byte b(int i7) {
        return this.f15337a[i7];
    }

    protected int c() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public int d() {
        return this.f15337a.length;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    protected void e(byte[] bArr, int i7, int i8, int i9) {
        System.arraycopy(this.f15337a, i7, bArr, i8, i9);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x) || d() != ((x) obj).d()) {
            return false;
        }
        if (d() == 0) {
            return true;
        }
        if (!(obj instanceof v)) {
            return obj.equals(this);
        }
        v vVar = (v) obj;
        int i7 = this.f15340c;
        int i8 = vVar.f15340c;
        if (i7 == 0 || i8 == 0 || i7 == i8) {
            return g(vVar, 0, d());
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.u
    public final boolean g(x xVar, int i7, int i8) {
        if (i8 > xVar.d()) {
            throw new IllegalArgumentException("Length too large: " + i8 + d());
        }
        int i9 = i7 + i8;
        if (i9 > xVar.d()) {
            throw new IllegalArgumentException("Ran off end of other: " + i7 + SearchAddress.SEPARATOR + i8 + SearchAddress.SEPARATOR + xVar.d());
        }
        if (!(xVar instanceof v)) {
            return xVar.j(i7, i9).equals(j(0, i8));
        }
        v vVar = (v) xVar;
        byte[] bArr = this.f15337a;
        byte[] bArr2 = vVar.f15337a;
        int iC = c() + i8;
        int iC2 = c();
        int iC3 = vVar.c() + i7;
        while (iC2 < iC) {
            if (bArr[iC2] != bArr2[iC3]) {
                return false;
            }
            iC2++;
            iC3++;
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    protected final int i(int i7, int i8, int i9) {
        return ca.c(i7, this.f15337a, c() + i8, i9);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final x j(int i7, int i8) {
        int iQ = x.q(i7, i8, d());
        return iQ == 0 ? x.f15339b : new q(this.f15337a, c() + i7, iQ);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final ac k() {
        return ac.M(this.f15337a, c(), d(), true);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final InputStream l() {
        return new ByteArrayInputStream(this.f15337a, c(), d());
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    protected final String m(Charset charset) {
        return new String(this.f15337a, c(), d(), charset);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final ByteBuffer n() {
        return ByteBuffer.wrap(this.f15337a, c(), d()).asReadOnlyBuffer();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final void o(n nVar) throws IOException {
        nVar.a(this.f15337a, c(), d());
    }

    @Override // com.google.android.libraries.navigation.internal.adh.x
    public final void p(OutputStream outputStream) throws IOException {
        outputStream.write(B());
    }
}
