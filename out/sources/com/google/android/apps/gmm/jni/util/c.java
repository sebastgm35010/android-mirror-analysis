package com.google.android.apps.gmm.jni.util;

import com.google.android.libraries.navigation.UsedByNative;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.aq;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ade.a f2423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2425c;

    @UsedByNative
    public c(String str, int i7, int i8, int i9) {
        super(str);
        this.f2423a = (com.google.android.libraries.navigation.internal.ade.a) an.h(com.google.android.libraries.navigation.internal.ade.a.b(i7)).e(com.google.android.libraries.navigation.internal.ade.a.UNKNOWN);
        this.f2424b = i8;
        this.f2425c = i9;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return c.class.getName() + ": " + aq.b(getMessage()) + " {canonicalCode=" + this.f2423a.name() + ", loggedCode=" + this.f2424b + ", posixErrno=" + this.f2425c + "}";
    }
}
