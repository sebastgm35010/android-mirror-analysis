package com.google.android.gms.maps.model;

/* JADX INFO: loaded from: classes3.dex */
public final class JointType {
    public static final int BEVEL = 1;
    public static final int DEFAULT = 0;
    public static final int ROUND = 2;

    private JointType() {
    }

    public static boolean a(int i7) {
        return i7 == 0 || i7 == 1 || i7 == 2;
    }
}
