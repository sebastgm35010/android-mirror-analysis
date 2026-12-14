package com.google.android.libraries.navigation.internal.yh;

import com.google.android.libraries.navigation.internal.yg.n;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
final class j extends com.google.android.libraries.navigation.internal.yj.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f40400a = new j(com.google.android.libraries.navigation.internal.yj.c.f40433a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f40401b;

    public j(com.google.android.libraries.navigation.internal.yj.a aVar) {
        this.f40401b = new AtomicReference(aVar);
    }

    @Override // com.google.android.libraries.navigation.internal.yj.a
    public final n a() {
        return ((com.google.android.libraries.navigation.internal.yj.a) this.f40401b.get()).a();
    }

    @Override // com.google.android.libraries.navigation.internal.yj.a
    public final com.google.android.libraries.navigation.internal.yj.l b() {
        return ((com.google.android.libraries.navigation.internal.yj.a) this.f40401b.get()).b();
    }

    @Override // com.google.android.libraries.navigation.internal.yj.a
    public final void c(String str, Level level, boolean z6) {
        ((com.google.android.libraries.navigation.internal.yj.a) this.f40401b.get()).c(str, level, z6);
    }
}
