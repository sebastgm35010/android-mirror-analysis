package com.google.android.libraries.navigation.internal.cs;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22033a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final br f22034b;

    public h(final com.google.android.libraries.navigation.internal.aei.a aVar, final Context context) {
        this.f22034b = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.cs.g
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return new bm((com.google.android.libraries.navigation.internal.nu.au) aVar.a(), context.getResources());
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bm a() {
        this.f22033a = true;
        return (bm) this.f22034b.a();
    }
}
