package com.umeng.analytics.pro;

import com.google.common.primitives.UnsignedBytes;

/* JADX INFO: loaded from: classes7.dex */
public class cs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f46260a = Integer.MAX_VALUE;

    public static void a(int i7) {
        f46260a = i7;
    }

    public static void a(cp cpVar, byte b7) throws bw {
        a(cpVar, b7, f46260a);
    }

    public static void a(cp cpVar, byte b7, int i7) throws bw {
        if (i7 > 0) {
            int i8 = 0;
            switch (b7) {
                case 2:
                    cpVar.t();
                    return;
                case 3:
                    cpVar.u();
                    return;
                case 4:
                    cpVar.y();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    cpVar.v();
                    return;
                case 8:
                    cpVar.w();
                    return;
                case 10:
                    cpVar.x();
                    return;
                case 11:
                    cpVar.A();
                    return;
                case 12:
                    cpVar.j();
                    while (true) {
                        byte b8 = cpVar.l().f46237b;
                        if (b8 == 0) {
                            cpVar.k();
                            return;
                        } else {
                            a(cpVar, b8, i7 - 1);
                            cpVar.m();
                        }
                    }
                    break;
                case 13:
                    cm cmVarN = cpVar.n();
                    while (i8 < cmVarN.f46243c) {
                        int i9 = i7 - 1;
                        a(cpVar, cmVarN.f46241a, i9);
                        a(cpVar, cmVarN.f46242b, i9);
                        i8++;
                    }
                    cpVar.o();
                    return;
                case 14:
                    ct ctVarR = cpVar.r();
                    while (i8 < ctVarR.f46262b) {
                        a(cpVar, ctVarR.f46261a, i7 - 1);
                        i8++;
                    }
                    cpVar.s();
                    return;
                case 15:
                    cl clVarP = cpVar.p();
                    while (i8 < clVarP.f46240b) {
                        a(cpVar, clVarP.f46239a, i7 - 1);
                        i8++;
                    }
                    cpVar.q();
                    return;
            }
        } else {
            throw new bw("Maximum skip depth exceeded");
        }
    }

    public static cr a(byte[] bArr, cr crVar) {
        if (bArr[0] > 16) {
            return new cj.a();
        }
        return (bArr.length <= 1 || (bArr[1] & UnsignedBytes.MAX_POWER_OF_TWO) == 0) ? crVar : new cj.a();
    }
}
