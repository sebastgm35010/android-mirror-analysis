package com.google.android.libraries.navigation.internal.kd;

/* JADX INFO: loaded from: classes4.dex */
public abstract class aa {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f27322c;

    @Deprecated
    protected aa(String str, x xVar) {
        this.f27321b = str;
        this.f27322c = xVar;
    }

    public abstract Object a(com.google.android.libraries.navigation.internal.kb.n nVar);

    public final String toString() {
        return String.format("%s; FeatureType: %s, Name: %s", getClass().getSimpleName(), this.f27322c, this.f27321b);
    }
}
