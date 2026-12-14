package com.google.android.libraries.navigation.internal.ael;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements f, com.google.android.libraries.navigation.internal.aei.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f18182b = new g(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18183a;

    private g(Object obj) {
        this.f18183a = obj;
    }

    public static f b(Object obj) {
        j.c(obj, "instance cannot be null");
        return new g(obj);
    }

    public static f c(Object obj) {
        return obj == null ? f18182b : new g(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final Object a() {
        return this.f18183a;
    }
}
