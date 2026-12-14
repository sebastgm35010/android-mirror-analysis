package com.google.android.libraries.navigation.internal.sc;

import android.content.Context;
import com.google.android.libraries.navigation.internal.aef.id;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class s implements com.google.android.libraries.navigation.internal.bl.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f35286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f35287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ u f35288c;

    public s(u uVar, boolean z6, long j7) {
        this.f35286a = z6;
        this.f35287b = j7;
        this.f35288c = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        u uVar = this.f35288c;
        com.google.android.libraries.navigation.internal.gh.j jVar = oVar.f25229p;
        com.google.android.libraries.navigation.internal.gh.j jVar2 = com.google.android.libraries.navigation.internal.gh.j.HTTP_BAD_REQUEST;
        if (jVar == jVar2) {
            uVar.f35293d = new z(jVar2);
        } else {
            com.google.android.libraries.navigation.internal.bl.j jVar3 = uVar.f35295f;
            Objects.requireNonNull(jVar3);
            uVar.f35292c = new y(jVar3, uVar.f35290a, jVar);
        }
        uVar.f35294e.run();
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        id idVar = (id) iVar.f25156a;
        int iC = com.google.android.libraries.navigation.internal.bl.m.c(idVar);
        u uVar = this.f35288c;
        Context context = uVar.f35290a;
        boolean z6 = this.f35286a;
        uVar.f35291b = ae.c(idVar, this.f35287b, (com.google.android.libraries.navigation.internal.bs.ac) obj, context, z6, iC);
        uVar.f35294e.run();
    }
}
