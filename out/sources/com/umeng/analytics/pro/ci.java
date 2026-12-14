package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class ci extends cp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final int f46188a = -65536;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final int f46189b = -2147418112;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final cu f46190h = new cu();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f46191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f46192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f46193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f46194f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f46195i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f46196j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f46197k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte[] f46198l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f46199m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f46200n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f46201o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private byte[] f46202p;

    public static class a implements cr {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected boolean f46203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f46204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f46205c;

        public a() {
            this(false, true);
        }

        @Override // com.umeng.analytics.pro.cr
        public cp a(dd ddVar) {
            ci ciVar = new ci(ddVar, this.f46203a, this.f46204b);
            int i7 = this.f46205c;
            if (i7 != 0) {
                ciVar.c(i7);
            }
            return ciVar;
        }

        public a(boolean z6, boolean z7) {
            this(z6, z7, 0);
        }

        public a(boolean z6, boolean z7, int i7) {
            this.f46203a = z6;
            this.f46204b = z7;
            this.f46205c = i7;
        }
    }

    public ci(dd ddVar) {
        this(ddVar, false, true);
    }

    @Override // com.umeng.analytics.pro.cp
    public ByteBuffer A() throws bw {
        int iW = w();
        d(iW);
        if (this.f46251g.h() >= iW) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.f46251g.f(), this.f46251g.g(), iW);
            this.f46251g.a(iW);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iW];
        this.f46251g.d(bArr, 0, iW);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a() {
    }

    @Override // com.umeng.analytics.pro.cp
    public void b() {
    }

    @Override // com.umeng.analytics.pro.cp
    public void c() {
    }

    @Override // com.umeng.analytics.pro.cp
    public void d() throws bw {
        a((byte) 0);
    }

    @Override // com.umeng.analytics.pro.cp
    public void e() {
    }

    @Override // com.umeng.analytics.pro.cp
    public void f() {
    }

    @Override // com.umeng.analytics.pro.cp
    public void g() {
    }

    @Override // com.umeng.analytics.pro.cp
    public cn h() throws bw {
        int iW = w();
        if (iW < 0) {
            if (((-65536) & iW) == f46189b) {
                return new cn(z(), (byte) (iW & 255), w());
            }
            throw new cq(4, "Bad version in readMessageBegin");
        }
        if (this.f46191c) {
            throw new cq(4, "Missing version in readMessageBegin, old client?");
        }
        return new cn(b(iW), u(), w());
    }

    @Override // com.umeng.analytics.pro.cp
    public void i() {
    }

    @Override // com.umeng.analytics.pro.cp
    public cu j() {
        return f46190h;
    }

    @Override // com.umeng.analytics.pro.cp
    public void k() {
    }

    @Override // com.umeng.analytics.pro.cp
    public ck l() throws bw {
        byte bU = u();
        return new ck("", bU, bU == 0 ? (short) 0 : v());
    }

    @Override // com.umeng.analytics.pro.cp
    public void m() {
    }

    @Override // com.umeng.analytics.pro.cp
    public cm n() throws bw {
        return new cm(u(), u(), w());
    }

    @Override // com.umeng.analytics.pro.cp
    public void o() {
    }

    @Override // com.umeng.analytics.pro.cp
    public cl p() throws bw {
        return new cl(u(), w());
    }

    @Override // com.umeng.analytics.pro.cp
    public void q() {
    }

    @Override // com.umeng.analytics.pro.cp
    public ct r() throws bw {
        return new ct(u(), w());
    }

    @Override // com.umeng.analytics.pro.cp
    public void s() {
    }

    @Override // com.umeng.analytics.pro.cp
    public boolean t() throws bw {
        return u() == 1;
    }

    @Override // com.umeng.analytics.pro.cp
    public byte u() throws bw {
        if (this.f46251g.h() < 1) {
            a(this.f46199m, 0, 1);
            return this.f46199m[0];
        }
        byte b7 = this.f46251g.f()[this.f46251g.g()];
        this.f46251g.a(1);
        return b7;
    }

    @Override // com.umeng.analytics.pro.cp
    public short v() throws bw {
        int iG;
        byte[] bArrF = this.f46200n;
        if (this.f46251g.h() >= 2) {
            bArrF = this.f46251g.f();
            iG = this.f46251g.g();
            this.f46251g.a(2);
        } else {
            a(this.f46200n, 0, 2);
            iG = 0;
        }
        return (short) ((bArrF[iG + 1] & 255) | ((bArrF[iG] & 255) << 8));
    }

    @Override // com.umeng.analytics.pro.cp
    public int w() throws bw {
        int iG;
        byte[] bArrF = this.f46201o;
        if (this.f46251g.h() >= 4) {
            bArrF = this.f46251g.f();
            iG = this.f46251g.g();
            this.f46251g.a(4);
        } else {
            a(this.f46201o, 0, 4);
            iG = 0;
        }
        return (bArrF[iG + 3] & 255) | ((bArrF[iG] & 255) << 24) | ((bArrF[iG + 1] & 255) << 16) | ((bArrF[iG + 2] & 255) << 8);
    }

    @Override // com.umeng.analytics.pro.cp
    public long x() throws bw {
        int iG;
        byte[] bArrF = this.f46202p;
        if (this.f46251g.h() >= 8) {
            bArrF = this.f46251g.f();
            iG = this.f46251g.g();
            this.f46251g.a(8);
        } else {
            a(this.f46202p, 0, 8);
            iG = 0;
        }
        return ((long) (bArrF[iG + 7] & 255)) | (((long) (bArrF[iG] & 255)) << 56) | (((long) (bArrF[iG + 1] & 255)) << 48) | (((long) (bArrF[iG + 2] & 255)) << 40) | (((long) (bArrF[iG + 3] & 255)) << 32) | (((long) (bArrF[iG + 4] & 255)) << 24) | (((long) (bArrF[iG + 5] & 255)) << 16) | (((long) (bArrF[iG + 6] & 255)) << 8);
    }

    @Override // com.umeng.analytics.pro.cp
    public double y() throws bw {
        return Double.longBitsToDouble(x());
    }

    @Override // com.umeng.analytics.pro.cp
    public String z() throws bw {
        int iW = w();
        if (this.f46251g.h() < iW) {
            return b(iW);
        }
        try {
            String str = new String(this.f46251g.f(), this.f46251g.g(), iW, "UTF-8");
            this.f46251g.a(iW);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new bw("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    public ci(dd ddVar, boolean z6, boolean z7) {
        super(ddVar);
        this.f46194f = false;
        this.f46195i = new byte[1];
        this.f46196j = new byte[2];
        this.f46197k = new byte[4];
        this.f46198l = new byte[8];
        this.f46199m = new byte[1];
        this.f46200n = new byte[2];
        this.f46201o = new byte[4];
        this.f46202p = new byte[8];
        this.f46191c = z6;
        this.f46192d = z7;
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cu cuVar) {
    }

    public String b(int i7) throws bw {
        try {
            d(i7);
            byte[] bArr = new byte[i7];
            this.f46251g.d(bArr, 0, i7);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new bw("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    public void c(int i7) {
        this.f46193e = i7;
        this.f46194f = true;
    }

    protected void d(int i7) throws bw {
        if (i7 < 0) {
            throw new cq("Negative length: " + i7);
        }
        if (this.f46194f) {
            int i8 = this.f46193e - i7;
            this.f46193e = i8;
            if (i8 >= 0) {
                return;
            }
            throw new cq("Message length exceeded: " + i7);
        }
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cn cnVar) throws bw {
        if (this.f46192d) {
            a(cnVar.f46245b | f46189b);
            a(cnVar.f46244a);
            a(cnVar.f46246c);
        } else {
            a(cnVar.f46244a);
            a(cnVar.f46245b);
            a(cnVar.f46246c);
        }
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(ck ckVar) throws bw {
        a(ckVar.f46237b);
        a(ckVar.f46238c);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cm cmVar) throws bw {
        a(cmVar.f46241a);
        a(cmVar.f46242b);
        a(cmVar.f46243c);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(cl clVar) throws bw {
        a(clVar.f46239a);
        a(clVar.f46240b);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(ct ctVar) throws bw {
        a(ctVar.f46261a);
        a(ctVar.f46262b);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(boolean z6) throws bw {
        a(z6 ? (byte) 1 : (byte) 0);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(byte b7) throws bw {
        byte[] bArr = this.f46195i;
        bArr[0] = b7;
        this.f46251g.b(bArr, 0, 1);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(short s6) throws bw {
        byte[] bArr = this.f46196j;
        bArr[0] = (byte) ((s6 >> 8) & 255);
        bArr[1] = (byte) (s6 & 255);
        this.f46251g.b(bArr, 0, 2);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(int i7) throws bw {
        byte[] bArr = this.f46197k;
        bArr[0] = (byte) ((i7 >> 24) & 255);
        bArr[1] = (byte) ((i7 >> 16) & 255);
        bArr[2] = (byte) ((i7 >> 8) & 255);
        bArr[3] = (byte) (i7 & 255);
        this.f46251g.b(bArr, 0, 4);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(long j7) throws bw {
        byte[] bArr = this.f46198l;
        bArr[0] = (byte) ((j7 >> 56) & 255);
        bArr[1] = (byte) ((j7 >> 48) & 255);
        bArr[2] = (byte) ((j7 >> 40) & 255);
        bArr[3] = (byte) ((j7 >> 32) & 255);
        bArr[4] = (byte) ((j7 >> 24) & 255);
        bArr[5] = (byte) ((j7 >> 16) & 255);
        bArr[6] = (byte) ((j7 >> 8) & 255);
        bArr[7] = (byte) (j7 & 255);
        this.f46251g.b(bArr, 0, 8);
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(double d7) throws bw {
        a(Double.doubleToLongBits(d7));
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(String str) throws bw {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            a(bytes.length);
            this.f46251g.b(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new bw("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.cp
    public void a(ByteBuffer byteBuffer) throws bw {
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        a(iLimit);
        this.f46251g.b(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), iLimit);
    }

    private int a(byte[] bArr, int i7, int i8) throws bw {
        d(i8);
        return this.f46251g.d(bArr, i7, i8);
    }
}
