package com.google.android.libraries.navigation.internal.cr;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class ca implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ze.by f21741a;

    public ca(com.google.android.libraries.navigation.internal.ze.by byVar) {
        this.f21741a = byVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 132)).p("A problem occurred while waiting for the MapStyles to become ready:");
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        List list = (List) obj;
        this.f21741a.d(new cb((com.google.android.libraries.navigation.internal.nu.an) list.get(0), (com.google.android.libraries.navigation.internal.nu.an) list.get(1), (com.google.android.libraries.navigation.internal.nu.an) list.get(2)));
    }
}
