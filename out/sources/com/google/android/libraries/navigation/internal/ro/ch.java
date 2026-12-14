package com.google.android.libraries.navigation.internal.ro;

import android.os.Handler;

/* JADX INFO: loaded from: classes4.dex */
final class ch implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f34411a;

    public ch(long j7) {
        this.f34411a = j7;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final long a() {
        return this.f34411a;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final void b() {
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final void c(final a aVar) {
        if (aVar != null) {
            aVar.b(this);
            new Handler().postDelayed(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.cg
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.a(this.f34409a);
                }
            }, this.f34411a);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final boolean d() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final int e() {
        return b.f34306d;
    }
}
