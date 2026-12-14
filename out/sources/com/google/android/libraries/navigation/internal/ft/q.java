package com.google.android.libraries.navigation.internal.ft;

import android.location.Location;

/* JADX INFO: loaded from: classes4.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24502b;

    public q(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        aVar.getClass();
        this.f24501a = aVar;
        aVar2.getClass();
        this.f24502b = aVar2;
    }

    final p a(Location location) {
        com.google.android.libraries.navigation.internal.ir.e eVar = (com.google.android.libraries.navigation.internal.ir.e) this.f24501a.a();
        eVar.getClass();
        com.google.android.libraries.navigation.internal.mb.b bVar = (com.google.android.libraries.navigation.internal.mb.b) this.f24502b.a();
        bVar.getClass();
        location.getClass();
        return new p(eVar, bVar, location);
    }
}
