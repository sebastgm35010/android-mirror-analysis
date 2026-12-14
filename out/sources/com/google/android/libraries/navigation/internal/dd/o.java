package com.google.android.libraries.navigation.internal.dd;

/* JADX INFO: loaded from: classes4.dex */
public final class o {
    public static int a(int i7) {
        if (i7 == Integer.MAX_VALUE) {
            return -1;
        }
        if (i7 < 0) {
            return 0;
        }
        if (i7 <= 15) {
            return 4;
        }
        if (i7 <= 30) {
            return 3;
        }
        if (i7 <= 45) {
            return 2;
        }
        return i7 <= 60 ? 1 : 0;
    }
}
