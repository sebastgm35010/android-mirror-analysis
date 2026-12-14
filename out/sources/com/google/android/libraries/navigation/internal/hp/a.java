package com.google.android.libraries.navigation.internal.hp;

import j$.time.Duration;
import j$.time.Instant;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.libraries.navigation.internal.mb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f26024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f26025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f26026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f26027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f26028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Duration f26029f;

    public a(com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f26025b = bVar.b();
        this.f26026c = bVar.e();
        this.f26027d = bVar.a();
        this.f26024a = bVar.c();
        this.f26028e = bVar.d();
        this.f26029f = bVar.f();
    }

    @Override // com.google.android.libraries.navigation.internal.mb.b
    public final long a() {
        return this.f26027d;
    }

    @Override // com.google.android.libraries.navigation.internal.mb.b
    public final /* synthetic */ long b() {
        return com.google.android.libraries.navigation.internal.mb.a.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.mb.b
    public final long c() {
        return this.f26024a;
    }

    @Override // com.google.android.libraries.navigation.internal.mb.b
    public final long d() {
        return this.f26028e;
    }

    @Override // com.google.android.libraries.navigation.internal.mb.b
    public final long e() {
        return this.f26026c;
    }

    @Override // com.google.android.libraries.navigation.internal.mb.b
    public final Duration f() {
        return this.f26029f;
    }

    @Override // com.google.android.libraries.navigation.internal.mb.b
    public final Instant g() {
        return Instant.ofEpochMilli(this.f26025b);
    }
}
