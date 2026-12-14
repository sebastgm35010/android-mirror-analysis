package com.google.android.libraries.navigation.internal.aaf;

/* JADX INFO: loaded from: classes4.dex */
public final class ge extends com.google.android.libraries.navigation.internal.lq.ce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hw f6792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gd f6793b;

    public ge(hw hwVar, gd gdVar) {
        this.f6793b = gdVar;
        this.f6792a = hwVar;
    }

    public final String toString() {
        try {
            return String.valueOf(this.f6793b);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }
}
