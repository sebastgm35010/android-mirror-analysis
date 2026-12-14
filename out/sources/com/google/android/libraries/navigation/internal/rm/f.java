package com.google.android.libraries.navigation.internal.rm;

import com.google.android.libraries.navigation.internal.yu.bp;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f34150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ j f34151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f34152c = -1;

    public f(j jVar, String str) {
        this.f34150a = str;
        this.f34151b = jVar;
    }

    public final synchronized void a() {
        if (this.f34152c >= 0) {
            j jVar = this.f34151b;
            jVar.B(this.f34150a, bp.f41086c, jVar.f34158c.c() - this.f34152c, null);
        }
    }

    public final synchronized void b() {
        this.f34152c = this.f34151b.f34158c.c();
    }
}
