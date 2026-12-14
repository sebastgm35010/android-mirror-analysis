package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.ace.ev;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ce implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ze.by f21746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Map f21747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.nu.an f21748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Map f21749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.nu.an f21750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ Map f21751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.nu.an f21752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ Map f21753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.nu.an f21754i;

    public ce(com.google.android.libraries.navigation.internal.ze.by byVar, Map map, com.google.android.libraries.navigation.internal.nu.an anVar, Map map2, com.google.android.libraries.navigation.internal.nu.an anVar2, Map map3, com.google.android.libraries.navigation.internal.nu.an anVar3, Map map4, com.google.android.libraries.navigation.internal.nu.an anVar4) {
        this.f21746a = byVar;
        this.f21747b = map;
        this.f21748c = anVar;
        this.f21749d = map2;
        this.f21750e = anVar2;
        this.f21751f = map3;
        this.f21752g = anVar3;
        this.f21753h = map4;
        this.f21754i = anVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        ev evVar = cf.f21755a;
        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 133)).p("A problem occurred while waiting for the MapStyles to become ready:");
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.f21746a.d(new cf(this.f21747b, this.f21748c, this.f21749d, this.f21750e, this.f21751f, this.f21752g, this.f21753h, this.f21754i));
    }
}
