package com.google.android.libraries.navigation.internal.aak;

import com.google.android.libraries.navigation.internal.aaf.ed;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ay implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f7296a;

    public ay(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f7296a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        final com.google.android.libraries.navigation.internal.nx.a aVar = (com.google.android.libraries.navigation.internal.nx.a) this.f7296a.a();
        Objects.requireNonNull(aVar);
        return new ed() { // from class: com.google.android.libraries.navigation.internal.aak.ar
            @Override // java.lang.Runnable
            public final void run() {
                aVar.j();
            }
        };
    }
}
