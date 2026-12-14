package com.google.android.libraries.navigation.internal.ku;

/* JADX INFO: loaded from: classes4.dex */
final class ab {
    static int a(int i7) {
        int[] iArrB = b();
        for (int i8 = 0; i8 < 6; i8++) {
            int i9 = iArrB[i8];
            int i10 = i9 - 1;
            if (i9 == 0) {
                throw null;
            }
            if (i10 == i7) {
                return i9;
            }
        }
        return 1;
    }

    public static int[] b() {
        return new int[]{1, 2, 3, 4, 5, 6};
    }
}
