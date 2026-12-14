package com.google.android.libraries.navigation.internal.to;

import android.content.res.Configuration;
import android.os.Bundle;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class q implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f36731a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final t f36732m;

    public q(r rVar, t tVar) {
        this.f36731a = rVar;
        this.f36732m = tVar;
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public /* synthetic */ void aA() {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public /* synthetic */ void aB() {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public /* synthetic */ void ax(Configuration configuration) {
    }

    public r ay() {
        r rVar = this.f36731a;
        ar.q(rVar);
        return rVar;
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public /* synthetic */ void az(Bundle bundle) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public /* synthetic */ void d(Bundle bundle) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public void e() {
        this.f36731a = null;
    }
}
