package com.google.android.libraries.navigation.internal.wu;

import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.adh.di;
import com.google.android.libraries.navigation.internal.adh.dr;
import com.google.android.libraries.navigation.internal.adh.ee;
import com.google.android.libraries.navigation.internal.yc.gf;
import com.google.android.libraries.navigation.internal.yc.lc;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
final class bi implements com.google.android.libraries.navigation.internal.wz.e {
    @Override // com.google.android.libraries.navigation.internal.wz.e
    public final /* bridge */ /* synthetic */ Object a(com.google.android.libraries.navigation.internal.wz.d dVar) throws IOException {
        long j7;
        String strX;
        com.google.android.libraries.navigation.internal.wt.f fVar;
        InputStream inputStreamB = com.google.android.libraries.navigation.internal.xf.c.b(dVar);
        try {
            com.google.android.libraries.navigation.internal.adh.ac acVarJ = com.google.android.libraries.navigation.internal.adh.ac.J(inputStreamB);
            com.google.android.libraries.navigation.internal.wt.k kVar = com.google.android.libraries.navigation.internal.wt.k.f38927a;
            int iK = acVarJ.k();
            if (iK > 1) {
                throw new cc("Unsupported version: " + iK + ". Current version is: 1");
            }
            acVarJ.k();
            int iE = acVarJ.e(acVarJ.n());
            com.google.android.libraries.navigation.internal.adh.ar arVarB = com.google.android.libraries.navigation.internal.adh.ar.b();
            com.google.android.libraries.navigation.internal.adh.bi biVarU = com.google.android.libraries.navigation.internal.wt.c.f38902a.u();
            try {
                try {
                    try {
                        try {
                            dr drVarB = di.f15213a.b(biVarU);
                            drVarB.h(biVarU, com.google.android.libraries.navigation.internal.adh.ad.p(acVarJ), arVarB);
                            drVarB.f(biVarU);
                            com.google.android.libraries.navigation.internal.adh.bi.I(biVarU);
                            com.google.android.libraries.navigation.internal.wt.c cVar = (com.google.android.libraries.navigation.internal.wt.c) biVarU;
                            acVarJ.A(iE);
                            byte[] bArrF = acVarJ.F();
                            com.google.android.libraries.navigation.internal.wt.e eVar = new com.google.android.libraries.navigation.internal.wt.e();
                            try {
                                eVar.f38911a.setInput(bArrF);
                                try {
                                    com.google.android.libraries.navigation.internal.adh.ac acVarJ2 = com.google.android.libraries.navigation.internal.adh.ac.J(new com.google.android.libraries.navigation.internal.wt.d(eVar));
                                    int iJ = acVarJ2.j();
                                    if (iJ < 0) {
                                        throw new cc("Negative number of flags");
                                    }
                                    gf gfVar = new gf(lc.f40119a);
                                    long j8 = 0;
                                    for (int i7 = 0; i7 < iJ; i7++) {
                                        long jR = acVarJ2.r();
                                        int i8 = (int) jR;
                                        long j9 = jR >>> 3;
                                        if (j9 == 0) {
                                            j7 = 0;
                                            strX = acVarJ2.x();
                                        } else {
                                            long j10 = j9 + j8;
                                            if (j10 > 2305843009213693951L) {
                                                throw new cc("Flag name larger than max size");
                                            }
                                            j7 = j10;
                                            strX = null;
                                        }
                                        int i9 = i8 & 7;
                                        if (i9 == 0 || i9 == 1) {
                                            fVar = new com.google.android.libraries.navigation.internal.wt.f(j7, strX, i9, 0L, null);
                                        } else if (i9 == 2) {
                                            fVar = new com.google.android.libraries.navigation.internal.wt.f(j7, strX, i9, acVarJ2.r(), null);
                                        } else if (i9 == 3) {
                                            fVar = new com.google.android.libraries.navigation.internal.wt.f(j7, strX, i9, Double.doubleToRawLongBits(acVarJ2.b()), null);
                                        } else if (i9 == 4) {
                                            fVar = new com.google.android.libraries.navigation.internal.wt.f(j7, strX, i9, 0L, acVarJ2.x());
                                        } else {
                                            if (i9 != 5) {
                                                throw new cc(com.google.android.libraries.navigation.internal.b.b.b(i9, "Unrecognized flag type "));
                                            }
                                            fVar = new com.google.android.libraries.navigation.internal.wt.f(j7, strX, i9, 0L, acVarJ2.F());
                                        }
                                        long j11 = fVar.f38912a;
                                        if (j11 != 0) {
                                            j8 = j11;
                                        }
                                        gfVar.n(fVar);
                                    }
                                    com.google.android.libraries.navigation.internal.wt.g gVar = new com.google.android.libraries.navigation.internal.wt.g(gfVar.i());
                                    eVar.f38911a.reset();
                                    eVar.close();
                                    com.google.android.libraries.navigation.internal.wt.k kVar2 = new com.google.android.libraries.navigation.internal.wt.k(gVar, cVar);
                                    if (inputStreamB != null) {
                                        inputStreamB.close();
                                    }
                                    return kVar2;
                                } catch (Throwable th) {
                                    eVar.f38911a.reset();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                try {
                                    eVar.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } catch (IOException e7) {
                            if (e7.getCause() instanceof cc) {
                                throw ((cc) e7.getCause());
                            }
                            throw new cc(e7);
                        }
                    } catch (RuntimeException e8) {
                        if (e8.getCause() instanceof cc) {
                            throw ((cc) e8.getCause());
                        }
                        throw e8;
                    }
                } catch (cc e9) {
                    if (e9.f15145a) {
                        throw new cc(e9);
                    }
                    throw e9;
                }
            } catch (ee e10) {
                throw e10.a();
            }
        } catch (Throwable th4) {
            if (inputStreamB == null) {
                throw th4;
            }
            try {
                inputStreamB.close();
                throw th4;
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
                throw th4;
            }
        }
    }
}
