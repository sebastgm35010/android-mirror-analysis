package com.google.android.libraries.navigation.internal.bl;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class e implements com.google.android.libraries.navigation.internal.gs.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gc.d f20540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gs.g f20541b;

    public e(com.google.android.libraries.navigation.internal.gc.d dVar, com.google.android.libraries.navigation.internal.gs.g gVar) {
        this.f20540a = dVar;
        this.f20541b = gVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.g
    public final com.google.android.libraries.navigation.internal.gs.b a(final Object obj, final com.google.android.libraries.navigation.internal.gs.e eVar, Executor executor) {
        if (this.f20540a.d()) {
            return this.f20541b.a(obj, eVar, executor);
        }
        executor.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.bl.c
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.libraries.navigation.internal.gs.h hVar = new com.google.android.libraries.navigation.internal.gs.h();
                hVar.f25150a = obj;
                hVar.f25154e = new com.google.android.libraries.navigation.internal.gs.n(null);
                hVar.a(1);
                eVar.a(new com.google.android.libraries.navigation.internal.gs.i(hVar), com.google.android.libraries.navigation.internal.gs.o.f25223k);
            }
        });
        return new com.google.android.libraries.navigation.internal.gs.b() { // from class: com.google.android.libraries.navigation.internal.bl.d
            @Override // com.google.android.libraries.navigation.internal.gs.b
            public final boolean a() {
                return false;
            }
        };
    }
}
