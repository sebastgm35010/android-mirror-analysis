package com.google.android.libraries.navigation.internal.aah;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static int a(double d7) {
        return (int) Math.round(Math.log(Math.tan((Math.toRadians(d7) * 0.5d) + 0.7853981633974483d)) * 1.708913188941079E8d);
    }

    public static int b(double d7) {
        return (int) Math.round(Math.toRadians(d7) * 1.708913188941079E8d);
    }
}
