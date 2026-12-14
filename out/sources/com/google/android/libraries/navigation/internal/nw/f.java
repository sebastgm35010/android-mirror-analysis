package com.google.android.libraries.navigation.internal.nw;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final float f29667a = (float) Math.sqrt(2.0d);

    public static void a(float f7, float f8, float f9, com.google.android.libraries.navigation.internal.ace.b bVar, float[] fArr) {
        switch (bVar) {
            case CENTER:
                fArr[0] = f7;
                fArr[1] = f8;
                break;
            case LEFT:
                fArr[0] = f7 - f9;
                fArr[1] = f8;
                break;
            case RIGHT:
                fArr[0] = f7 + f9;
                fArr[1] = f8;
                break;
            case TOP:
                fArr[0] = f7;
                fArr[1] = f8 - f9;
                break;
            case TOP_LEFT:
                float f10 = f9 / f29667a;
                fArr[0] = f7 - f10;
                fArr[1] = f8 - f10;
                break;
            case TOP_RIGHT:
                float f11 = f9 / f29667a;
                fArr[0] = f7 + f11;
                fArr[1] = f8 - f11;
                break;
            case BOTTOM:
                fArr[0] = f7;
                fArr[1] = f8 + f9;
                break;
            case BOTTOM_LEFT:
                float f12 = f9 / f29667a;
                fArr[0] = f7 - f12;
                fArr[1] = f8 + f12;
                break;
            case BOTTOM_RIGHT:
                float f13 = f9 / f29667a;
                fArr[0] = f7 + f13;
                fArr[1] = f8 + f13;
                break;
        }
    }
}
