package com.google.android.libraries.navigation.internal.ro;

import android.os.Vibrator;

/* JADX INFO: loaded from: classes4.dex */
public final class es implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Vibrator f34588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f34589b;

    public es(Vibrator vibrator, long[] jArr) {
        this.f34588a = vibrator;
        this.f34589b = jArr;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final long a() {
        return -1L;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final void b() {
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final void c(a aVar) {
        if (aVar != null) {
            aVar.b(this);
        }
        this.f34588a.vibrate(this.f34589b, -1);
        if (aVar != null) {
            aVar.a(this);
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
