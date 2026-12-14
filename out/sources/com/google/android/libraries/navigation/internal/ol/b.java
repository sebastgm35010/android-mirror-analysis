package com.google.android.libraries.navigation.internal.ol;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static /* synthetic */ String a(int i7) {
        if (i7 == 1) {
            return "TARGET_POINT";
        }
        if (i7 == 2) {
            return "ZOOM";
        }
        if (i7 != 3) {
            return i7 != 4 ? "LOOK_AHEAD" : "BEARING";
        }
        return "TILT";
    }

    public static int[] b() {
        return new int[]{1, 2, 3, 4, 5};
    }
}
