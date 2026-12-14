package com.google.android.libraries.navigation.internal.rm;

import com.google.android.libraries.navigation.internal.yu.bp;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f34147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ j f34148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f34149c = -1;

    public e(j jVar, String str) {
        this.f34147a = str;
        this.f34148b = jVar;
    }

    public final synchronized void a() {
        if (this.f34149c >= 0) {
            j jVar = this.f34148b;
            jVar.B(this.f34147a, bp.f41085b, jVar.f34158c.c() - this.f34149c, null);
        }
    }

    public final synchronized void b() {
        this.f34149c = this.f34148b.f34158c.c();
    }
}
