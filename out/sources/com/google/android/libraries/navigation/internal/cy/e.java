package com.google.android.libraries.navigation.internal.cy;

import com.google.android.libraries.navigation.internal.nu.an;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nx.d f22321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public an f22322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nx.d f22323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public an f22324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nx.d f22325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public an f22326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nx.d f22327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public an f22328h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nx.d f22329i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private an f22330j;

    @Override // com.google.android.libraries.navigation.internal.cy.r
    public final r a(an anVar) {
        Objects.requireNonNull(anVar);
        this.f22330j = anVar;
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.r
    public final w b() {
        com.google.android.libraries.navigation.internal.nx.d dVar;
        an anVar;
        com.google.android.libraries.navigation.internal.nx.d dVar2;
        an anVar2 = this.f22330j;
        if (anVar2 == null || (dVar = this.f22321a) == null || (anVar = this.f22322b) == null || (dVar2 = this.f22323c) == null) {
            throw new IllegalStateException();
        }
        return new f(anVar2, dVar, anVar, dVar2, this.f22324d, this.f22325e, this.f22326f, this.f22327g, this.f22328h, this.f22329i);
    }
}
