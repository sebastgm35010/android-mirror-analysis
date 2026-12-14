package com.google.android.libraries.navigation.internal.aer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f18355a = new b("internal:health-checking-config");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final an f18356b = new an();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f18357c = new b("internal:has-health-check-producer-listener");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f18358d = new b("io.grpc.IS_PETIOLE_POLICY");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18359e;

    public cl a(av avVar) {
        throw null;
    }

    public abstract void b(cl clVar);

    public void c(av avVar) {
        int i7 = this.f18359e;
        this.f18359e = i7 + 1;
        if (i7 == 0) {
            a(avVar);
        }
        this.f18359e = 0;
    }

    public void d() {
    }

    public abstract void e();
}
