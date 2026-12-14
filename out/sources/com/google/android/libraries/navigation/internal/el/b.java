package com.google.android.libraries.navigation.internal.el;

import com.google.android.libraries.navigation.internal.di.o;
import com.google.android.libraries.navigation.internal.di.p;
import com.google.android.libraries.navigation.internal.mz.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f23982a;

    public b(c cVar) {
        this.f23982a = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0180  */
    public final void a(p pVar) {
        h hVar;
        o oVar;
        o oVarD = pVar.d();
        i.b();
        c cVar = this.f23982a;
        if (oVarD == null) {
            cVar.f23990g = false;
            cVar.f23989f = false;
        } else {
            h hVar2 = cVar.f23987d;
            long epochMilli = hVar2.f24010d.g().toEpochMilli();
            int i7 = hVar2.f24012f;
            if (i7 == 0 || Math.abs(epochMilli - hVar2.f24009c) >= 120000 || (oVar = hVar2.f24011e) == null || Math.abs(oVarD.f22704b - oVar.f22704b) >= 0.1d || Math.abs(oVarD.f22705c - oVar.f22705c) >= 0.1d) {
                hVar2.f24011e = oVarD;
                hVar2.f24009c = epochMilli;
                double d7 = (((float) oVarD.f22704b) * 6.2831855f) / 360.0f;
                float f7 = ((float) oVarD.f22705c) * 6.2831855f;
                if (d7 <= -3.141592653589793d || d7 >= 3.141592653589793d) {
                    hVar = hVar2;
                    i7 = 2;
                } else {
                    float f8 = f7 / 360.0f;
                    if (f8 < -6.2831855f || f8 > 6.2831855f || epochMilli < 946728000000L) {
                        hVar = hVar2;
                    } else {
                        float f9 = (epochMilli - 946728000000L) / 8.64E7f;
                        float f10 = ((f9 * 6.2831855f) / 365.25638f) + 6.24006f;
                        double d8 = f10;
                        float fSin = f10 + (((float) Math.sin(d8)) * 0.0334196f) + (((float) Math.sin(f10 + f10)) * 3.49066E-4f) + (((float) Math.sin(3.0f * f10)) * 5.236E-6f) + 1.7966f + 3.1415927f;
                        double dAsin = (float) Math.asin(Math.sin(fSin) * ((double) h.f24007a));
                        float fSin2 = (hVar2.f24008b - ((float) (Math.sin(d7) * Math.sin(dAsin)))) / ((float) (Math.cos(d7) * Math.cos(dAsin)));
                        if (fSin2 < 1.0f) {
                            if (fSin2 > -1.0f) {
                                float fAcos = (float) Math.acos(fSin2);
                                float fSin3 = f9 - (((((-f8) / 6.2831855f) + 9.0E-4f) + (((float) Math.sin(d8)) * 0.0053f)) + (((float) Math.sin(fSin + fSin)) * (-0.0069f)));
                                float f11 = (-fAcos) / 6.2831855f;
                                float fRound = fSin3 - Math.round(fSin3);
                                if (fRound < f11 || fRound > fAcos / 6.2831855f) {
                                }
                            }
                            hVar = hVar2;
                        }
                        hVar = hVar2;
                        i7 = 1;
                    }
                    i7 = 2;
                }
                hVar.f24012f = i7;
            }
            boolean z6 = true;
            boolean z7 = i7 == 1;
            if (oVarD.x()) {
                boolean z8 = cVar.f23989f;
                if (z8 || !oVarD.o().d()) {
                    if (cVar.f23989f && oVarD.o().c()) {
                        z6 = false;
                    } else {
                        z6 = z8;
                    }
                }
            } else {
                z6 = false;
            }
            cVar.f23990g = z7;
            cVar.f23989f = z6;
        }
        cVar.b();
    }
}
