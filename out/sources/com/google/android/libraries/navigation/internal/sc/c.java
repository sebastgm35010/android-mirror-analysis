package com.google.android.libraries.navigation.internal.sc;

import android.content.Context;
import com.google.android.libraries.navigation.internal.aef.id;

/* JADX INFO: loaded from: classes4.dex */
final class c implements com.google.android.libraries.navigation.internal.bl.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f35223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Context f35224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ boolean f35225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.gs.e f35226d;

    public c(long j7, Context context, boolean z6, com.google.android.libraries.navigation.internal.gs.e eVar) {
        this.f35223a = j7;
        this.f35224b = context;
        this.f35225c = z6;
        this.f35226d = eVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        this.f35226d.a(iVar, oVar);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        id idVar = (id) iVar.f25156a;
        int iC = com.google.android.libraries.navigation.internal.bl.m.c(idVar);
        Context context = this.f35224b;
        this.f35226d.b(iVar, ae.c(idVar, this.f35223a, (com.google.android.libraries.navigation.internal.bs.ac) obj, context, this.f35225c, iC));
    }
}
