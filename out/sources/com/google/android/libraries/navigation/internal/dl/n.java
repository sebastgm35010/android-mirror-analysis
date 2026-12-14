package com.google.android.libraries.navigation.internal.dl;

import com.google.android.libraries.navigation.internal.io.ap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f22814e;

    public n(int i7, Class cls, i iVar, ap apVar) {
        super(cls, iVar, apVar);
        this.f22814e = i7;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009b  */
    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        float degrees;
        float f7;
        long j7;
        int i7 = this.f22814e;
        if (i7 == 0) {
            i.c();
            return;
        }
        if (i7 == 1) {
            ((i) this.f26733b).a((com.google.android.libraries.navigation.internal.rv.a) aVar);
            return;
        }
        if (i7 != 2) {
            ((i) this.f26733b).b((com.google.android.libraries.navigation.internal.df.c) aVar);
            return;
        }
        com.google.android.libraries.navigation.internal.df.a aVar2 = (com.google.android.libraries.navigation.internal.df.a) aVar;
        com.google.android.libraries.navigation.internal.dd.p pVar = ((i) this.f26733b).f22796a.f22803d;
        v vVar = (v) pVar;
        if (vVar.f22852r.f16516k) {
            synchronized (vVar.f22841g) {
                try {
                    if (((v) pVar).f22854t != null) {
                        long jC = ((v) pVar).f22842h.f22863b.c();
                        b bVar = ((v) pVar).f22854t;
                        com.google.android.libraries.navigation.internal.di.o oVarA = ((v) pVar).f22842h.a();
                        if (oVarA != null) {
                            float fMax = (Math.max(0L, jC - oVarA.k()) * 1.5f) / TimeUnit.SECONDS.toMillis(1L);
                            if (fMax < 15.0f && oVarA.u() && oVarA.y()) {
                                float f8 = oVarA.f22708f;
                                if (f8 > 0.0f) {
                                    f7 = oVarA.f();
                                    degrees = ((float) Math.toDegrees(1.0d / ((double) f8))) + fMax;
                                    j7 = jC;
                                } else {
                                    degrees = Float.MAX_VALUE;
                                    f7 = -1.0f;
                                    j7 = Long.MIN_VALUE;
                                }
                            } else {
                                degrees = Float.MAX_VALUE;
                                f7 = -1.0f;
                                j7 = Long.MIN_VALUE;
                            }
                        } else {
                            degrees = Float.MAX_VALUE;
                            f7 = -1.0f;
                            j7 = Long.MIN_VALUE;
                        }
                        if (aVar2 != null && aVar2.f() != Float.MAX_VALUE && aVar2.g() != 0.0f) {
                            long j8 = j7;
                            long j9 = bVar.f22778d;
                            if (j9 == Long.MIN_VALUE || jC - j9 > 5000) {
                                bVar.f22778d = jC;
                            }
                            if (aVar2.k() && aVar2.f() <= 15.0f) {
                                bVar.f22775a = b.a(bVar.f22775a, aVar2.d(), 0.9f);
                                bVar.f22776b = aVar2.f();
                                bVar.f22777c = jC;
                            } else if (degrees <= 15.0f) {
                                bVar.f22775a = b.a(bVar.f22775a, f7 + (((-aVar2.g()) * (jC - j8)) / 1000.0f), 0.9f);
                                bVar.f22776b = degrees;
                                bVar.f22777c = jC;
                            } else if (bVar.f22775a != -1.0f && bVar.f22776b != Float.MAX_VALUE) {
                                if (Math.abs(aVar2.g()) > 100.0f) {
                                    bVar.f22775a = -1.0f;
                                    bVar.f22776b = Float.MAX_VALUE;
                                    bVar.f22777c = Long.MIN_VALUE;
                                } else {
                                    float f9 = -aVar2.g();
                                    float f10 = jC - bVar.f22777c;
                                    float f11 = bVar.f22775a;
                                    bVar.f22775a = b.a(f11, ((f9 * f10) / 1000.0f) + f11, 0.1f);
                                    bVar.f22776b += f10 * 2.5E-4f;
                                    bVar.f22777c = jC;
                                }
                            }
                        } else if (degrees <= 15.0f) {
                            bVar.f22775a = b.a(bVar.f22775a, f7, 0.9f);
                            bVar.f22776b = degrees;
                            bVar.f22777c = jC;
                        } else {
                            bVar.f22775a = -1.0f;
                            bVar.f22776b = Float.MAX_VALUE;
                            bVar.f22777c = Long.MIN_VALUE;
                        }
                        w wVar = ((v) pVar).f22842h;
                        b bVar2 = ((v) pVar).f22854t;
                        float f12 = bVar2.f22775a;
                        float f13 = bVar2.f22776b;
                        wVar.f22869h = f12;
                        wVar.f22870i = f13;
                        wVar.c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
