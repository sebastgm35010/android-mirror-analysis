package com.google.android.libraries.navigation.internal.bg;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f20464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f20465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f20466d;

    @Override // com.google.android.libraries.navigation.internal.bg.e
    public final g a() {
        f fVar;
        if (this.f20464b != 15 || (fVar = this.f20465c) == null) {
            throw new IllegalStateException();
        }
        return new b(fVar, false, null, null, null, false, null);
    }

    @Override // com.google.android.libraries.navigation.internal.bg.e
    public final void b() {
        this.f20464b = (byte) (this.f20464b | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.bg.e
    public final void c(f fVar) {
        Objects.requireNonNull(fVar);
        this.f20465c = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bg.e
    public final void d(boolean z6) {
        this.f20466d = false;
        this.f20464b = (byte) (this.f20464b | 4);
    }
}
