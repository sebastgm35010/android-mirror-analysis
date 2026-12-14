package com.google.android.libraries.navigation.internal.wu;

import com.google.android.libraries.navigation.internal.yc.lx;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class l implements com.google.android.libraries.navigation.internal.kq.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f39097a;

    public l(i iVar) {
        this.f39097a = iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kq.i
    public final com.google.android.libraries.navigation.internal.kq.j a(final com.google.android.libraries.navigation.internal.kq.j jVar) {
        if (jVar.f27768a.c()) {
            return jVar;
        }
        m.a(jVar, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.wu.j
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                Set set = (Set) ((m) this.f39093a.f39097a).f39101d.get(new com.google.android.libraries.navigation.internal.ya.ao(jVar.f27775h, null));
                return set != null ? set : lx.f40159a;
            }
        });
        com.google.android.libraries.navigation.internal.ya.br brVar = new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.wu.k
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                Set set = (Set) ((m) this.f39095a.f39097a).f39102e.get(jVar.f27775h);
                return set != null ? set : lx.f40159a;
            }
        };
        Objects.requireNonNull(this.f39097a);
        m.a(jVar, brVar);
        return jVar;
    }
}
