package com.google.android.libraries.navigation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public class TimeAndDistance {
    public static final int DELAY_HEAVY = 1;
    public static final int DELAY_LIGHT = 3;
    public static final int DELAY_MEDIUM = 2;
    public static final int DELAY_NODATA = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5709c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DelaySeverity {
    }

    public TimeAndDistance(int i7, int i8) {
        this(i7, i8, 0);
    }

    public int getDelaySeverity() {
        try {
            return this.f5709c;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public int getMeters() {
        try {
            return this.f5708b;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public int getSeconds() {
        try {
            return this.f5707a;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public TimeAndDistance(int i7, int i8, int i9) {
        try {
            this.f5707a = i7;
            this.f5708b = i8;
            this.f5709c = i9;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public TimeAndDistance(com.google.android.libraries.navigation.internal.rl.j jVar) {
        this(jVar.f34132a, jVar.f34133b, jVar.f34134c);
    }
}
