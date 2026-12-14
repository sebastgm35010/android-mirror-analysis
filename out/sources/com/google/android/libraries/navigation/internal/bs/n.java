package com.google.android.libraries.navigation.internal.bs;

/* JADX INFO: loaded from: classes4.dex */
final class n extends bu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ya.br f21132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f21133f;

    @Override // com.google.android.libraries.navigation.internal.bs.bu
    public final void a(int i7) {
        this.f21129b = i7;
        this.f21133f = (byte) (this.f21133f | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bu
    public final void b(boolean z6) {
        this.f21130c = z6;
        this.f21133f = (byte) (this.f21133f | 4);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bu
    public final void c(boolean z6) {
        this.f21131d = z6;
        this.f21133f = (byte) (this.f21133f | 8);
    }
}
