package com.google.android.libraries.navigation.internal.adh;

import com.google.android.exoplayer2.C;
import com.mapbox.search.result.SearchAddress;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public abstract class x implements Iterable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r f15338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f15339b = new v(ca.f15143b);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15340c = 0;

    static {
        int i7 = g.f15319a;
        f15338a = new w();
    }

    static int q(int i7, int i8, int i9) {
        int i10 = i8 - i7;
        if ((i7 | i8 | i10 | (i9 - i8)) >= 0) {
            return i10;
        }
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Beginning index: ", " < 0"));
        }
        if (i8 < i7) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.l(i8, i7, "Beginning index larger than ending index: ", SearchAddress.SEPARATOR));
        }
        throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.l(i9, i8, "End index: ", " >= "));
    }

    public static x s(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        q(0, iRemaining, byteBuffer.remaining());
        byte[] bArr = new byte[iRemaining];
        byteBuffer.get(bArr);
        return new v(bArr);
    }

    public static x t(byte[] bArr) {
        return u(bArr, 0, bArr.length);
    }

    public static x u(byte[] bArr, int i7, int i8) {
        q(i7, i7 + i8, bArr.length);
        return new v(f15338a.a(bArr, i7, i8));
    }

    public static x v(String str) {
        return new v(str.getBytes(ca.f15142a));
    }

    static void y(int i7, int i8) {
        if (((i8 - (i7 + 1)) | i7) < 0) {
            if (i7 >= 0) {
                throw new ArrayIndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.l(i8, i7, "Index > length: ", SearchAddress.SEPARATOR));
            }
            throw new ArrayIndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.b(i7, "Index < 0: "));
        }
    }

    public final boolean A() {
        return d() == 0;
    }

    public final byte[] B() {
        int iD = d();
        if (iD == 0) {
            return ca.f15143b;
        }
        byte[] bArr = new byte[iD];
        e(bArr, 0, 0, iD);
        return bArr;
    }

    public final String C() throws UnsupportedEncodingException {
        try {
            return x(Charset.forName(C.ASCII_NAME));
        } catch (UnsupportedCharsetException e7) {
            UnsupportedEncodingException unsupportedEncodingException = new UnsupportedEncodingException(C.ASCII_NAME);
            unsupportedEncodingException.initCause(e7);
            throw unsupportedEncodingException;
        }
    }

    public abstract byte a(int i7);

    public abstract byte b(int i7);

    public abstract int d();

    protected abstract void e(byte[] bArr, int i7, int i8, int i9);

    public abstract boolean equals(Object obj);

    protected abstract int f();

    protected abstract boolean h();

    public final int hashCode() {
        int i7 = this.f15340c;
        if (i7 == 0) {
            int iD = d();
            i7 = i(iD, 0, iD);
            if (i7 == 0) {
                i7 = 1;
            }
            this.f15340c = i7;
        }
        return i7;
    }

    protected abstract int i(int i7, int i8, int i9);

    public abstract x j(int i7, int i8);

    public abstract ac k();

    public abstract InputStream l();

    protected abstract String m(Charset charset);

    public abstract ByteBuffer n();

    public abstract void o(n nVar) throws IOException;

    public abstract void p(OutputStream outputStream) throws IOException;

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public s iterator() {
        return new o(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(d());
        objArr[2] = d() <= 50 ? eb.a(this) : String.valueOf(eb.a(j(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public final x w(int i7) {
        return j(i7, d());
    }

    public final String x(Charset charset) {
        return d() == 0 ? "" : m(charset);
    }

    @Deprecated
    public final void z(byte[] bArr, int i7, int i8, int i9) {
        q(i7, i7 + i9, d());
        q(i8, i8 + i9, bArr.length);
        if (i9 > 0) {
            e(bArr, i7, i8, i9);
        }
    }
}
