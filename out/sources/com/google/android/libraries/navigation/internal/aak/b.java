package com.google.android.libraries.navigation.internal.aak;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.google.android.libraries.navigation.internal.gh.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aae.f f7301a;

    public b(com.google.android.libraries.navigation.internal.aae.f fVar) {
        com.google.android.libraries.navigation.internal.aad.s.j(fVar);
        this.f7301a = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gh.b
    @Nullable
    public final String a() {
        return this.f7301a.a();
    }

    @Override // com.google.android.libraries.navigation.internal.gh.b
    public final void b(final com.google.android.libraries.navigation.internal.gh.a aVar) {
        this.f7301a.b(new com.google.android.libraries.navigation.internal.aae.e() { // from class: com.google.android.libraries.navigation.internal.aak.a
            @Override // com.google.android.libraries.navigation.internal.aae.e
            public final void a(com.google.android.libraries.navigation.internal.aae.f fVar) {
                aVar.a();
            }
        });
    }
}
