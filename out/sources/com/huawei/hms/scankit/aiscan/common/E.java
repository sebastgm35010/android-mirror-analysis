package com.huawei.hms.scankit.aiscan.common;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class E {
    public static List<x> a(List<x> list) {
        for (int i7 = 0; i7 < list.size() - 1; i7++) {
            for (int size = list.size() - 1; size > i7; size--) {
                x xVar = list.get(i7);
                x xVar2 = list.get(size);
                if (xVar.i().equals(xVar2.i()) && a(xVar.h(), xVar2.h()) > 0.5d) {
                    list.remove(size);
                }
            }
        }
        return list;
    }

    public static float a(z[] zVarArr, z[] zVarArr2) {
        float fB = Float.MIN_VALUE;
        float fB2 = Float.MAX_VALUE;
        float fB3 = Float.MIN_VALUE;
        float fC = Float.MIN_VALUE;
        float fB4 = Float.MAX_VALUE;
        float fC2 = Float.MAX_VALUE;
        for (z zVar : zVarArr) {
            if (zVar.b() > fB3) {
                fB3 = zVar.b();
            }
            if (zVar.b() < fB4) {
                fB4 = zVar.b();
            }
            if (zVar.c() > fC) {
                fC = zVar.c();
            }
            if (zVar.c() < fC2) {
                fC2 = zVar.c();
            }
        }
        float fC3 = Float.MIN_VALUE;
        float fC4 = Float.MAX_VALUE;
        for (z zVar2 : zVarArr2) {
            if (zVar2.b() > fB) {
                fB = zVar2.b();
            }
            if (zVar2.b() < fB2) {
                fB2 = zVar2.b();
            }
            if (zVar2.c() > fC3) {
                fC3 = zVar2.c();
            }
            if (zVar2.c() < fC4) {
                fC4 = zVar2.c();
            }
        }
        float f7 = (fB < fB3 ? fB : fB3) - (fB2 > fB4 ? fB2 : fB4);
        float f8 = (fC3 < fC ? fC3 : fC) - (fC4 > fC2 ? fC4 : fC2);
        if (f7 < 0.0f) {
            f7 = 0.0f;
        }
        if (f8 < 0.0f) {
            f8 = 0.0f;
        }
        float f9 = f7 * f8;
        return f9 / ((((fB3 - fB4) * (fC - fC2)) + ((fB - fB2) * (fC3 - fC4))) - f9);
    }
}
