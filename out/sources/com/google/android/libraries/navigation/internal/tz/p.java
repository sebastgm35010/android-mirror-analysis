package com.google.android.libraries.navigation.internal.tz;

import com.google.android.libraries.navigation.internal.mk.at;
import com.google.android.libraries.navigation.internal.mk.cs;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements com.google.android.libraries.navigation.internal.ua.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.eg.c f37186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mu.t f37187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f37188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ju.ab f37189d;

    public interface a {
        void a();
    }

    public p(com.google.android.libraries.navigation.internal.eg.c cVar, com.google.android.libraries.navigation.internal.mu.t tVar, a aVar, com.google.android.libraries.navigation.internal.ju.ab abVar, final at atVar) {
        this.f37186a = cVar;
        this.f37187b = tVar;
        this.f37188c = aVar;
        this.f37189d = abVar;
        cVar.c(new com.google.android.libraries.navigation.internal.bq.b() { // from class: com.google.android.libraries.navigation.internal.tz.n
            @Override // com.google.android.libraries.navigation.internal.bq.b
            public final void a(com.google.android.libraries.navigation.internal.mu.ah ahVar) {
                atVar.a(this.f37184a);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.ua.c
    public com.google.android.libraries.navigation.internal.ju.ab a() {
        return this.f37189d;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.c
    public cs.a b() {
        this.f37188c.a();
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.c
    public com.google.android.libraries.navigation.internal.mu.t c() {
        return this.f37187b;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.c
    public com.google.android.libraries.navigation.internal.mu.ah d() {
        return this.f37186a.f23881a;
    }
}
