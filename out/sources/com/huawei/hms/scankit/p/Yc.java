package com.huawei.hms.scankit.p;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class Yc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SecureRandom f44288a = new SecureRandom();

    public static int a(int i7) {
        return f44288a.nextInt(i7);
    }

    public static float a(float f7) {
        return f44288a.nextFloat() * f7;
    }
}
