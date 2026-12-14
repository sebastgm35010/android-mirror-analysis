package com.google.android.libraries.navigation.internal.pm;

import android.content.Context;
import com.google.android.libraries.navigation.internal.oj.m;
import com.google.android.libraries.navigation.internal.oj.t;
import com.google.android.libraries.navigation.internal.oj.x;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class d extends x {
    private final a A;
    private final a B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f32123a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f32124m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f32125n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f32126o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f32127p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f32128q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f32129r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f32130s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f32131t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float[] f32132u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final float[] f32133v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final float[] f32134w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float[] f32135x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ol.d f32136y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final t f32137z;

    public d(Context context, t tVar, com.google.android.libraries.navigation.internal.my.a aVar) {
        super(aVar);
        this.f32132u = new float[4];
        this.f32133v = new float[4];
        this.f32134w = new float[4];
        this.f32135x = new float[4];
        this.f32137z = tVar;
        this.f32136y = tVar.u();
        a aVar2 = new a(context);
        this.A = aVar2;
        this.B = aVar2;
    }

    final synchronized void A() {
        try {
            float[] fArr = this.f32134w;
            a aVar = this.B;
            int i7 = 0;
            if (aVar.f32106h == 0) {
                Arrays.fill(fArr, 0.0f);
            } else {
                aVar.f32101c.computeScrollOffset();
                int currX = aVar.f32101c.getCurrX();
                aVar.f32107i = currX;
                float f7 = currX / aVar.f32106h;
                fArr[0] = ((aVar.f32102d + 0.0f) * f7) + 0.0f;
                fArr[1] = ((aVar.f32103e + 0.0f) * f7) + 0.0f;
                fArr[2] = ((aVar.f32104f + 0.0f) * f7) + 0.0f;
                fArr[3] = ((aVar.f32105g + 0.0f) * f7) + 0.0f;
            }
            while (true) {
                float[] fArr2 = this.f32134w;
                int length = fArr2.length;
                if (i7 < 4) {
                    float[] fArr3 = this.f32135x;
                    float[] fArr4 = this.f32133v;
                    fArr3[i7] = fArr2[i7] - fArr4[i7];
                    fArr4[i7] = fArr2[i7];
                    i7++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void B(float f7, float f8) {
        this.f32126o += f7;
        this.f32127p += f8;
    }

    final synchronized void C(float f7) {
        this.f32125n += f7;
    }

    final synchronized boolean D() {
        return this.f32131t;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.x, com.google.android.libraries.navigation.internal.ok.b
    public final int a(long j7) {
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        synchronized (this) {
            try {
                float f12 = this.f32128q;
                float f13 = this.f32129r;
                if (this.f32131t) {
                    A();
                    float f14 = this.f32126o;
                    float[] fArr = this.f32135x;
                    f7 = f14 + fArr[0];
                    f8 = this.f32127p + fArr[1];
                    f10 = this.f32123a + fArr[2];
                    f11 = this.f32124m + fArr[3];
                    f9 = this.f32125n;
                    this.f32125n = 0.0f;
                    this.f32124m = 0.0f;
                    this.f32123a = 0.0f;
                    this.f32127p = 0.0f;
                    this.f32126o = 0.0f;
                } else {
                    f7 = this.f32126o;
                    f8 = this.f32127p;
                    f9 = this.f32125n;
                    float f15 = this.f32123a;
                    float fMax = f15 < 0.0f ? Math.max(f15, f15 * f15 * (-10.0f)) : Math.min(f15, f15 * f15 * 10.0f);
                    float f16 = this.f32124m;
                    float fMax2 = f16 < 0.0f ? Math.max(f16, f16 * f16 * (-0.1f)) : Math.min(f16, f16 * f16 * 0.1f);
                    this.f32123a = f15 - fMax;
                    this.f32124m = f16 - fMax2;
                    this.f32126o = 0.0f;
                    this.f32127p = 0.0f;
                    this.f32125n = 0.0f;
                    f10 = fMax;
                    f11 = fMax2;
                }
                if (this.f30027f != 0) {
                    if (Math.abs(f7) < 0.1d && Math.abs(f8) < 0.1d && Math.abs(f10) < 1.0E-4d && Math.abs(f11) < 0.001d && f9 == 0.0f) {
                        a aVar = this.B;
                        if (aVar.f32107i == aVar.f32106h) {
                        }
                    }
                    boolean z6 = ((f7 == 0.0f && f8 == 0.0f) || (this.f30027f & com.google.android.libraries.navigation.internal.ol.d.f30054c) == 0) ? false : true;
                    boolean z7 = (f11 == 0.0f || (this.f30027f & com.google.android.libraries.navigation.internal.ol.d.f30057f) == 0) ? false : true;
                    boolean z8 = (f10 == 0.0f || (this.f30027f & com.google.android.libraries.navigation.internal.ol.d.f30055d) == 0) ? false : true;
                    boolean z9 = (f9 == 0.0f || (this.f30027f & com.google.android.libraries.navigation.internal.ol.d.f30056e) == 0) ? false : true;
                    if (z6) {
                        com.google.android.libraries.navigation.internal.ol.d dVarL = com.google.android.libraries.navigation.internal.oj.j.l(this.f32137z, this.f32136y, f7, f8);
                        this.f32136y = dVarL;
                        if (z7 || z8 || z9) {
                            this.f32137z.z(dVarL);
                        }
                    }
                    if (z7) {
                        if (this.f32130s) {
                            t tVar = this.f32137z;
                            com.google.android.libraries.navigation.internal.ol.d dVarU = tVar.u();
                            float fQ = f12 - (tVar.q() * dVarU.f30065n.a());
                            float fP = f13 - (tVar.p() * dVarU.f30065n.b());
                            com.google.android.libraries.navigation.internal.ol.a aVar2 = new com.google.android.libraries.navigation.internal.ol.a(com.google.android.libraries.navigation.internal.oj.j.l(tVar, dVarU, fQ, fP));
                            aVar2.f30043e = dVarU.f30064m + f11;
                            tVar.f30016c.f(aVar2);
                            com.google.android.libraries.navigation.internal.ol.d dVarA = aVar2.a();
                            tVar.z(dVarA);
                            this.f32136y = com.google.android.libraries.navigation.internal.oj.j.l(tVar, dVarA, -fQ, -fP);
                        } else {
                            com.google.android.libraries.navigation.internal.ol.a aVar3 = new com.google.android.libraries.navigation.internal.ol.a(this.f32136y);
                            aVar3.f30043e = this.f32136y.f30064m + f11;
                            this.f32136y = aVar3.a();
                        }
                        if (z8 || z9) {
                            this.f32137z.z(this.f32136y);
                        }
                    }
                    if (z8) {
                        com.google.android.libraries.navigation.internal.ol.d dVar = this.f32136y;
                        float f17 = dVar.f30062k + f10;
                        if (this.f32130s) {
                            this.f32136y = com.google.android.libraries.navigation.internal.oj.j.k(this.f32137z, dVar, f17, f12, f13);
                        } else {
                            com.google.android.libraries.navigation.internal.ol.a aVar4 = new com.google.android.libraries.navigation.internal.ol.a(dVar);
                            aVar4.f30041c = f17;
                            this.f32136y = aVar4.a();
                        }
                        if (z9) {
                            this.f32137z.z(this.f32136y);
                        }
                    }
                    if (z9) {
                        com.google.android.libraries.navigation.internal.ol.a aVar5 = new com.google.android.libraries.navigation.internal.ol.a(this.f32136y);
                        aVar5.f30042d = this.f32136y.f30063l + f9;
                        this.f32136y = aVar5.a();
                    }
                    this.f32136y = this.f32137z.f30016c.e(this.f32136y);
                    return 6;
                }
                this.f32125n = 0.0f;
                this.f32123a = 0.0f;
                this.f32124m = 0.0f;
                this.f32127p = 0.0f;
                this.f32126o = 0.0f;
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0022 A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000e, B:9:0x0013, B:11:0x0019, B:17:0x0024, B:19:0x002a, B:20:0x002d, B:22:0x0033, B:23:0x0036, B:25:0x003c, B:26:0x003f, B:28:0x0043, B:30:0x004b, B:33:0x0054, B:35:0x005a, B:36:0x005d, B:38:0x0063, B:32:0x0051, B:16:0x0022), top: B:46:0x0001 }] */
    @Override // com.google.android.libraries.navigation.internal.oj.x, com.google.android.libraries.navigation.internal.ok.b
    public final synchronized int b() {
        int i7;
        try {
            if (this.f32126o == 0.0f && this.f32127p == 0.0f) {
                i7 = 0;
                if (this.f32130s && (this.f32123a != 0.0f || this.f32124m != 0.0f)) {
                    i7 = com.google.android.libraries.navigation.internal.ol.d.f30054c;
                }
            } else {
                i7 = com.google.android.libraries.navigation.internal.ol.d.f30054c;
            }
            if (this.f32123a != 0.0f) {
                i7 |= com.google.android.libraries.navigation.internal.ol.d.f30055d;
            }
            if (this.f32125n != 0.0f) {
                i7 |= com.google.android.libraries.navigation.internal.ol.d.f30056e;
            }
            if (this.f32124m != 0.0f) {
                i7 |= com.google.android.libraries.navigation.internal.ol.d.f30057f;
            }
            if (this.f32131t) {
                a aVar = this.B;
                if (aVar.f32102d != 0.0f || aVar.f32103e != 0.0f) {
                    i7 |= com.google.android.libraries.navigation.internal.ol.d.f30054c;
                }
                if (aVar.f32104f != 0.0f) {
                    i7 |= com.google.android.libraries.navigation.internal.ol.d.f30055d;
                }
                if (aVar.f32105g != 0.0f) {
                    return com.google.android.libraries.navigation.internal.ol.d.f30057f | i7;
                }
            }
            return i7;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oj.x, com.google.android.libraries.navigation.internal.ok.b
    public final long c() {
        return 0L;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.x, com.google.android.libraries.navigation.internal.ok.b
    public final boolean e() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.x, com.google.android.libraries.navigation.internal.ok.b
    public final Object g(int i7) {
        return this.f32136y.d(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.oj.x, com.google.android.libraries.navigation.internal.ok.b
    public final Object h(int i7) {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.x, com.google.android.libraries.navigation.internal.ok.b
    public final void l(int i7) {
        this.f30027f = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.x
    public final boolean m(com.google.android.libraries.navigation.internal.ol.d dVar, com.google.android.libraries.navigation.internal.ol.d dVar2) {
        ar.q(dVar);
        this.f32136y = dVar;
        return true;
    }

    final synchronized float n() {
        return this.f32136y.f30062k;
    }

    final synchronized float t() {
        return this.B.f32104f;
    }

    final synchronized float u(float f7) {
        float f8;
        try {
            f8 = this.f32124m + f7;
            this.f32124m = f8;
            if (f7 != 0.0f) {
                this.f32130s = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return m.b(this.f32136y.f30064m + f8);
    }

    final synchronized float v(float f7, float f8, float f9) {
        float f10;
        try {
            f10 = this.f32124m + f7;
            this.f32124m = f10;
            if (f7 != 0.0f) {
                this.f32128q = f8;
                this.f32129r = f9;
                this.f32130s = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return m.b(this.f32136y.f30064m + f10);
    }

    final synchronized float w(float f7) {
        float f8;
        try {
            f8 = this.f32123a + f7;
            this.f32123a = f8;
            if (f7 != 0.0f) {
                this.f32130s = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return m.c(this.f32136y.f30062k + f8);
    }

    final synchronized float x(float f7, float f8, float f9) {
        float f10;
        try {
            f10 = this.f32123a + f7;
            this.f32123a = f10;
            if (f7 != 0.0f) {
                this.f32128q = f8;
                this.f32129r = f9;
                this.f32130s = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return m.c(this.f32136y.f30062k + f10);
    }

    final synchronized void y() {
        this.f32131t = false;
        a aVar = this.B;
        aVar.f32101c.abortAnimation();
        aVar.f32107i = aVar.f32106h;
    }

    final synchronized void z(float[] fArr) {
        try {
            this.f32131t = true;
            float[] fArr2 = this.f32132u;
            int length = fArr2.length;
            System.arraycopy(fArr, 0, fArr2, 0, 4);
            float[] fArr3 = this.f32132u;
            float f7 = fArr3[0];
            float f8 = fArr3[1];
            float f9 = fArr3[2];
            float f10 = fArr3[3];
            float fAbs = f9 == 0.0f ? 1.0f : Math.abs(15.0f / f9);
            if (fAbs < 1.0f) {
                f7 *= fAbs;
                f8 *= fAbs;
                f9 *= fAbs;
                f10 *= fAbs;
            }
            a aVar = this.B;
            int iRound = (int) Math.round(Math.hypot(f7, f8));
            float f11 = f9 * aVar.f32099a;
            float f12 = f10 * aVar.f32100b;
            int iRound2 = Math.round(f11);
            int iRound3 = Math.round(f12);
            int iA = aVar.a(iRound, Integer.MAX_VALUE);
            aVar.f32102d = iRound == 0 ? 0.0f : (iA * f7) / iRound;
            aVar.f32103e = iRound == 0 ? 0.0f : (iA * f8) / iRound;
            aVar.f32104f = aVar.a(iRound2, (int) (aVar.f32099a * 4.0f)) / aVar.f32099a;
            aVar.f32105g = aVar.a(iRound3, Integer.MAX_VALUE) / aVar.f32100b;
            int iAbs = Math.abs(iRound2);
            int iAbs2 = Math.abs(iRound3);
            int iD = com.google.android.libraries.navigation.internal.za.i.d(iRound, iAbs, iAbs2);
            if (iD == iRound) {
                aVar.f32106h = aVar.a(iRound, Integer.MAX_VALUE);
            } else if (iD == iAbs) {
                aVar.f32106h = aVar.a(iAbs, (int) (aVar.f32099a * 4.0f));
            } else {
                aVar.f32106h = aVar.a(iAbs2, Integer.MAX_VALUE);
            }
            aVar.f32107i = 0;
            Arrays.fill(this.f32133v, 0.0f);
        } catch (Throwable th) {
            throw th;
        }
    }
}
