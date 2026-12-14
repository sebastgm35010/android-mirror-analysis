package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class bt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cp f46156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dc f46157b;

    public bt() {
        this(new cj.a());
    }

    private ck j(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        this.f46157b.a(bArr);
        int length = bxVarArr.length + 1;
        bx[] bxVarArr2 = new bx[length];
        int i7 = 0;
        bxVarArr2[0] = bxVar;
        int i8 = 0;
        while (i8 < bxVarArr.length) {
            int i9 = i8 + 1;
            bxVarArr2[i9] = bxVarArr[i8];
            i8 = i9;
        }
        this.f46156a.j();
        ck ckVarL = null;
        while (i7 < length) {
            ckVarL = this.f46156a.l();
            if (ckVarL.f46237b == 0 || ckVarL.f46238c > bxVarArr2[i7].a()) {
                return null;
            }
            if (ckVarL.f46238c != bxVarArr2[i7].a()) {
                cs.a(this.f46156a, ckVarL.f46237b);
                this.f46156a.m();
            } else {
                i7++;
                if (i7 < length) {
                    this.f46156a.j();
                }
            }
        }
        return ckVarL;
    }

    public void a(bq bqVar, byte[] bArr) throws bw {
        try {
            this.f46157b.a(bArr);
            bqVar.read(this.f46156a);
        } finally {
            this.f46157b.e();
            this.f46156a.B();
        }
    }

    public Byte b(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (Byte) a((byte) 3, bArr, bxVar, bxVarArr);
    }

    public Double c(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (Double) a((byte) 4, bArr, bxVar, bxVarArr);
    }

    public Short d(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (Short) a((byte) 6, bArr, bxVar, bxVarArr);
    }

    public Integer e(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (Integer) a((byte) 8, bArr, bxVar, bxVarArr);
    }

    public Long f(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (Long) a((byte) 10, bArr, bxVar, bxVarArr);
    }

    public String g(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (String) a((byte) 11, bArr, bxVar, bxVarArr);
    }

    public ByteBuffer h(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (ByteBuffer) a((byte) 100, bArr, bxVar, bxVarArr);
    }

    public Short i(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        try {
            try {
                if (j(bArr, bxVar, bxVarArr) == null) {
                    this.f46157b.e();
                    this.f46156a.B();
                    return null;
                }
                this.f46156a.j();
                Short shValueOf = Short.valueOf(this.f46156a.l().f46238c);
                this.f46157b.e();
                this.f46156a.B();
                return shValueOf;
            } catch (Exception e7) {
                throw new bw(e7);
            }
        } catch (Throwable th) {
            this.f46157b.e();
            this.f46156a.B();
            throw th;
        }
    }

    public bt(cr crVar) {
        dc dcVar = new dc();
        this.f46157b = dcVar;
        this.f46156a = crVar.a(dcVar);
    }

    public void a(bq bqVar, String str, String str2) throws bw {
        try {
            try {
                a(bqVar, str.getBytes(str2));
                this.f46156a.B();
            } catch (UnsupportedEncodingException unused) {
                throw new bw("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } catch (Throwable th) {
            this.f46156a.B();
            throw th;
        }
    }

    public void a(bq bqVar, byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        try {
            try {
                if (j(bArr, bxVar, bxVarArr) != null) {
                    bqVar.read(this.f46156a);
                }
                this.f46157b.e();
                this.f46156a.B();
            } catch (Exception e7) {
                throw new bw(e7);
            }
        } catch (Throwable th) {
            this.f46157b.e();
            this.f46156a.B();
            throw th;
        }
    }

    public Boolean a(byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        return (Boolean) a((byte) 2, bArr, bxVar, bxVarArr);
    }

    private Object a(byte b7, byte[] bArr, bx bxVar, bx... bxVarArr) throws bw {
        try {
            try {
                ck ckVarJ = j(bArr, bxVar, bxVarArr);
                if (ckVarJ != null) {
                    if (b7 != 2) {
                        if (b7 != 3) {
                            if (b7 != 4) {
                                if (b7 != 6) {
                                    if (b7 != 8) {
                                        if (b7 != 100) {
                                            if (b7 != 10) {
                                                if (b7 == 11 && ckVarJ.f46237b == 11) {
                                                    String strZ = this.f46156a.z();
                                                    this.f46157b.e();
                                                    this.f46156a.B();
                                                    return strZ;
                                                }
                                            } else if (ckVarJ.f46237b == 10) {
                                                Long lValueOf = Long.valueOf(this.f46156a.x());
                                                this.f46157b.e();
                                                this.f46156a.B();
                                                return lValueOf;
                                            }
                                        } else if (ckVarJ.f46237b == 11) {
                                            ByteBuffer byteBufferA = this.f46156a.A();
                                            this.f46157b.e();
                                            this.f46156a.B();
                                            return byteBufferA;
                                        }
                                    } else if (ckVarJ.f46237b == 8) {
                                        Integer numValueOf = Integer.valueOf(this.f46156a.w());
                                        this.f46157b.e();
                                        this.f46156a.B();
                                        return numValueOf;
                                    }
                                } else if (ckVarJ.f46237b == 6) {
                                    Short shValueOf = Short.valueOf(this.f46156a.v());
                                    this.f46157b.e();
                                    this.f46156a.B();
                                    return shValueOf;
                                }
                            } else if (ckVarJ.f46237b == 4) {
                                Double dValueOf = Double.valueOf(this.f46156a.y());
                                this.f46157b.e();
                                this.f46156a.B();
                                return dValueOf;
                            }
                        } else if (ckVarJ.f46237b == 3) {
                            Byte bValueOf = Byte.valueOf(this.f46156a.u());
                            this.f46157b.e();
                            this.f46156a.B();
                            return bValueOf;
                        }
                    } else if (ckVarJ.f46237b == 2) {
                        Boolean boolValueOf = Boolean.valueOf(this.f46156a.t());
                        this.f46157b.e();
                        this.f46156a.B();
                        return boolValueOf;
                    }
                }
                this.f46157b.e();
                this.f46156a.B();
                return null;
            } catch (Exception e7) {
                throw new bw(e7);
            }
        } catch (Throwable th) {
            this.f46157b.e();
            this.f46156a.B();
            throw th;
        }
    }

    public void a(bq bqVar, String str) throws bw {
        a(bqVar, str.getBytes());
    }
}
