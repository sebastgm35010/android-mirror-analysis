package com.google.android.apps.gmm.offline.routing;

import com.google.android.libraries.navigation.internal.ya.br;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f2728a;

    public k(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f2728a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final br a() {
        final br brVar = (br) this.f2728a.a();
        Objects.requireNonNull(brVar);
        return new br() { // from class: com.google.android.apps.gmm.offline.routing.j
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return (m) brVar.a();
            }
        };
    }
}
