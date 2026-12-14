package com.google.android.libraries.navigation.internal.ge;

import com.google.android.libraries.navigation.internal.ze.as;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class c implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Consumer f24808a;

    public c(Consumer consumer) {
        this.f24808a = consumer;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 493)).p("Failed to get the lazy BasicClearcutController");
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.f24808a.accept((com.google.android.libraries.navigation.internal.kc.a) obj);
    }
}
