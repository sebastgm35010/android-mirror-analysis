package com.google.android.libraries.navigation.internal.wq;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f38897a;

    /* JADX WARN: Illegal instructions before constructor call */
    public g(int i7, String str, Throwable th) {
        String strValueOf;
        if (str != null) {
            strValueOf = i7 + ": " + str;
        } else {
            strValueOf = String.valueOf(i7);
        }
        super(strValueOf, th);
        this.f38897a = i7;
    }
}
