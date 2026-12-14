package com.google.android.libraries.navigation.internal.to;

import android.content.res.Configuration;
import android.os.Bundle;
import com.google.android.libraries.navigation.internal.ej.c;
import com.google.android.libraries.navigation.internal.ej.e;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a<S extends com.google.android.libraries.navigation.internal.ej.e, T extends com.google.android.libraries.navigation.internal.ej.c<S, T>> implements c, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ti.k f36654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ej.c f36655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ej.e f36656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36657d;

    static {
        com.google.android.libraries.navigation.internal.ti.j jVar = new com.google.android.libraries.navigation.internal.ti.j();
        jVar.f36625a = com.google.android.libraries.navigation.internal.ti.g.FOLLOWING;
        jVar.d();
        f36654a = jVar.a();
    }

    public a(com.google.android.libraries.navigation.internal.ej.c cVar) {
        this.f36655b = cVar;
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public void aA() {
        this.f36657d = true;
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public void aB() {
        this.f36656c = null;
        this.f36657d = false;
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final /* synthetic */ void ax(Configuration configuration) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public /* synthetic */ void az(Bundle bundle) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final /* synthetic */ void d(Bundle bundle) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final /* synthetic */ void e() {
    }
}
