package com.google.android.libraries.navigation.internal.ro;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class bx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f34374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f34375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f34376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f34377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f34378f;

    public bx(String str, String str2, long j7, long j8, long j9, String str3) {
        this.f34373a = str;
        this.f34377e = str2;
        this.f34374b = j7;
        this.f34375c = j8;
        this.f34376d = j9;
        this.f34378f = str3;
    }

    public final by a() {
        return new by(this.f34373a, this.f34377e);
    }

    public final File b() {
        String strValueOf = String.valueOf(Long.toHexString(this.f34374b));
        return new File(this.f34378f, String.valueOf(this.f34373a).concat(strValueOf));
    }

    public final String toString() {
        return this.f34373a + ":" + this.f34377e + ":" + Long.toHexString(this.f34374b) + ":" + Long.toHexString(this.f34375c) + ":" + Long.toHexString(this.f34376d);
    }
}
