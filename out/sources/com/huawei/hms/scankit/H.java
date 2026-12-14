package com.huawei.hms.scankit;

import android.graphics.Rect;
import com.huawei.hms.scankit.p._a;

/* JADX INFO: loaded from: classes5.dex */
public class H {
    public static float a(int i7, int i8, com.huawei.hms.scankit.aiscan.common.z[] zVarArr) {
        float fAbs;
        float fAbs2;
        float f7 = 1.0f;
        if (zVarArr.length < 3) {
            return 1.0f;
        }
        int i9 = 0;
        for (com.huawei.hms.scankit.aiscan.common.z zVar : zVarArr) {
            if (zVar.d()) {
                i9++;
            }
        }
        if (_a.f44290a && !_a.f44291b && i9 < 2) {
            return 1.0f;
        }
        float fB = zVarArr[0].b();
        float fB2 = zVarArr[1].b();
        float fB3 = zVarArr[2].b();
        float fC = zVarArr[0].c();
        float fC2 = zVarArr[1].c();
        float fC3 = zVarArr[2].c();
        com.huawei.hms.scankit.aiscan.common.z zVarA = a(fB, fC, fB2, fC2, fB3, fC3);
        float fB4 = zVarA.b();
        float fC4 = zVarA.c();
        float fMax = Math.max(Math.max(Math.max(fB, fB2), fB3), fB4);
        float fMin = Math.min(Math.min(Math.min(fB, fB2), fB3), fB4);
        float fMax2 = Math.max(Math.max(Math.max(fC, fC2), fC3), fC4);
        float fMin2 = Math.min(Math.min(Math.min(fC, fC2), fC3), fC4);
        int iMin = (int) (Math.min(i8, i7) * 0.85f);
        int i10 = (i7 - iMin) / 2;
        int i11 = (i8 - iMin) / 2;
        Rect rect = new Rect(i10, i11, iMin + i10, iMin + i11);
        if (fMin < rect.left && fMin2 < rect.top && fMax > rect.right && fMax2 > rect.bottom) {
            return 1.0f;
        }
        float fAbs3 = Math.abs(fMin2 - rect.top);
        float fAbs4 = Math.abs(fMin - rect.left);
        float fAbs5 = Math.abs(fMax - rect.right);
        float fAbs6 = Math.abs(fMax2 - rect.bottom);
        float f8 = (rect.left + rect.right) / 2.0f;
        float f9 = (rect.top + rect.bottom) / 2.0f;
        float fMin3 = Math.min(Math.min(Math.min(fAbs4, fAbs5), fAbs3), fAbs6);
        if (0.01f > Math.abs(fAbs4 - fMin3)) {
            fAbs = Math.abs(f8 - rect.left) * 1.0f;
            fAbs2 = Math.abs(f8 - fMin);
        } else if (0.01f > Math.abs(fAbs5 - fMin3)) {
            fAbs = Math.abs(f8 - rect.right) * 1.0f;
            fAbs2 = Math.abs(f8 - fMax);
        } else {
            if (0.01f <= Math.abs(fAbs3 - fMin3)) {
                if (0.01f > Math.abs(fAbs6 - fMin3)) {
                    fAbs = Math.abs(f9 - rect.bottom) * 1.0f;
                    fAbs2 = Math.abs(f9 - fMax2);
                }
                return Math.min(f7, 2.0f) * 0.9f;
            }
            fAbs = Math.abs(f9 - rect.top) * 1.0f;
            fAbs2 = Math.abs(f9 - fMin2);
        }
        f7 = fAbs / fAbs2;
        return Math.min(f7, 2.0f) * 0.9f;
    }

    public static float b(int i7, int i8, com.huawei.hms.scankit.aiscan.common.z[] zVarArr) {
        float fAbs;
        float fAbs2;
        float f7 = 1.0f;
        if (zVarArr.length < 3) {
            return 1.0f;
        }
        float fB = zVarArr[0].b();
        float fB2 = zVarArr[1].b();
        float fB3 = zVarArr[2].b();
        float fC = zVarArr[0].c();
        float fC2 = zVarArr[1].c();
        float fC3 = zVarArr[2].c();
        float fMax = Math.max(Math.max(fB, fB2), fB3);
        float fMin = Math.min(Math.min(fB, fB2), fB3);
        float fMax2 = Math.max(Math.max(fC, fC2), fC3);
        float fMin2 = Math.min(Math.min(fC, fC2), fC3);
        int iMin = (int) (Math.min(i8, i7) * 0.1f);
        Rect rect = new Rect(iMin, iMin, i7 - iMin, i8 - iMin);
        if (fMin < rect.left && fMin2 < rect.top && fMax > rect.right && fMax2 > rect.bottom) {
            return 1.0f;
        }
        float fAbs3 = Math.abs(fMax - rect.right);
        float fAbs4 = Math.abs(fMax2 - rect.bottom);
        float fAbs5 = Math.abs(fMin2 - rect.top);
        float fAbs6 = Math.abs(fMin - rect.left);
        float f8 = (rect.left + rect.right) / 2.0f;
        float f9 = (rect.top + rect.bottom) / 2.0f;
        float fMin3 = Math.min(Math.min(Math.min(fAbs6, fAbs3), fAbs5), fAbs4);
        if (0.01f > Math.abs(fAbs6 - fMin3)) {
            fAbs = Math.abs(f8 - rect.left);
            fAbs2 = Math.abs(f8 - fMin);
        } else if (0.01f > Math.abs(fAbs3 - fMin3)) {
            fAbs = Math.abs(f8 - rect.right);
            fAbs2 = Math.abs(f8 - fMax);
        } else {
            if (0.01f <= Math.abs(fAbs5 - fMin3)) {
                if (0.01f > Math.abs(fAbs4 - fMin3)) {
                    fAbs = Math.abs(f9 - rect.bottom);
                    fAbs2 = Math.abs(f9 - fMax2);
                }
                return Math.min(f7, 2.0f) * 0.9f;
            }
            fAbs = Math.abs(f9 - rect.top);
            fAbs2 = Math.abs(f9 - fMin2);
        }
        f7 = fAbs / fAbs2;
        return Math.min(f7, 2.0f) * 0.9f;
    }

    private static com.huawei.hms.scankit.aiscan.common.z a(float f7, float f8, float f9, float f10, float f11, float f12) {
        return new com.huawei.hms.scankit.aiscan.common.z((f7 + f11) - f9, (f8 + f12) - f10);
    }
}
