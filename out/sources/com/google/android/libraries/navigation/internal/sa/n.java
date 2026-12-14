package com.google.android.libraries.navigation.internal.sa;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements com.google.android.libraries.navigation.internal.ru.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f35075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.fu.a f35076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f35078d = 0;

    public n(com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.fu.a aVar) {
        this.f35075a = dVar;
        this.f35076b = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ru.a
    public final void a() {
    }

    @Override // com.google.android.libraries.navigation.internal.ru.a
    public final void b() {
        c();
    }

    public final void c() {
        if (this.f35077c) {
            this.f35076b.g();
            this.f35077c = false;
        }
    }

    public final void d(com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.bs.bd bdVar, double d7) {
        this.f35077c = false;
        String strI = this.f35075a.i(com.google.android.libraries.navigation.internal.hi.y.G, "0");
        if ("0".equals(strI)) {
            return;
        }
        float f7 = Float.parseFloat(strI);
        eVar.a(new com.google.android.libraries.navigation.internal.hp.e("Starting simulated drive.", com.google.android.libraries.navigation.internal.hp.d.PARTNERS));
        this.f35076b.d(bdVar, f7, d7);
        this.f35077c = true;
        this.f35078d++;
    }
}
