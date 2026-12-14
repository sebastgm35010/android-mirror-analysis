package com.google.android.libraries.navigation.internal.ps;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ck f32659a = new ck(new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ck f32660b = new ck(new int[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f32661c;

    public ck(int[] iArr) {
        byte[] bArr;
        com.google.android.libraries.navigation.internal.aex.as asVar = new com.google.android.libraries.navigation.internal.aex.as();
        int i7 = 0;
        for (int i8 : iArr) {
            if (i8 >= 0 && i8 <= 127) {
                asVar.c((byte) i8);
            }
        }
        int size = asVar.size();
        if (size == 0) {
            bArr = com.google.android.libraries.navigation.internal.aex.q.f18955a;
        } else {
            byte[] bArr2 = new byte[size];
            com.google.android.libraries.navigation.internal.aex.ak it = asVar.iterator();
            while (size != 0 && it.hasNext()) {
                bArr2[i7] = it.c();
                size--;
                i7++;
            }
            bArr = bArr2;
        }
        this.f32661c = bArr;
        Arrays.sort(bArr);
    }

    public final int a(float f7) {
        if (f7 > 127.0f) {
            return -1;
        }
        int iBinarySearch = Arrays.binarySearch(this.f32661c, (byte) Math.floor(f7));
        if (iBinarySearch >= 0) {
            return this.f32661c[iBinarySearch];
        }
        int i7 = -iBinarySearch;
        if (i7 - 1 != 0) {
            return this.f32661c[i7 - 2];
        }
        return -1;
    }
}
