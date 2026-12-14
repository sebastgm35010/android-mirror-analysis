package com.google.android.libraries.navigation.internal.wu;

/* JADX INFO: loaded from: classes4.dex */
public final class am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ an f38989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final at f38990b;

    public am(an anVar, at atVar) {
        this.f38989a = anVar;
        this.f38990b = atVar;
    }

    public final void a(ac acVar) {
        for (r rVar : this.f38989a.f38993c.values()) {
            if (r.a(acVar.f38967b)) {
                this.f38990b.a();
                return;
            }
        }
    }
}
