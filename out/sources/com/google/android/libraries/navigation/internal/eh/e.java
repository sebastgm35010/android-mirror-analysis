package com.google.android.libraries.navigation.internal.eh;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ael.g;
import com.google.android.libraries.navigation.internal.eg.h;
import com.google.android.libraries.navigation.internal.il.s;
import com.google.android.libraries.navigation.internal.tz.o;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f23912a;

    public e(d dVar) {
        this.f23912a = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.eh.b.a
    public final b a(c cVar, boolean z6, h hVar, Context context) {
        d dVar = this.f23912a;
        return new b(cVar, false, hVar, context, (o) ((g) dVar.f23910a).f18183a, ((s) dVar.f23911b).a());
    }
}
