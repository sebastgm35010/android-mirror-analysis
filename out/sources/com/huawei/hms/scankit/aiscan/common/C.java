package com.huawei.hms.scankit.aiscan.common;

import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static float f43673a = 2.51f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static float f43674b = 0.03f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static float f43675c = 2.43f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static float f43676d = 0.59f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static float f43677e = 0.14f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static HashMap<Integer, Integer> f43678f = new HashMap<>(255);

    private static int a(int i7, float f7) {
        if (f43678f.containsKey(Integer.valueOf(i7))) {
            return f43678f.get(Integer.valueOf(i7)).intValue();
        }
        float f8 = i7 / f7;
        int i8 = (int) ((f7 * (((f43673a * f8) + f43674b) * f8)) / ((f8 * ((f43675c * f8) + f43676d)) + f43677e));
        f43678f.put(Integer.valueOf(i7), Integer.valueOf(i8));
        return i8;
    }

    private static int b(m mVar) {
        byte[] bArrB = mVar.b();
        if (bArrB == null) {
            return 1;
        }
        int iC = mVar.c();
        int iA = mVar.a();
        long j7 = 0;
        for (int i7 = iA / 4; i7 < (iA * 3) / 4; i7++) {
            for (int i8 = iC / 4; i8 < (iC * 3) / 4; i8++) {
                j7 += (long) (bArrB[(i7 * iC) + i8] & 255);
            }
        }
        return (int) ((j7 / ((long) bArrB.length)) * 4);
    }

    public static m a(m mVar) {
        int iB = b(mVar);
        int iC = mVar.c();
        int iA = mVar.a();
        byte[] bArrB = mVar.b();
        byte[] bArr = new byte[iA * iC];
        for (int i7 = 0; i7 < iA; i7++) {
            for (int i8 = 0; i8 < iC; i8++) {
                int i9 = (i7 * iC) + i8;
                bArr[i9] = (byte) (a(bArrB[i9] & 255, iB) & 255);
            }
        }
        f43678f = new HashMap<>(255);
        return new r(bArr, iC, iA, 0, 0, iC, iA, false);
    }
}
