package com.google.android.libraries.navigation.internal.pc;

import com.google.android.libraries.navigation.internal.ps.cm;
import com.google.android.libraries.navigation.internal.ya.br;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class au implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31102a;

    public au(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f31102a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        final com.google.android.libraries.navigation.internal.aff.a aVar = this.f31102a;
        Objects.requireNonNull(aVar);
        return new com.google.android.libraries.navigation.internal.oo.e(new br() { // from class: com.google.android.libraries.navigation.internal.pc.aj
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return (cm) aVar.a();
            }
        });
    }
}
