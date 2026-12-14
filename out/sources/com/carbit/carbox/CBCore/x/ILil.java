package com.carbit.carbox.CBCore.x;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ILil {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static int m669O8oO888(Object[] objArr, Class<?> cls) {
        if (!m671O8oO888(objArr)) {
            int i7 = -1;
            for (Object obj : objArr) {
                i7++;
                if (obj != null && cls == obj.getClass()) {
                    return i7;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static int m674Ooo(Object[] objArr, Class<?> cls) {
        if (m671O8oO888(objArr)) {
            return -1;
        }
        for (int length = objArr.length; length > 0; length--) {
            int i7 = length - 1;
            Object obj = objArr[i7];
            if (obj != null && obj.getClass() == cls) {
                return i7;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static int m670O8oO888(Object[] objArr, Class<?> cls, int i7) {
        if (objArr == null) {
            return -1;
        }
        while (i7 < objArr.length) {
            if (cls.isInstance(objArr[i7])) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static <T> boolean m671O8oO888(T[] tArr) {
        return tArr == null || tArr.length == 0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static int[] m672O8oO888(Integer[] numArr) {
        int[] iArr = new int[numArr.length];
        for (int i7 = 0; i7 < numArr.length; i7++) {
            iArr[i7] = numArr[i7].intValue();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static <T> T[] m673O8oO888(T[] tArr, int i7) {
        if (tArr == null || i7 == 0) {
            return null;
        }
        return tArr.length == i7 ? tArr : (T[]) Arrays.copyOf(tArr, i7);
    }
}
