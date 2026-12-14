package com.google.android.libraries.navigation.internal.gw;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: loaded from: classes4.dex */
public final class z implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f25412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f25413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f25414c;

    public z(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3) {
        this.f25412a = aVar;
        this.f25413b = aVar2;
        this.f25414c = aVar3;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) this.f25412a.a();
        com.google.android.libraries.navigation.internal.aff.a aVar = this.f25414c;
        Object objA = this.f25413b.a();
        com.google.android.libraries.navigation.internal.mb.b bVar = (com.google.android.libraries.navigation.internal.mb.b) aVar.a();
        return new e((ConnectivityManager) context.getSystemService("connectivity"), (t) objA, bVar);
    }
}
