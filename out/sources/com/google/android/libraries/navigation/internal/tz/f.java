package com.google.android.libraries.navigation.internal.tz;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.ua.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mu.t f37138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f37139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f37140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ju.ab f37141d;

    public f(com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.mu.t tVar, String str, com.google.android.libraries.navigation.internal.mu.ah ahVar, boolean z6, boolean z7) {
        this.f37138a = tVar;
        this.f37139b = str;
        this.f37140c = true;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.b
    public com.google.android.libraries.navigation.internal.ju.ab a() {
        return this.f37141d;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.b
    public com.google.android.libraries.navigation.internal.mu.t b() {
        return this.f37138a;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.b
    public com.google.android.libraries.navigation.internal.mu.x c() {
        return new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.r(), com.google.android.libraries.navigation.internal.y.a.a());
    }

    @Override // com.google.android.libraries.navigation.internal.ua.b
    public com.google.android.libraries.navigation.internal.mu.x d() {
        return new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.k(), com.google.android.libraries.navigation.internal.y.a.h());
    }

    @Override // com.google.android.libraries.navigation.internal.ua.b
    public com.google.android.libraries.navigation.internal.mu.x e() {
        return new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.n(), com.google.android.libraries.navigation.internal.y.a.h());
    }

    @Override // com.google.android.libraries.navigation.internal.ua.b
    public com.google.android.libraries.navigation.internal.mu.ah f() {
        return com.google.android.libraries.navigation.internal.mu.ai.c();
    }

    @Override // com.google.android.libraries.navigation.internal.ua.b
    public Boolean g() {
        return Boolean.valueOf(this.f37140c);
    }

    @Override // com.google.android.libraries.navigation.internal.ua.b
    public Boolean h() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.b
    public Boolean i() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.b
    public String j() {
        return this.f37139b;
    }

    public void k(com.google.android.libraries.navigation.internal.ju.ab abVar) {
        this.f37141d = abVar;
    }

    public f(com.google.android.libraries.navigation.internal.gk.d dVar, int i7, String str, com.google.android.libraries.navigation.internal.mu.ah ahVar, boolean z6, boolean z7) {
        this(dVar, com.google.android.libraries.navigation.internal.mu.j.m(i7), str, (com.google.android.libraries.navigation.internal.mu.ah) null, true, z7);
    }
}
