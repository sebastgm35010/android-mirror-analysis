package com.umeng.analytics.pro;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class cj extends cp {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final cu f46206d = new cu("");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ck f46207e = new ck("", (byte) 0, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f46208f = {0, 0, 1, 3, 7, 0, 4, 0, 5, 0, 6, 8, 12, 11, 10, 9};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte f46209h = -126;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte f46210i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte f46211j = 31;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final byte f46212k = -32;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f46213l = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    byte[] f46214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    byte[] f46215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    byte[] f46216c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private bo f46217m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private short f46218n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ck f46219o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Boolean f46220p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f46221q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private byte[] f46222r;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final byte f46224a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final byte f46225b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final byte f46226c = 3;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final byte f46227d = 4;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final byte f46228e = 5;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final byte f46229f = 6;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final byte f46230g = 7;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final byte f46231h = 8;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final byte f46232i = 9;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final byte f46233j = 10;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final byte f46234k = 11;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final byte f46235l = 12;

        private b() {
        }
    }

    public cj(dd ddVar, long j7) {
        super(ddVar);
        this.f46217m = new bo(15);
        this.f46218n = (short) 0;
        this.f46219o = null;
        this.f46220p = null;
        this.f46214a = new byte[5];
        this.f46215b = new byte[10];
        this.f46222r = new byte[1];
        this.f46216c = new byte[1];
        this.f46221q = j7;
    }

    private int E() throws bw {
        int i7 = 0;
        if (this.f46251g.h() >= 5) {
            byte[] bArrF = this.f46251g.f();
            int iG = this.f46251g.g();
            int i8 = 0;
            int i9 = 0;
            while (true) {
                byte b7 = bArrF[iG + i7];
                i8 |= (b7 & Ascii.DEL) << i9;
                if ((b7 & UnsignedBytes.MAX_POWER_OF_TWO) != 128) {
                    this.f46251g.a(i7 + 1);
                    return i8;
                }
                i9 += 7;
                i7++;
            }
        } else {
            int i10 = 0;
            while (true) {
                byte bU = u();
                i7 |= (bU & Ascii.DEL) << i10;
                if ((bU & UnsignedBytes.MAX_POWER_OF_TWO) != 128) {
                    return i7;
                }
                i10 += 7;
            }
        }
    }

    private long F() throws bw {
        int i7 = 0;
        long j7 = 0;
        if (this.f46251g.h() >= 10) {
            byte[] bArrF = this.f46251g.f();
            int iG = this.f46251g.g();
            long j8 = 0;
            int i8 = 0;
            while (true) {
                byte b7 = bArrF[iG + i7];
                j8 |= ((long) (b7 & Ascii.DEL)) << i8;
                if ((b7 & UnsignedBytes.MAX_POWER_OF_TWO) != 128) {
                    this.f46251g.a(i7 + 1);
                    return j8;
                }
                i8 += 7;
                i7++;
            }
        } else {
            while (true) {
                byte bU = u();
                j7 |= ((long) (bU & Ascii.DEL)) << i7;
                if ((bU & UnsignedBytes.MAX_POWER_OF_TWO) != 128) {
                    return j7;
                }
                i7 += 7;
            }
        }
    }

    private int c(int i7) {
        return (i7 >> 31) ^ (i7 << 1);
    }

    private long d(long j7) {
        return (-(j7 & 1)) ^ (j7 >>> 1);
    }

    private int g(int i7) {
        return (-(i7 & 1)) ^ (i7 >>> 1);
    }

    @Override // com.umeng.analytics.pro.cp
    public ByteBuffer A() throws bw {
        int iE = E();
        f(iE);
        if (iE == 0) {
            return ByteBuffer.wrap(new byte[0]);
        }
        byte[] bArr = new byte[iE];
        this.f46251g.d(bArr, 0, iE);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.cp
    public void B() {
        this.f46217m.c();
        this.f46218n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.cp
    public void a() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public void b() throws bw {
        this.f46218n = this.f46217m.a();
    }

    @Override // com.umeng.analytics.pro.cp
    public void e() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public void f() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public cn h() throws bw {
        byte bU = u();
        if (bU != -126) {
            throw new cq("Expected protocol id " + Integer.toHexString(-126) + " but got " + Integer.toHexString(bU));
        }
        byte bU2 = u();
        byte b7 = (byte) (bU2 & 31);
        if (b7 == 1) {
            return new cn(z(), (byte) ((bU2 >> 5) & 3), E());
        }
        throw new cq("Expected version 1 but got " + ((int) b7));
    }

    @Override // com.umeng.analytics.pro.cp
    public void i() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public cu j() throws bw {
        this.f46217m.a(this.f46218n);
        this.f46218n = (short) 0;
        return f46206d;
    }

    @Override // com.umeng.analytics.pro.cp
    public void k() throws bw {
        this.f46218n = this.f46217m.a();
    }

    @Override // com.umeng.analytics.pro.cp
    public ck l() throws bw {
        byte bU = u();
        if (bU == 0) {
            return f46207e;
        }
        short s6 = (short) ((bU & 240) >> 4);
        byte b7 = (byte) (bU & 15);
        ck ckVar = new ck("", d(b7), s6 == 0 ? v() : (short) (this.f46218n + s6));
        if (c(bU)) {
            this.f46220p = b7 == 1 ? Boolean.TRUE : Boolean.FALSE;
        }
        this.f46218n = ckVar.f46238c;
        return ckVar;
    }

    @Override // com.umeng.analytics.pro.cp
    public void m() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public cm n() throws bw {
        int iE = E();
        byte bU = iE == 0 ? (byte) 0 : u();
        return new cm(d((byte) (bU >> 4)), d((byte) (bU & 15)), iE);
    }

    @Override // com.umeng.analytics.pro.cp
    public void o() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public cl p() throws bw {
        byte bU = u();
        int iE = (bU >> 4) & 15;
        if (iE == 15) {
            iE = E();
        }
        return new cl(d(bU), iE);
    }

    @Override // com.umeng.analytics.pro.cp
    public void q() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public ct r() throws bw {
        return new ct(p());
    }

    @Override // com.umeng.analytics.pro.cp
    public void s() throws bw {
    }

    @Override // com.umeng.analytics.pro.cp
    public boolean t() throws bw {
        Boolean bool = this.f46220p;
        if (bool == null) {
            return u() == 1;
        }
        boolean zBooleanValue = bool.booleanValue();
        this.f46220p = null;
        return zBooleanValue;
    }

    @Override // com.umeng.analytics.pro.cp
    public byte u() throws bw {
        if (this.f46251g.h() <= 0) {
            this.f46251g.d(this.f46216c, 0, 1);
            return this.f46216c[0];
        }
        byte b7 = this.f46251g.f()[this.f46251g.g()];
        this.f46251g.a(1);
        return b7;
    }

    @Override // com.umeng.analytics.pro.cp
    public short v() throws bw {
        return (short) g(E());
    }

    @Override // com.umeng.analytics.pro.cp
    public int w() throws bw {
        return g(E());
    }

    @Override // com.umeng.analytics.pro.cp
    public long x() throws bw {
        return d(F());
    }

    @Override // com.umeng.analytics.pro.cp
    public double y() throws bw {
        byte[] bArr = new byte[8];
        this.f46251g.d(bArr, 0, 8);
        return Double.longBitsToDouble(a(bArr));
    }

    @Override // com.umeng.analytics.pro.cp
    public String z() throws bw {
        int iE = E();
        f(iE);
        if (iE == 0) {
            return "";
        }
        try {
            if (this.f46251g.h() < iE) {
                return new String(e(iE), "UTF-8");
            }
            String str = new String(this.f46251g.f(), this.f46251g.g(), iE, "UTF-8");
            this.f46251g.a(iE);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new bw("UTF-8 not supported!");
        }
    }

    public static class a implements cr {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f46223a;

        public a() {
            this.f46223a = -1L;
        }

        @Override // com.umeng.analytics.pro.cr
        public cp a(dd ddVar) {
            return new cj(ddVar, this.f46223a);
        }

        public a(int i7) {
            this.f46223a = i7;
        }
    }

    private void b(int i7) throws bw {
        int i8 = 0;
        while ((i7 & (-128)) != 0) {
            this.f46214a[i8] = (byte) ((i7 & 127) | 128);
            i7 >>>= 7;
            i8++;
        }
        byte[] bArr = this.f46214a;
        bArr[i8] = (byte) i7;
        this.f46251g.b(bArr, 0, i8 + 1);
    }

    private long c(long j7) {
        return (j7 >> 63) ^ (j7 << 1);
    }

    private byte[] e(int i7) throws bw {
        if (i7 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i7];
        this.f46251g.d(bArr, 0, i7);
        return bArr;
    }

    private void f(int i7) throws cq {
        if (i7 < 0) {
            throw new cq("Negative length: " + i7);
        }
        long j7 = this.f46221q;
        if (j7 == -1 || i7 <= j7) {
            return;
        }
        throw new cq("Length exceeded max allowed: " + i7);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cn cnVar) throws bw {
        b(f46209h);
        d(((cnVar.f46245b << 5) & (-32)) | 1);
        b(cnVar.f46246c);
        a(cnVar.f46244a);
    }

    @Override // com.umeng.analytics.pro.cp
    public void d() throws bw {
        b((byte) 0);
    }

    @Override // com.umeng.analytics.pro.cp
    public void g() throws bw {
    }

    private void d(int i7) throws bw {
        b((byte) i7);
    }

    @Override // com.umeng.analytics.pro.cp
    public void c() throws bw {
    }

    private boolean c(byte b7) {
        int i7 = b7 & 15;
        return i7 == 1 || i7 == 2;
    }

    private byte d(byte b7) throws cq {
        byte b8 = (byte) (b7 & 15);
        switch (b8) {
            case 0:
                return (byte) 0;
            case 1:
            case 2:
                return (byte) 2;
            case 3:
                return (byte) 3;
            case 4:
                return (byte) 6;
            case 5:
                return (byte) 8;
            case 6:
                return (byte) 10;
            case 7:
                return (byte) 4;
            case 8:
                return (byte) 11;
            case 9:
                return (byte) 15;
            case 10:
                return (byte) 14;
            case 11:
                return (byte) 13;
            case 12:
                return (byte) 12;
            default:
                throw new cq("don't know what type: " + ((int) b8));
        }
    }

    private void b(long j7) throws bw {
        int i7 = 0;
        while (((-128) & j7) != 0) {
            this.f46215b[i7] = (byte) ((127 & j7) | 128);
            j7 >>>= 7;
            i7++;
        }
        byte[] bArr = this.f46215b;
        bArr[i7] = (byte) j7;
        this.f46251g.b(bArr, 0, i7 + 1);
    }

    private byte e(byte b7) {
        return f46208f[b7];
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cu cuVar) throws bw {
        this.f46217m.a(this.f46218n);
        this.f46218n = (short) 0;
    }

    private void b(byte b7) throws bw {
        byte[] bArr = this.f46222r;
        bArr[0] = b7;
        this.f46251g.b(bArr);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(ck ckVar) throws bw {
        if (ckVar.f46237b == 2) {
            this.f46219o = ckVar;
        } else {
            a(ckVar, (byte) -1);
        }
    }

    public cj(dd ddVar) {
        this(ddVar, -1L);
    }

    private void a(ck ckVar, byte b7) throws bw {
        if (b7 == -1) {
            b7 = e(ckVar.f46237b);
        }
        short s6 = ckVar.f46238c;
        short s7 = this.f46218n;
        if (s6 > s7 && s6 - s7 <= 15) {
            d(b7 | ((s6 - s7) << 4));
        } else {
            b(b7);
            a(ckVar.f46238c);
        }
        this.f46218n = ckVar.f46238c;
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cm cmVar) throws bw {
        int i7 = cmVar.f46243c;
        if (i7 == 0) {
            d(0);
            return;
        }
        b(i7);
        d(e(cmVar.f46242b) | (e(cmVar.f46241a) << 4));
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cl clVar) throws bw {
        a(clVar.f46239a, clVar.f46240b);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(ct ctVar) throws bw {
        a(ctVar.f46261a, ctVar.f46262b);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(boolean z6) throws bw {
        ck ckVar = this.f46219o;
        if (ckVar != null) {
            a(ckVar, z6 ? (byte) 1 : (byte) 2);
            this.f46219o = null;
        } else {
            b(z6 ? (byte) 1 : (byte) 2);
        }
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(byte b7) throws bw {
        b(b7);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(short s6) throws bw {
        b(c((int) s6));
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(int i7) throws bw {
        b(c(i7));
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(long j7) throws bw {
        b(c(j7));
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(double d7) throws bw {
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
        a(Double.doubleToLongBits(d7), bArr, 0);
        this.f46251g.b(bArr);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(String str) throws bw {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new bw("UTF-8 not supported!");
        }
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(ByteBuffer byteBuffer) throws bw {
        a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position());
    }

    private void a(byte[] bArr, int i7, int i8) throws bw {
        b(i8);
        this.f46251g.b(bArr, i7, i8);
    }

    protected void a(byte b7, int i7) throws bw {
        if (i7 <= 14) {
            d(e(b7) | (i7 << 4));
        } else {
            d(e(b7) | 240);
            b(i7);
        }
    }

    private void a(long j7, byte[] bArr, int i7) {
        bArr[i7] = (byte) (j7 & 255);
        bArr[i7 + 1] = (byte) ((j7 >> 8) & 255);
        bArr[i7 + 2] = (byte) ((j7 >> 16) & 255);
        bArr[i7 + 3] = (byte) ((j7 >> 24) & 255);
        bArr[i7 + 4] = (byte) ((j7 >> 32) & 255);
        bArr[i7 + 5] = (byte) ((j7 >> 40) & 255);
        bArr[i7 + 6] = (byte) ((j7 >> 48) & 255);
        bArr[i7 + 7] = (byte) ((j7 >> 56) & 255);
    }

    private long a(byte[] bArr) {
        return ((((long) bArr[7]) & 255) << 56) | ((((long) bArr[6]) & 255) << 48) | ((((long) bArr[5]) & 255) << 40) | ((((long) bArr[4]) & 255) << 32) | ((((long) bArr[3]) & 255) << 24) | ((((long) bArr[2]) & 255) << 16) | ((((long) bArr[1]) & 255) << 8) | (255 & ((long) bArr[0]));
    }
}
