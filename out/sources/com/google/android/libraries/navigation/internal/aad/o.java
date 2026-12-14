package com.google.android.libraries.navigation.internal.aad;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f6116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f6117b = 0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    static {
        byte b7;
        String strB = com.google.android.libraries.navigation.internal.ya.c.b(y.f6126b.a("debug.mapview.logs", "NOTHING"));
        int i7 = 2;
        switch (strB.hashCode()) {
            case -1938386595:
                if (!strB.equals("PERTAG")) {
                    b7 = -1;
                } else {
                    b7 = 7;
                }
                break;
            case -1447660627:
                if (!strB.equals("NOTHING")) {
                    b7 = -1;
                } else {
                    b7 = 1;
                }
                break;
            case 64897:
                if (!strB.equals("ALL")) {
                    b7 = -1;
                } else {
                    b7 = 0;
                }
                break;
            case 2251950:
                if (!strB.equals("INFO")) {
                    b7 = -1;
                } else {
                    b7 = 4;
                }
                break;
            case 2656902:
                if (!strB.equals("WARN")) {
                    b7 = -1;
                } else {
                    b7 = 5;
                }
                break;
            case 64921139:
                if (!strB.equals("DEBUG")) {
                    b7 = -1;
                } else {
                    b7 = 3;
                }
                break;
            case 66247144:
                if (!strB.equals("ERROR")) {
                    b7 = -1;
                } else {
                    b7 = 6;
                }
                break;
            case 1069090146:
                if (!strB.equals("VERBOSE")) {
                    b7 = -1;
                } else {
                    b7 = 2;
                }
                break;
            default:
                b7 = -1;
                break;
        }
        switch (b7) {
            case 0:
                i7 = 1;
                break;
            case 1:
            default:
                i7 = 0;
                break;
            case 2:
                break;
            case 3:
                i7 = 3;
                break;
            case 4:
                i7 = 4;
                break;
            case 5:
                i7 = 5;
                break;
            case 6:
                i7 = 6;
                break;
            case 7:
                i7 = 7;
                break;
        }
        f6116a = i7;
    }
}
